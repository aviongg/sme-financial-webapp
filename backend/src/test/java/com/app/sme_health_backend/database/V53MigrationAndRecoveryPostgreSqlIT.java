package com.app.sme_health_backend.database;

import com.app.sme_health_backend.testsupport.DisposablePostgres;
import com.app.sme_health_backend.testsupport.MigrationHistory;
import com.app.sme_health_backend.testsupport.V52CatalogAssertions;
import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Verifies V52 -> V53 populated upgrade integrity, existing balances preservation,
 * trigger/function installation, role grants, negative catalog/recovery gates (Cases A-H, L),
 * and dump/backup readability against real PostgreSQL.
 */
class V53MigrationAndRecoveryPostgreSqlIT extends DisposablePostgres {

    @Test
    @DisplayName("Populated V52 schema upgrades cleanly to V53 with byte-identical cash rows and balances")
    void populatedV52UpgradesToV53WithoutAlteringPostedRowsOrBalances() throws Exception {
        String schema = "s1_v52_upg_" + UUID.randomUUID().toString().replace("-", "");
        String adminUrl = POSTGRES.getJdbcUrl("postgres", "postgres");
        Flyway.configure().dataSource(adminUrl, "postgres", "")
                .schemas(schema).defaultSchema(schema)
                .locations("classpath:db/migration").target("52").load().migrate();

        try (Connection admin = POSTGRES.getPostgresDatabase().getConnection(); Statement sql = admin.createStatement()) {
            sql.execute("SET search_path TO " + schema);
            UUID user = UUID.randomUUID();
            UUID business = UUID.randomUUID();
            UUID bank = UUID.randomUUID();
            UUID till = UUID.randomUUID();
            UUID receiptTx = UUID.randomUUID();
            UUID transferTx = UUID.randomUUID();

            sql.executeUpdate("INSERT INTO businesses(id) VALUES ('" + business + "')");
            sql.executeUpdate("INSERT INTO app_users(id,email,password_hash,full_name) VALUES ('"
                    + user + "','v52-upg@example.test','hash','V52 User')");
            sql.executeUpdate("INSERT INTO financial_accounts(id,business_id,account_name,account_type,currency,currency_decimals,opening_balance,opening_date,status) "
                    + "VALUES ('" + bank + "','" + business + "','HBL','BANK','PKR',2,50000.0000,DATE '2026-10-01','ACTIVE')");
            sql.executeUpdate("INSERT INTO financial_accounts(id,business_id,account_name,account_type,currency,currency_decimals,opening_balance,opening_date,status) "
                    + "VALUES ('" + till + "','" + business + "','Cash','CASH','PKR',2,5000.0000,DATE '2026-10-01','ACTIVE')");

            sql.executeUpdate("INSERT INTO financial_transactions(id,business_id,account_id,event_type,movement_direction,amount,currency,base_amount_pkr,effective_date,description,created_by_user_id) "
                    + "VALUES ('" + receiptTx + "','" + business + "','" + bank + "','DIRECT_SALE_RECEIPT','INCREASE',12500.5000,'PKR',12500.5000,DATE '2026-10-05','Sale','" + user + "')");
            sql.executeUpdate("INSERT INTO account_movements(business_id,transaction_id,account_id,movement_direction,amount,currency,effective_date) "
                    + "VALUES ('" + business + "','" + receiptTx + "','" + bank + "','INCREASE',12500.5000,'PKR',DATE '2026-10-05')");

            sql.executeUpdate("INSERT INTO financial_transactions(id,business_id,account_id,destination_account_id,event_type,movement_direction,amount,currency,base_amount_pkr,effective_date,description,created_by_user_id) "
                    + "VALUES ('" + transferTx + "','" + business + "','" + bank + "','" + till + "','INTERNAL_TRANSFER','DECREASE',4000.2500,'PKR',4000.2500,DATE '2026-10-06','Transfer','" + user + "')");
            sql.executeUpdate("INSERT INTO account_movements(business_id,transaction_id,account_id,movement_direction,amount,currency,effective_date) "
                    + "VALUES ('" + business + "','" + transferTx + "','" + bank + "','DECREASE',4000.2500,'PKR',DATE '2026-10-06'), "
                    + "('" + business + "','" + transferTx + "','" + till + "','INCREASE',4000.2500,'PKR',DATE '2026-10-06')");

            Map<String, String> rowsBefore = snapshotRows(sql, schema);
            BigDecimal bankBalanceBefore = netBalance(sql, bank);
            BigDecimal tillBalanceBefore = netBalance(sql, till);
            assertEquals(0, new BigDecimal("58500.2500").compareTo(bankBalanceBefore));
            assertEquals(0, new BigDecimal("9000.2500").compareTo(tillBalanceBefore));

            var upgrade = Flyway.configure().dataSource(adminUrl, "postgres", "")
                    .schemas(schema).defaultSchema(schema)
                    .locations("classpath:db/migration").target(MigrationHistory.latest()).load().migrate();
            assertEquals(1, upgrade.migrationsExecuted);

            assertEquals(rowsBefore, snapshotRows(sql, schema), "V53 upgrade must never modify historical posted cash rows");
            assertEquals(0, bankBalanceBefore.compareTo(netBalance(sql, bank)));
            assertEquals(0, tillBalanceBefore.compareTo(netBalance(sql, till)));

            // Verify all 4 V53 protection triggers are installed
            Set<String> triggers = new TreeSet<>();
            try (var rs = sql.executeQuery("SELECT t.tgname FROM pg_trigger t "
                    + "JOIN pg_class c ON c.oid = t.tgrelid JOIN pg_namespace n ON n.oid = c.relnamespace "
                    + "WHERE n.nspname = '" + schema + "' AND c.relname IN ('financial_transactions', 'account_movements') "
                    + "AND NOT t.tgisinternal AND t.tgname LIKE 'trg_%'")) {
                while (rs.next()) triggers.add(rs.getString(1));
            }
            assertTrue(triggers.containsAll(Set.of(
                    "trg_financial_transactions_append_only",
                    "trg_financial_transactions_no_truncate",
                    "trg_account_movements_append_only",
                    "trg_account_movements_no_truncate"
            )), "Missing V53 triggers in " + triggers);

            // Upgraded V52 rows are immediately protected against UPDATE, DELETE, and TRUNCATE
            SQLException upEx = assertThrows(SQLException.class,
                    () -> sql.executeUpdate("UPDATE financial_transactions SET amount = 1.00 WHERE id = '" + receiptTx + "'"));
            assertEquals("55000", upEx.getSQLState());
            SQLException delEx = assertThrows(SQLException.class,
                    () -> sql.executeUpdate("DELETE FROM account_movements WHERE transaction_id = '" + receiptTx + "'"));
            assertEquals("55000", delEx.getSQLState());
            SQLException truncEx = assertThrows(SQLException.class,
                    () -> sql.execute("TRUNCATE TABLE financial_transactions CASCADE"));
            assertEquals("55000", truncEx.getSQLState());
            SQLException truncMovEx = assertThrows(SQLException.class,
                    () -> sql.execute("TRUNCATE TABLE account_movements CASCADE"));
            assertEquals("55000", truncMovEx.getSQLState());
        } finally {
            try (Connection admin = POSTGRES.getPostgresDatabase().getConnection(); Statement sql = admin.createStatement()) {
                sql.execute("DROP SCHEMA " + schema + " CASCADE");
            }
        }
    }

