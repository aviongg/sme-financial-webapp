package com.app.sme_health_backend.accounting;

import com.app.sme_health_backend.accounting.dto.TransactionDetailResponse;
import com.app.sme_health_backend.accounting.dto.TransactionPostRequest;
import com.app.sme_health_backend.accounting.dto.TransactionReverseRequest;
import com.app.sme_health_backend.accounting.dto.TransferPostRequest;
import com.app.sme_health_backend.accounting.entity.AccountMovement;
import com.app.sme_health_backend.accounting.entity.FinancialAccount;
import com.app.sme_health_backend.accounting.entity.FinancialTransaction;
import com.app.sme_health_backend.accounting.exception.TransactionValidationException;
import com.app.sme_health_backend.accounting.model.AccountStatus;
import com.app.sme_health_backend.accounting.model.AccountType;
import com.app.sme_health_backend.accounting.repository.AccountMovementRepository;
import com.app.sme_health_backend.accounting.repository.FinancialAccountRepository;
import com.app.sme_health_backend.accounting.repository.FinancialTransactionRepository;
import com.app.sme_health_backend.accounting.service.AccountReadService;
import com.app.sme_health_backend.accounting.service.TransactionPostService;
import com.app.sme_health_backend.accounting.service.TransactionReverseService;
import com.app.sme_health_backend.accounting.service.TransferService;
import com.app.sme_health_backend.identity.dto.BusinessAccessContext;
import com.app.sme_health_backend.identity.dto.CreateBusinessRequest;
import com.app.sme_health_backend.identity.entity.AppUser;
import com.app.sme_health_backend.identity.model.BusinessPermission;
import com.app.sme_health_backend.identity.model.MembershipRole;
import com.app.sme_health_backend.identity.repository.AppUserRepository;
import com.app.sme_health_backend.identity.service.BusinessAuthorizationService;
import com.app.sme_health_backend.identity.service.BusinessService;
import com.app.sme_health_backend.shared.exception.DuplicateResourceException;
import com.app.sme_health_backend.shared.exception.ResourceNotFoundException;
import com.app.sme_health_backend.testsupport.DisposablePostgres;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

/**
 * S1 Posted Cash Protection verification on real disposable PostgreSQL 14.22:
 * - Financial integrity across receipts, payments, transfers, reversals, and idempotency
 * - Database-level immutability (UPDATE/DELETE/TRUNCATE) under both finsight_app and finsight_migrator
 * - Row-locking (SELECT ... FOR UPDATE) and concurrency safety via narrow UPDATE (id) ACL
 * - Cross-business isolation, RBAC, finsight_backup read-only access, and demo grant hardening
 */
@SpringBootTest
class PostedCashProtectionPostgreSqlIT extends DisposablePostgres {

    private static final LocalDate OPENING_DATE = LocalDate.of(2026, 10, 1);
    private static final LocalDate TX_DATE = LocalDate.of(2026, 10, 10);

    @Autowired private FinancialAccountRepository accountRepository;
    @Autowired private FinancialTransactionRepository transactionRepository;
    @Autowired private AccountMovementRepository movementRepository;
    @Autowired private AccountReadService accountReadService;
    @Autowired private TransactionPostService transactionPostService;
    @Autowired private TransferService transferService;
    @Autowired private TransactionReverseService transactionReverseService;
    @Autowired private AppUserRepository userRepository;
    @Autowired private BusinessService businessService;
    @Autowired private BusinessAuthorizationService authorizationService;
    @Autowired private JdbcTemplate jdbcTemplate;

    private UUID userA;
    private UUID businessA;
    private BusinessAccessContext contextA;
    private UUID userB;
    private UUID businessB;
    private BusinessAccessContext contextB;

    @BeforeEach
    void setUp() {
        AppUser uA = new AppUser();
        uA.setEmail("s1-a-" + UUID.randomUUID() + "@example.test");
        uA.setFullName("S1 Owner A");
        uA.setPasswordHash("hash-a");
        userA = userRepository.save(uA).getId();
        businessA = businessService.createBusiness(
                new CreateBusinessRequest("S1 Biz A", "retail", "en", null, false, null, null, null), userA).businessId();
        contextA = new BusinessAccessContext(userA, businessA, MembershipRole.OWNER);

        AppUser uB = new AppUser();
        uB.setEmail("s1-b-" + UUID.randomUUID() + "@example.test");
        uB.setFullName("S1 Owner B");
        uB.setPasswordHash("hash-b");
        userB = userRepository.save(uB).getId();
        businessB = businessService.createBusiness(
                new CreateBusinessRequest("S1 Biz B", "services", "en", null, false, null, null, null), userB).businessId();
        contextB = new BusinessAccessContext(userB, businessB, MembershipRole.OWNER);
    }

