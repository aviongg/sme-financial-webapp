-- V53 (S1): Protect posted cash records (financial_transactions and account_movements).
--
-- Financial transactions and account movements represent immutable posted cash-ledger events.
-- Direct UPDATE, DELETE, and TRUNCATE are forbidden at the PostgreSQL trigger and privilege
-- layers; legitimate corrections must record a reversal transaction via TransactionReverseService
-- (or domain reversal services).
--
-- Row-locking compatibility note:
--   TransactionReverseService.postReversal() and ProjectFinancialAttributionService acquire
--   SELECT ... FOR UPDATE pessimistic locks via FinancialTransactionRepository.findForUpdateByIdAndBusinessId().
--   PostgreSQL requires UPDATE privilege on at least one column of the locked table to execute
--   SELECT ... FOR UPDATE. Therefore finsight_app retains ONLY column-level UPDATE (id) on
--   financial_transactions, while all financial, date, account, counterparty, business, and
--   reversal columns have no UPDATE privilege AND trg_financial_transactions_append_only blocks
--   every row UPDATE unconditionally (including updates to id). account_movements does not use
--   FOR UPDATE locking and grants only SELECT and INSERT to finsight_app.

CREATE FUNCTION enforce_posted_cash_immutability() RETURNS TRIGGER AS $$
BEGIN
    IF TG_OP = 'TRUNCATE' THEN
        RAISE EXCEPTION 'Posted cash ledger table % is append-only and cannot be truncated; record a reversal instead', TG_TABLE_NAME
            USING ERRCODE = '55000';
    END IF;
    IF TG_TABLE_NAME = 'financial_transactions' THEN
        RAISE EXCEPTION 'Posted financial transactions are append-only (% attempted); record a reversal transaction instead', TG_OP
            USING ERRCODE = '55000';
    END IF;
    IF TG_TABLE_NAME = 'account_movements' THEN
        RAISE EXCEPTION 'Posted account movements are append-only (% attempted); record a reversal transaction instead', TG_OP
            USING ERRCODE = '55000';
    END IF;
    RAISE EXCEPTION 'Posted cash ledger records are immutable (% on %)', TG_OP, TG_TABLE_NAME
        USING ERRCODE = '55000';
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_financial_transactions_append_only
    BEFORE UPDATE OR DELETE ON financial_transactions
    FOR EACH ROW EXECUTE FUNCTION enforce_posted_cash_immutability();

CREATE TRIGGER trg_financial_transactions_no_truncate
    BEFORE TRUNCATE ON financial_transactions
    FOR EACH STATEMENT EXECUTE FUNCTION enforce_posted_cash_immutability();

CREATE TRIGGER trg_account_movements_append_only
    BEFORE UPDATE OR DELETE ON account_movements
    FOR EACH ROW EXECUTE FUNCTION enforce_posted_cash_immutability();

CREATE TRIGGER trg_account_movements_no_truncate
    BEFORE TRUNCATE ON account_movements
    FOR EACH STATEMENT EXECUTE FUNCTION enforce_posted_cash_immutability();

DO $$
BEGIN
    REVOKE ALL PRIVILEGES ON TABLE financial_transactions FROM PUBLIC;
    REVOKE ALL PRIVILEGES ON TABLE account_movements FROM PUBLIC;

    IF EXISTS (SELECT 1 FROM pg_roles WHERE rolname = 'finsight_app') THEN
        REVOKE ALL PRIVILEGES ON TABLE financial_transactions FROM finsight_app;
        GRANT SELECT, INSERT ON TABLE financial_transactions TO finsight_app;
        -- Column-level UPDATE on the surrogate PK alone allows SELECT ... FOR UPDATE row locking
        -- while preventing column-level UPDATE on every financial/business column; triggers block all UPDATEs.
        GRANT UPDATE (id) ON TABLE financial_transactions TO finsight_app;

        REVOKE ALL PRIVILEGES ON TABLE account_movements FROM finsight_app;
        GRANT SELECT, INSERT ON TABLE account_movements TO finsight_app;
    END IF;

    IF EXISTS (SELECT 1 FROM pg_roles WHERE rolname = 'finsight_backup') THEN
        REVOKE ALL PRIVILEGES ON TABLE financial_transactions FROM finsight_backup;
        GRANT SELECT ON TABLE financial_transactions TO finsight_backup;

        REVOKE ALL PRIVILEGES ON TABLE account_movements FROM finsight_backup;
        GRANT SELECT ON TABLE account_movements TO finsight_backup;
    END IF;
END $$;
