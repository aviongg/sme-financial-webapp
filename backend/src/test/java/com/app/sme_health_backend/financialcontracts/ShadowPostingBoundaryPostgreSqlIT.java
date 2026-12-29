package com.app.sme_health_backend.financialcontracts;

import com.app.sme_health_backend.testsupport.DisposablePostgres;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Statement;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Proves on real PostgreSQL the failure boundary that {@code PostingPort} requires. It uses throwaway tables, because
 * the ledger does not exist yet; the ledger package must pass the same cases through its own implementation.
 */
class ShadowPostingBoundaryPostgreSqlIT extends DisposablePostgres {
    private static final String CHECK_NOW = "SET CONSTRAINTS boundary_test.journal_balances IMMEDIATE";
    private static final String CHECK_LATER = "SET CONSTRAINTS boundary_test.journal_balances DEFERRED";
    private Connection connection;

    @BeforeEach
    void createTables() throws SQLException {
        connection = POSTGRES.getPostgresDatabase().getConnection();
        run("""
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
                """);
        connection.setAutoCommit(false);
    }

    @AfterEach
    void dropTables() throws SQLException {
        connection.rollback();
        connection.setAutoCommit(true);
        run("DROP SCHEMA boundary_test CASCADE");
        connection.close();
    }

    @Test
    void aSavepointAloneLosesTheSale() throws SQLException {
        run("INSERT INTO boundary_test.sale VALUES (1)");
        Savepoint savepoint = connection.setSavepoint();
        unbalancedJournal();
        connection.releaseSavepoint(savepoint);
        assertThatThrownBy(connection::commit).hasMessageContaining("journal does not balance");
        connection.rollback();
        assertThat(count("sale")).isZero();
    }

    @Test
    void checkingInsideTheSavepointKeepsTheSaleAndRecordsTheFailure() throws SQLException {
        run("INSERT INTO boundary_test.sale VALUES (1)");
        shadowPostThatFails();
        connection.commit();
        assertThat(count("sale")).isEqualTo(1);
        assertThat(count("line")).isZero();
        assertThat(count("failure")).isEqualTo(1);
    }

    @Test
    void aValidEventStillPostsAfterAFailedOne() throws SQLException {
        run("INSERT INTO boundary_test.sale VALUES (1)");
        shadowPostThatFails();
        balancedJournal(2);
        connection.commit();
        assertThat(count("line")).isEqualTo(2);
    }

    @Test
    void theCheckMustReturnToDeferredBeforeTheNextJournal() throws SQLException {
        balancedJournal(1);
        run(CHECK_NOW);
        assertThatThrownBy(() -> balancedJournal(2)).hasMessageContaining("journal does not balance");
        connection.rollback();

        balancedJournal(1);
        run(CHECK_NOW);
        run(CHECK_LATER);
        balancedJournal(2);
        connection.commit();
        assertThat(count("line")).isEqualTo(4);
    }

    @Test
    void authoritativeFailureCancelsTheSale() throws SQLException {
        run("INSERT INTO boundary_test.sale VALUES (1)");
        unbalancedJournal();
        assertThatThrownBy(() -> run(CHECK_NOW)).hasMessageContaining("journal does not balance");
        connection.rollback();
        assertThat(count("sale")).isZero();
        assertThat(count("failure")).isZero();
    }

    private void shadowPostThatFails() throws SQLException {
        Savepoint savepoint = connection.setSavepoint();
        unbalancedJournal();
        assertThatThrownBy(() -> run(CHECK_NOW)).hasMessageContaining("journal does not balance");
        connection.rollback(savepoint);
        run("INSERT INTO boundary_test.failure VALUES (1)");
    }

    private void unbalancedJournal() throws SQLException {
        run("INSERT INTO boundary_test.line VALUES (1, 5)");
    }

    private void balancedJournal(int id) throws SQLException {
        run("INSERT INTO boundary_test.line VALUES (" + id + ", 5)");
        run("INSERT INTO boundary_test.line VALUES (" + id + ", -5)");
    }

    private int count(String table) throws SQLException {
        try (Statement sql = connection.createStatement();
             ResultSet rows = sql.executeQuery("SELECT count(*) FROM boundary_test." + table)) {
            rows.next();
            return rows.getInt(1);
        }
    }

    private void run(String statement) throws SQLException {
        try (Statement sql = connection.createStatement()) {
            sql.execute(statement);
        }
    }
}
