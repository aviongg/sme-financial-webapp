package com.app.sme_health_backend.financialcontracts;

import com.app.sme_health_backend.testsupport.DisposablePostgres;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.UnexpectedRollbackException;
import org.springframework.transaction.support.TransactionTemplate;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Statement;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Proves the failure boundary that {@code PostingPort} requires, on real PostgreSQL and through the application's own
 * transaction manager and database role. It uses throwaway tables, because the ledger does not exist yet; the ledger
 * package must pass the same cases through its own implementation.
 */
@SpringBootTest
class ShadowPostingBoundaryPostgreSqlIT extends DisposablePostgres {
    private static final String CHECK_NOW = "SET CONSTRAINTS boundary_test.journal_balances IMMEDIATE";
    private static final String CHECK_LATER = "SET CONSTRAINTS boundary_test.journal_balances DEFERRED";
    @Autowired private JdbcTemplate jdbc;
    @Autowired private PlatformTransactionManager transactionManager;
    private TransactionTemplate userAction;

    @BeforeEach
    void createTables() throws SQLException {
        userAction = new TransactionTemplate(transactionManager);
        asAdmin("""
                CREATE SCHEMA boundary_test;
                CREATE TABLE boundary_test.sale (id INT PRIMARY KEY);
                CREATE TABLE boundary_test.failure (sale_id INT NOT NULL);
                CREATE TABLE boundary_test.line (journal_id INT NOT NULL, amount NUMERIC(19, 4) NOT NULL);
                CREATE FUNCTION boundary_test.check_balance() RETURNS trigger LANGUAGE plpgsql AS $$
                BEGIN
                    IF (SELECT SUM(amount) FROM boundary_test.line WHERE journal_id = NEW.journal_id) <> 0 THEN
                        RAISE EXCEPTION 'journal does not balance' USING ERRCODE = '23514';
                    END IF;
                    RETURN NULL;
                END $$;
                CREATE CONSTRAINT TRIGGER journal_balances AFTER INSERT ON boundary_test.line
                    DEFERRABLE INITIALLY DEFERRED FOR EACH ROW EXECUTE FUNCTION boundary_test.check_balance();
                GRANT USAGE ON SCHEMA boundary_test TO finsight_app;
                GRANT SELECT, INSERT ON ALL TABLES IN SCHEMA boundary_test TO finsight_app;
                """);
    }

    @AfterEach
    void dropTables() throws SQLException {
        asAdmin("DROP SCHEMA boundary_test CASCADE");
    }

    @Test
    void aSavepointAloneLosesTheSale() {
        assertThatThrownBy(() -> userAction.executeWithoutResult(tx -> {
            sale();
            Savepoint savepoint = savepoint();
            unbalancedJournal();
            release(savepoint);
        })).hasStackTraceContaining("journal does not balance");
        assertThat(count("sale")).isZero();
    }

    @Test
    void checkingInsideTheSavepointKeepsTheSaleAndRecordsTheFailure() {
        userAction.executeWithoutResult(tx -> {
            sale();
            shadowPostThatFails();
        });
        assertThat(count("sale")).isEqualTo(1);
        assertThat(count("line")).isZero();
        assertThat(count("failure")).isEqualTo(1);
    }

    @Test
    void aFailureThatCrossesATransactionalMethodLosesTheSaleEvenWhenCaught() {
        assertThatThrownBy(() -> userAction.executeWithoutResult(tx -> {
            sale();
            Savepoint savepoint = savepoint();
            // What a @Transactional posting method does when it throws instead of handling the failure itself.
            assertThatThrownBy(() -> new TransactionTemplate(transactionManager).executeWithoutResult(inner -> {
                unbalancedJournal();
                jdbc.execute(CHECK_NOW);
            })).hasStackTraceContaining("journal does not balance");
            rollbackTo(savepoint);
        })).isInstanceOf(UnexpectedRollbackException.class);
        assertThat(count("sale")).isZero();
    }

    @Test
    void aValidEventStillPostsAfterAFailedOne() {
        userAction.executeWithoutResult(tx -> {
            sale();
            shadowPostThatFails();
            balancedJournal(2);
        });
        assertThat(count("sale")).isEqualTo(1);
        assertThat(count("line")).isEqualTo(2);
    }

    @Test
    void theCheckMustReturnToDeferredBeforeTheNextJournal() {
        assertThatThrownBy(() -> userAction.executeWithoutResult(tx -> {
            balancedJournal(1);
            jdbc.execute(CHECK_NOW);
            balancedJournal(2);
        })).hasStackTraceContaining("journal does not balance");

        userAction.executeWithoutResult(tx -> {
            balancedJournal(1);
            jdbc.execute(CHECK_NOW);
            jdbc.execute(CHECK_LATER);
            balancedJournal(2);
        });
        assertThat(count("line")).isEqualTo(4);
    }

    @Test
    void authoritativeFailureCancelsTheSale() {
        assertThatThrownBy(() -> userAction.executeWithoutResult(tx -> {
            sale();
            unbalancedJournal();
            jdbc.execute(CHECK_NOW);
        })).hasStackTraceContaining("journal does not balance");
        assertThat(count("sale")).isZero();
        assertThat(count("line")).isZero();
        assertThat(count("failure")).isZero();
    }

    private void shadowPostThatFails() {
        Savepoint savepoint = savepoint();
        unbalancedJournal();
        assertThatThrownBy(() -> jdbc.execute(CHECK_NOW)).hasStackTraceContaining("journal does not balance");
        rollbackTo(savepoint);
        jdbc.update("INSERT INTO boundary_test.failure VALUES (1)");
    }

    private void sale() {
        jdbc.update("INSERT INTO boundary_test.sale VALUES (1)");
    }

    private void unbalancedJournal() {
        jdbc.update("INSERT INTO boundary_test.line VALUES (1, 5)");
    }

    private void balancedJournal(int id) {
        jdbc.update("INSERT INTO boundary_test.line VALUES (?, 5)", id);
        jdbc.update("INSERT INTO boundary_test.line VALUES (?, -5)", id);
    }

    private Savepoint savepoint() {
        return jdbc.execute((ConnectionCallback<Savepoint>) Connection::setSavepoint);
    }

    private void rollbackTo(Savepoint savepoint) {
        jdbc.execute((ConnectionCallback<Void>) connection -> {
            connection.rollback(savepoint);
            return null;
        });
    }

    private void release(Savepoint savepoint) {
        jdbc.execute((ConnectionCallback<Void>) connection -> {
            connection.releaseSavepoint(savepoint);
            return null;
        });
    }

    private int count(String table) {
        return jdbc.queryForObject("SELECT count(*) FROM boundary_test." + table, Integer.class);
    }

    private static void asAdmin(String statement) throws SQLException {
        try (Connection connection = POSTGRES.getPostgresDatabase().getConnection();
             Statement sql = connection.createStatement()) {
            sql.execute(statement);
        }
    }
}
