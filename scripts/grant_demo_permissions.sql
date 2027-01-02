-- Demo runtime & backup grants preserving least-privilege migration restrictions.
-- Do NOT blanket-grant UPDATE/DELETE ON ALL TABLES: demo_roles_init.sql sets
-- ALTER DEFAULT PRIVILEGES FOR ROLE finsight_migrator before Flyway runs, and
-- V12/V15/V17/V32/V36/V45/V46/V49/V52/V53 intentionally restrict immutable tables.
GRANT USAGE ON SCHEMA public TO finsight_app, finsight_backup;
GRANT USAGE, SELECT ON ALL SEQUENCES IN SCHEMA public TO finsight_app;
GRANT SELECT ON ALL TABLES IN SCHEMA public TO finsight_backup;
GRANT SELECT ON ALL SEQUENCES IN SCHEMA public TO finsight_backup;

-- Re-affirm critical immutability and migration-history boundaries defensively.
REVOKE ALL PRIVILEGES ON TABLE public.flyway_schema_history FROM finsight_app;

REVOKE ALL PRIVILEGES ON TABLE public.financial_transactions FROM finsight_app;
GRANT SELECT, INSERT ON TABLE public.financial_transactions TO finsight_app;
GRANT UPDATE (id) ON TABLE public.financial_transactions TO finsight_app;

REVOKE ALL PRIVILEGES ON TABLE public.account_movements FROM finsight_app;
GRANT SELECT, INSERT ON TABLE public.account_movements TO finsight_app;