    @Test
    @DisplayName("Backup role retains SELECT across protected ledger tables while remaining read-only on fresh V53")
    void backupRoleRetainsReadOnlyDumpAccessOnFreshV53() throws Exception {
        try (Connection backup = DriverManager.getConnection(URL, "finsight_backup", PASSWORD);
             Statement st = backup.createStatement()) {
            for (String table : List.of("financial_transactions", "account_movements")) {
                try (var rs = st.executeQuery("SELECT count(*) FROM public." + table)) {
                    assertTrue(rs.next());
                    assertTrue(rs.getLong(1) >= 0);
                }
                for (String priv : List.of("INSERT", "UPDATE", "DELETE", "TRUNCATE")) {
                    try (var rs = st.executeQuery("SELECT has_table_privilege('finsight_backup', 'public." + table + "', '" + priv + "')")) {
                        assertTrue(rs.next());
                        assertFalse(rs.getBoolean(1), "finsight_backup must not have " + priv + " on " + table);
                    }
                }
            }
        }
    }

    @Test
    @DisplayName("Cases A-H & L: Real PostgreSQL V53 column ACL, inherited/PUBLIC grant, trigger, and V52 compatibility gates")
    void recoveryValidationEnforcesV53ColumnPrivilegesTriggersAndV52PolicyOnRealPostgres() throws Exception {
        String v53Db = "s1_neg_" + UUID.randomUUID().toString().replace("-", "");
        String v52Db = "s1_v52_" + UUID.randomUUID().toString().replace("-", "");
        String adminUrl = POSTGRES.getJdbcUrl("postgres", "postgres");
        try (Connection rootConn = POSTGRES.getPostgresDatabase().getConnection(); Statement rootSt = rootConn.createStatement()) {
            rootSt.execute("CREATE DATABASE " + v53Db + " OWNER finsight_migrator TEMPLATE template0");
            rootSt.execute("CREATE DATABASE " + v52Db + " OWNER finsight_migrator TEMPLATE template0");
        }
        try {
            for (String db : List.of(v53Db, v52Db)) {
                try (Connection c = DriverManager.getConnection(POSTGRES.getJdbcUrl("postgres", db), "postgres", "");
                     Statement s = c.createStatement()) {
                    s.execute("ALTER SCHEMA public OWNER TO finsight_migrator");
                    s.execute("REVOKE CREATE ON SCHEMA public FROM PUBLIC");
                    s.execute("GRANT USAGE ON SCHEMA public TO finsight_app, finsight_backup");
                    s.execute("CREATE EXTENSION IF NOT EXISTS pgcrypto WITH SCHEMA public");
                    s.execute("ALTER DEFAULT PRIVILEGES FOR ROLE finsight_migrator IN SCHEMA public GRANT SELECT, INSERT, UPDATE, DELETE ON TABLES TO finsight_app");
                    s.execute("ALTER DEFAULT PRIVILEGES FOR ROLE finsight_migrator IN SCHEMA public GRANT USAGE, SELECT ON SEQUENCES TO finsight_app");
                    s.execute("ALTER DEFAULT PRIVILEGES FOR ROLE finsight_migrator IN SCHEMA public GRANT SELECT ON TABLES TO finsight_backup");
                }
            }

            Flyway.configure().dataSource(POSTGRES.getJdbcUrl("finsight_migrator", v53Db), "finsight_migrator", PASSWORD)
                    .locations("classpath:db/migration").cleanDisabled(true).load().migrate();
            Flyway.configure().dataSource(POSTGRES.getJdbcUrl("finsight_migrator", v52Db), "finsight_migrator", PASSWORD)
                    .locations("classpath:db/migration").target("52").cleanDisabled(true).load().migrate();

            String catalogSql = Files.readString(Path.of("../scripts/backup/manifests/catalog.sql"));

            // Case A: Correct V53 database passes both Java assertions and Python compare_catalog
            try (Connection c = DriverManager.getConnection(POSTGRES.getJdbcUrl("postgres", v53Db), "postgres", "")) {
                V52CatalogAssertions.verify(c);
                assertPythonCatalogResult(c, catalogSql, true, false, "Case A valid V53");
            }

            // Cases B-H: Adversarial privilege/trigger mutations in rolled-back transactions must ALL fail closed
            List<Map.Entry<String, List<String>>> negativeCases = List.of(
                    Map.entry("Case B: missing UPDATE(id) on financial_transactions",
                            List.of("REVOKE UPDATE (id) ON TABLE financial_transactions FROM finsight_app")),
                    Map.entry("Case C: extra UPDATE(amount) on financial_transactions",
                            List.of("GRANT UPDATE (amount) ON TABLE financial_transactions TO finsight_app")),
                    Map.entry("Case D: extra UPDATE(business_id) on financial_transactions",
                            List.of("GRANT UPDATE (business_id) ON TABLE financial_transactions TO finsight_app")),
                    Map.entry("Case E: UPDATE privilege on account_movements",
                            List.of("GRANT UPDATE (amount) ON TABLE account_movements TO finsight_app")),
                    Map.entry("Case F1: unexpected inherited role UPDATE(amount) privilege",
                            List.of("CREATE ROLE s1_probe_group NOLOGIN",
                                    "GRANT UPDATE (amount) ON TABLE financial_transactions TO s1_probe_group",
                                    "GRANT s1_probe_group TO finsight_app")),
                    Map.entry("Case F2: unexpected PUBLIC column UPDATE(amount) privilege",
                            List.of("GRANT UPDATE (amount) ON TABLE financial_transactions TO PUBLIC")),
                    Map.entry("Case F3: unexpected PUBLIC table DELETE privilege",
                            List.of("GRANT DELETE ON TABLE account_movements TO PUBLIC")),
                    Map.entry("Case G: disabled append-only trigger",
                            List.of("ALTER TABLE financial_transactions DISABLE TRIGGER trg_financial_transactions_append_only")),
                    Map.entry("Case H: dropped append-only trigger",
                            List.of("DROP TRIGGER trg_account_movements_append_only ON account_movements"))
            );

            try (Connection c = DriverManager.getConnection(POSTGRES.getJdbcUrl("postgres", v53Db), "postgres", "")) {
                c.setAutoCommit(false);
                for (var neg : negativeCases) {
                    try (Statement s = c.createStatement()) {
                        for (String ddl : neg.getValue()) s.execute(ddl);
                        assertThrows(AssertionError.class, () -> V52CatalogAssertions.verify(c),
                                "Java assertions must reject " + neg.getKey());
                        assertPythonCatalogResult(c, catalogSql, false, false, neg.getKey());
                    } finally {
                        c.rollback();
                    }
                }
            }

            // Case L: Historical V52 compatibility — matches V52 manifest cleanly, refused by V53 validator, then passes after V53 upgrade
            try (Connection c = DriverManager.getConnection(POSTGRES.getJdbcUrl("postgres", v52Db), "postgres", "")) {
                assertPythonCatalogResult(c, catalogSql, true, true, "Case L1 historical V52 vs v52.json");
                assertPythonCatalogResult(c, catalogSql, false, false, "Case L2 historical V52 refused under V53");
            }
            Flyway.configure().dataSource(POSTGRES.getJdbcUrl("finsight_migrator", v52Db), "finsight_migrator", PASSWORD)
                    .locations("classpath:db/migration").target(MigrationHistory.latest()).cleanDisabled(true).load().migrate();
            try (Connection c = DriverManager.getConnection(POSTGRES.getJdbcUrl("postgres", v52Db), "postgres", "")) {
                V52CatalogAssertions.verify(c);
                assertPythonCatalogResult(c, catalogSql, true, false, "Case L3 upgraded V52->V53 passes V53");
            }
        } finally {
            try (Connection rootConn = DriverManager.getConnection(adminUrl, "postgres", ""); Statement rootSt = rootConn.createStatement()) {
                rootSt.execute("DROP DATABASE IF EXISTS " + v53Db + " WITH (FORCE)");
                rootSt.execute("DROP DATABASE IF EXISTS " + v52Db + " WITH (FORCE)");
            }
        }
    }