    private Connection connectAs(String role) throws SQLException {
        Properties props = new Properties();
        props.setProperty("user", role);
        props.setProperty("password", PASSWORD);
        props.setProperty("sslmode", "prefer");
        return DriverManager.getConnection(URL, props);
    }

    private FinancialAccount savePkrAccount(UUID bizId, String name, AccountType type, String opening) {
        return accountRepository.saveAndFlush(new FinancialAccount(
                bizId, name, type, "PKR", 2, new BigDecimal(opening),
                OPENING_DATE, AccountStatus.ACTIVE, null, null, "S1 fixture"));
    }

    @Test
    @DisplayName("S1 Financial Integrity: receipt, payment, transfer, reversal, and idempotency preserve exact balances")
    void financialIntegrity_receiptPaymentTransferReversalAndIdempotency() {
        FinancialAccount bank = savePkrAccount(businessA, "HBL Main", AccountType.BANK, "100000.00");
        FinancialAccount till = savePkrAccount(businessA, "Cash Till", AccountType.CASH, "10000.00");

        String receiptKey = "s1-rcpt-" + UUID.randomUUID();
        TransactionDetailResponse receipt = transactionPostService.postTransaction(
                contextA, receiptKey,
                new TransactionPostRequest(bank.getId(), "DIRECT_SALE_RECEIPT", "15500.75", TX_DATE.toString(), "Invoice #101"));
        assertEquals("115500.75", receipt.resultingBalance());

        // Idempotent replay with same key must not post duplicate rows
        TransactionDetailResponse replay = transactionPostService.postTransaction(
                contextA, receiptKey,
                new TransactionPostRequest(bank.getId(), "DIRECT_SALE_RECEIPT", "15500.75", TX_DATE.toString(), "Invoice #101"));
        assertEquals(receipt.id(), replay.id());

        TransactionDetailResponse payment = transactionPostService.postTransaction(
                contextA, "s1-pay-" + UUID.randomUUID(),
                new TransactionPostRequest(bank.getId(), "OPERATING_EXPENSE_PAYMENT", "3250.25", TX_DATE.plusDays(1).toString(), "Utilities"));
        assertEquals("112250.50", payment.resultingBalance());

        TransactionDetailResponse transfer = transferService.postTransfer(
                contextA, "s1-tr-" + UUID.randomUUID(),
                new TransferPostRequest(bank.getId(), till.getId(), "5000.00", TX_DATE.plusDays(2).toString(), "Petty cash float"));
        assertEquals(2, transfer.movements().size());
        assertEquals("107250.50", accountReadService.getAccountDetail(businessA, bank.getId()).currentBalance());
        assertEquals("15000.00", accountReadService.getAccountDetail(businessA, till.getId()).currentBalance());

        // Reverse the receipt -> HBL should drop by 15500.75 to 91749.75 while original receipt remains untouched
        TransactionDetailResponse reversal = transactionReverseService.postReversal(
                contextA, "s1-rev-" + UUID.randomUUID(), receipt.id(),
                new TransactionReverseRequest("Duplicate customer receipt entry"));
        assertTrue(reversal.isReversal());
        assertEquals(receipt.id(), reversal.reversedTransactionId());
        assertEquals("91749.75", accountReadService.getAccountDetail(businessA, bank.getId()).currentBalance());
        assertEquals("15000.00", accountReadService.getAccountDetail(businessA, till.getId()).currentBalance());

        FinancialTransaction persistedOrig = transactionRepository.findByIdAndBusinessId(receipt.id(), businessA).orElseThrow();
        assertEquals(0, new BigDecimal("15500.75").compareTo(persistedOrig.getAmount()));
        assertEquals(TX_DATE, persistedOrig.getEffectiveDate());
        assertNull(persistedOrig.getReversedTransactionId());
        assertEquals(1, movementRepository.findByTransactionIdOrderByCreatedAtAscIdAsc(receipt.id()).size());
        assertEquals(1, movementRepository.findByTransactionIdOrderByCreatedAtAscIdAsc(reversal.id()).size());
    }

    @Test
    @DisplayName("S1 DB Immutability: direct UPDATE, DELETE, and TRUNCATE rejected under both finsight_app and finsight_migrator")
    void databaseImmutability_rejectsUpdateDeleteAndTruncateWithoutPersistedChanges() throws Exception {
        FinancialAccount bank = savePkrAccount(businessA, "Bank Immutable", AccountType.BANK, "50000.00");
        TransactionDetailResponse posted = transactionPostService.postTransaction(
                contextA, "s1-imm-" + UUID.randomUUID(),
                new TransactionPostRequest(bank.getId(), "DIRECT_SALE_RECEIPT", "1234.50", TX_DATE.toString(), "Immutable check"));
        FinancialTransaction txBefore = transactionRepository.findByIdAndBusinessId(posted.id(), businessA).orElseThrow();
        List<AccountMovement> movBefore = movementRepository.findByTransactionIdOrderByCreatedAtAscIdAsc(posted.id());
        assertEquals(1, movBefore.size());
        AccountMovement mov = movBefore.get(0);

        // 1. Runtime role finsight_app: column ACL blocks non-PK updates (42501); trigger blocks id update (55000); ACL blocks DELETE/TRUNCATE (42501)
        try (Connection appConn = connectAs("finsight_app")) {
            List<String> aclBlockedSql = List.of(
                    "UPDATE financial_transactions SET amount = 999999.00 WHERE id = '" + posted.id() + "'",
                    "UPDATE financial_transactions SET base_amount_pkr = 999999.00 WHERE id = '" + posted.id() + "'",
                    "UPDATE financial_transactions SET effective_date = DATE '2026-01-01' WHERE id = '" + posted.id() + "'",
                    "UPDATE financial_transactions SET account_id = '" + UUID.randomUUID() + "' WHERE id = '" + posted.id() + "'",
                    "UPDATE financial_transactions SET business_id = '" + businessB + "' WHERE id = '" + posted.id() + "'",
                    "UPDATE account_movements SET amount = 999999.00 WHERE id = '" + mov.getId() + "'",
                    "UPDATE account_movements SET effective_date = DATE '2026-01-01' WHERE id = '" + mov.getId() + "'",
                    "UPDATE account_movements SET account_id = '" + UUID.randomUUID() + "' WHERE id = '" + mov.getId() + "'",
                    "UPDATE account_movements SET business_id = '" + businessB + "' WHERE id = '" + mov.getId() + "'",
                    "UPDATE account_movements SET id = '" + UUID.randomUUID() + "' WHERE id = '" + mov.getId() + "'",
                    "DELETE FROM financial_transactions WHERE id = '" + posted.id() + "'",
                    "DELETE FROM account_movements WHERE id = '" + mov.getId() + "'",
                    "TRUNCATE TABLE account_movements CASCADE",
                    "TRUNCATE TABLE financial_transactions CASCADE"
            );
            for (String sql : aclBlockedSql) {
                try (Statement st = appConn.createStatement()) {
                    SQLException ex = assertThrows(SQLException.class, () -> st.execute(sql), "Expected ACL block for: " + sql);
                    assertEquals("42501", ex.getSQLState(), "Expected permission denied (42501) for: " + sql);
                }
            }
            // PK id column has narrow UPDATE (id) ACL for FOR UPDATE locking, so UPDATE id must hit trigger 55000
            try (Statement st = appConn.createStatement()) {
                SQLException ex = assertThrows(SQLException.class,
                        () -> st.execute("UPDATE financial_transactions SET id = '" + UUID.randomUUID() + "' WHERE id = '" + posted.id() + "'"));
                assertEquals("55000", ex.getSQLState(), "Trigger must reject id mutation unconditionally");
            }
        }

        // 2. Privileged owner role finsight_migrator: triggers unconditionally block UPDATE, DELETE, and TRUNCATE (55000)
        try (Connection migConn = connectAs("finsight_migrator")) {
            List<String> triggerBlockedSql = List.of(
                    "UPDATE financial_transactions SET amount = 1.00 WHERE id = '" + posted.id() + "'",
                    "UPDATE financial_transactions SET effective_date = DATE '2026-01-02' WHERE id = '" + posted.id() + "'",
                    "UPDATE financial_transactions SET business_id = '" + businessB + "' WHERE id = '" + posted.id() + "'",
                    "UPDATE financial_transactions SET id = '" + UUID.randomUUID() + "' WHERE id = '" + posted.id() + "'",
                    "UPDATE account_movements SET amount = 1.00 WHERE id = '" + mov.getId() + "'",
                    "DELETE FROM financial_transactions WHERE id = '" + posted.id() + "'",
                    "DELETE FROM account_movements WHERE id = '" + mov.getId() + "'",
                    "TRUNCATE TABLE account_movements CASCADE",
                    "TRUNCATE TABLE financial_transactions CASCADE"
            );
            for (String sql : triggerBlockedSql) {
                try (Statement st = migConn.createStatement()) {
                    SQLException ex = assertThrows(SQLException.class, () -> st.execute(sql), "Expected trigger block for: " + sql);
                    assertEquals("55000", ex.getSQLState(), "Expected trigger 55000 for: " + sql + ", got: " + ex.getMessage());
                }
            }
        }

        // 3. Verify zero persisted mutations
        FinancialTransaction txAfter = transactionRepository.findByIdAndBusinessId(posted.id(), businessA).orElseThrow();
        AccountMovement movAfter = movementRepository.findById(mov.getId()).orElseThrow();
        assertEquals(0, txBefore.getAmount().compareTo(txAfter.getAmount()));
        assertEquals(txBefore.getEffectiveDate(), txAfter.getEffectiveDate());
        assertEquals(txBefore.getAccountId(), txAfter.getAccountId());
        assertEquals(txBefore.getBusinessId(), txAfter.getBusinessId());
        assertEquals(txBefore.getId(), txAfter.getId());
        assertEquals(0, mov.getAmount().compareTo(movAfter.getAmount()));
        assertEquals("51234.50", accountReadService.getAccountDetail(businessA, bank.getId()).currentBalance());
    }