    private static void assertPythonCatalogResult(
            Connection c, String catalogSql, boolean expectValid, boolean v52Baseline, String label) throws Exception {
        String catalogJson;
        try (Statement s = c.createStatement(); var rs = s.executeQuery(catalogSql)) {
            assertTrue(rs.next(), label);
            catalogJson = rs.getString(1);
        }
        String pythonExe = System.getProperty("os.name").toLowerCase().contains("win") ? "python" : "python3";
        String script = "import json, sys; sys.path.insert(0, '../scripts'); "
                + "from backup.catalog import compare_catalog, load_manifest; "
                + "actual = json.load(sys.stdin); "
                + "expected = load_manifest() if sys.argv[1] == 'v52' else None; "
                + "probs = compare_catalog(actual, expected=expected); "
                + "print(json.dumps(probs)); "
                + "sys.exit(0 if not probs else 2)";
        Process proc = new ProcessBuilder(pythonExe, "-c", script, v52Baseline ? "v52" : "v53")
                .redirectErrorStream(true)
                .start();
        try (var os = proc.getOutputStream()) {
            os.write(catalogJson.getBytes(StandardCharsets.UTF_8));
        }
        String output = new String(proc.getInputStream().readAllBytes(), StandardCharsets.UTF_8).trim();
        int code = proc.waitFor();
        if (expectValid) {
            assertEquals(0, code, label + " expected valid Python catalog, got: " + output);
        } else {
            assertNotEquals(0, code, label + " expected Python catalog validation to FAIL, but got pass: " + output);
        }
    }

    private static Map<String, String> snapshotRows(Statement sql, String schema) throws SQLException {
        Map<String, String> out = new LinkedHashMap<>();
        for (String table : List.of("financial_accounts", "financial_transactions", "account_movements")) {
            try (var rs = sql.executeQuery("SELECT COALESCE(string_agg(to_jsonb(t)::text, '|' ORDER BY t.id::text), '') FROM "
                    + schema + "." + table + " t")) {
                assertTrue(rs.next());
                out.put(table, rs.getString(1));
            }
        }
        return out;
    }

    private static BigDecimal netBalance(Statement sql, UUID accountId) throws SQLException {
        try (var rs = sql.executeQuery("SELECT a.opening_balance + COALESCE(SUM(CASE WHEN m.movement_direction = 'INCREASE' "
                + "THEN m.amount WHEN m.movement_direction = 'DECREASE' THEN -m.amount ELSE 0 END), 0) "
                + "FROM financial_accounts a LEFT JOIN account_movements m ON m.account_id = a.id "
                + "WHERE a.id = '" + accountId + "' GROUP BY a.opening_balance")) {
            assertTrue(rs.next());
            return rs.getBigDecimal(1);
        }
    }
}