    @Test
    @DisplayName("S1 Concurrency & Row Locking: FOR UPDATE succeeds under finsight_app; concurrent reversals allow only one")
    void concurrencyAndRowLocking_underFinsightApp() throws Exception {
        FinancialAccount bank = savePkrAccount(businessA, "Lock Bank", AccountType.BANK, "40000.00");
        TransactionDetailResponse tx = transactionPostService.postTransaction(
                contextA, "s1-conc-post-" + UUID.randomUUID(),
                new TransactionPostRequest(bank.getId(), "DIRECT_SALE_RECEIPT", "5000.00", TX_DATE.toString(), "Race target"));

        // Direct JDBC verification of SELECT ... FOR UPDATE + rollback integrity under finsight_app
        try (Connection appConn = connectAs("finsight_app")) {
            appConn.setAutoCommit(false);
            try (PreparedStatement lockPs = appConn.prepareStatement(
                    "SELECT id, amount FROM financial_transactions WHERE id = ? AND business_id = ? FOR UPDATE")) {
                lockPs.setObject(1, tx.id());
                lockPs.setObject(2, businessA);
                try (ResultSet rs = lockPs.executeQuery()) {
                    assertTrue(rs.next());
                    assertEquals(tx.id(), rs.getObject("id", UUID.class));
                }
            }
            try (Statement badSt = appConn.createStatement()) {
                SQLException ex = assertThrows(SQLException.class,
                        () -> badSt.execute("UPDATE financial_transactions SET id = '" + UUID.randomUUID() + "' WHERE id = '" + tx.id() + "'"));
                assertEquals("55000", ex.getSQLState());
            }
            appConn.rollback();
        }

        // Concurrent 4-thread reversal attempt with distinct idempotency keys
        int threads = 4;
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        CountDownLatch start = new CountDownLatch(1);
        AtomicInteger successes = new AtomicInteger();
        AtomicInteger conflicts = new AtomicInteger();
        List<Future<?>> futures = new ArrayList<>();
        for (int i = 0; i < threads; i++) {
            final String key = "s1-conc-rev-" + i + "-" + UUID.randomUUID();
            futures.add(pool.submit(() -> {
                start.await(10, TimeUnit.SECONDS);
                try {
                    transactionReverseService.postReversal(contextA, key, tx.id(), new TransactionReverseRequest("Concurrent reversal " + key));
                    successes.incrementAndGet();
                } catch (DuplicateResourceException | TransactionValidationException expected) {
                    conflicts.incrementAndGet();
                }
                return null;
            }));
        }
        start.countDown();
        for (Future<?> f : futures) f.get(30, TimeUnit.SECONDS);
        pool.shutdown();

        assertEquals(1, successes.get(), "Exactly one concurrent reversal must succeed");
        assertEquals(threads - 1, conflicts.get());
        assertEquals("40000.00", accountReadService.getAccountDetail(businessA, bank.getId()).currentBalance());
        assertTrue(transactionRepository.findByReversedTransactionIdAndBusinessId(tx.id(), businessA).isPresent());
    }

    @Test
    @DisplayName("S1 Security & Privileges: tenant isolation, RBAC, backup role, and demo grant script safety")
    void securityRbacBackupAndDemoGrantScriptPreservation() throws Exception {
        FinancialAccount bankA = savePkrAccount(businessA, "Sec Bank A", AccountType.BANK, "20000.00");
        TransactionDetailResponse txA = transactionPostService.postTransaction(
                contextA, "s1-sec-" + UUID.randomUUID(),
                new TransactionPostRequest(bankA.getId(), "DIRECT_SALE_RECEIPT", "1000.00", TX_DATE.toString(), "Tenant A tx"));

        // Cross-business reversal must fail without revealing or altering Tenant A's record
        assertThrows(ResourceNotFoundException.class, () -> transactionReverseService.postReversal(
                contextB, "s1-cross-" + UUID.randomUUID(), txA.id(), new TransactionReverseRequest("Unauthorized cross tenant")));
        assertEquals("21000.00", accountReadService.getAccountDetail(businessA, bankA.getId()).currentBalance());
        assertTrue(transactionRepository.findByReversedTransactionIdAndBusinessId(txA.id(), businessA).isEmpty());

        // RBAC matrix sanity: OWNER & ACCOUNTANT can post/read cash; VIEWER cannot post
        assertTrue(authorizationService.hasRolePermission(MembershipRole.OWNER, BusinessPermission.FINANCIAL_TRANSACTION_POST));
        assertTrue(authorizationService.hasRolePermission(MembershipRole.ACCOUNTANT, BusinessPermission.FINANCIAL_TRANSACTION_POST));
        assertFalse(authorizationService.hasRolePermission(MembershipRole.VIEWER, BusinessPermission.FINANCIAL_TRANSACTION_POST));
        assertTrue(authorizationService.hasRolePermission(MembershipRole.VIEWER, BusinessPermission.FINANCIAL_TRANSACTION_READ));

        // Backup role can read posted cash tables but is denied all mutations
        try (Connection backupConn = connectAs("finsight_backup"); Statement st = backupConn.createStatement()) {
            try (ResultSet rs = st.executeQuery("SELECT count(*) FROM financial_transactions WHERE business_id = '" + businessA + "'")) {
                assertTrue(rs.next());
                assertEquals(1, rs.getInt(1));
            }
            for (String forbidden : List.of(
                    "DELETE FROM financial_transactions WHERE business_id = '" + businessA + "'",
                    "UPDATE financial_transactions SET amount = 1 WHERE business_id = '" + businessA + "'",
                    "TRUNCATE TABLE account_movements")) {
                SQLException ex = assertThrows(SQLException.class, () -> st.execute(forbidden));
                assertEquals("42501", ex.getSQLState());
            }
        }

        // Verify scripts/grant_demo_permissions.sql does not re-introduce blanket UPDATE/DELETE on public tables
        Path grantScript = Path.of("../scripts/grant_demo_permissions.sql");
        String sqlText = Files.readString(grantScript);
        assertFalse(sqlText.contains("GRANT SELECT, INSERT, UPDATE, DELETE ON ALL TABLES"),
                "Demo permissions script must never blanket-grant UPDATE/DELETE across all tables");
        // Execute the exact grant_demo_permissions.sql statements via admin role on DisposablePostgres and re-verify column ACL
        try (Connection admin = POSTGRES.getPostgresDatabase().getConnection(); Statement st = admin.createStatement()) {
            for (String stmt : sqlText.split(";")) {
                String trimmed = stmt.replaceAll("(?m)^--.*$", "").trim();
                if (!trimmed.isEmpty()) st.execute(trimmed);
            }
        }
        Set<String> appUpdateCols = new HashSet<>();
        try (Connection appConn = connectAs("finsight_app");
             ResultSet rs = appConn.createStatement().executeQuery(
                     "SELECT column_name FROM information_schema.column_privileges "
                             + "WHERE table_schema = 'public' AND table_name = 'financial_transactions' "
                             + "AND grantee = 'finsight_app' AND privilege_type = 'UPDATE'")) {
            while (rs.next()) appUpdateCols.add(rs.getString(1));
        }
        assertEquals(Set.of("id"), appUpdateCols, "Only column id may have UPDATE privilege after demo permission script");
        Boolean appMovementUpdate = jdbcTemplate.queryForObject(
                "SELECT has_any_column_privilege('finsight_app', 'public.account_movements', 'UPDATE')", Boolean.class);
        assertEquals(Boolean.FALSE, appMovementUpdate);
    }
}
