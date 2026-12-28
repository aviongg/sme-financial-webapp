# Zarwia rules for AI assistants

These rules apply to every assistant working in this repository, for either developer.
[CONTRIBUTING.md](CONTRIBUTING.md) is the shared policy for branches, reviews, tests, migrations and
AI-generated code. Read it first. `backend/AGENTS.md` and `frontend/AGENTS.md` add rules for their folders.
The product was called FinSight, and much of the code and documentation still uses that name.

## 1. Where to work

1. Start from the latest `main`, on a new short-lived branch. `dev/fatima`, `dev/suleman` and the old
   `integration/`, `handoff/` and `candidate` branches are history. Do not work on them.
2. Do one bounded task per branch, and stay within what the person asked for.
3. Open a pull request into `main`. Never push to `main`, approve a pull request or force-push a shared
   branch. Merge only as [CONTRIBUTING.md](CONTRIBUTING.md#merging) allows. Delete a branch or tag only
   when a developer asks for that exact step.
4. Do routine work without asking at each step: branch, implement approved requirements, test, commit, push
   the branch, open the pull request and fix ordinary failures. Finish the work before requesting review.
   Record assumptions in the pull request. Stop and ask about the items CONTRIBUTING.md lists as needing
   both developers, unapproved features, possible loss of work, and anything that affects cost or ownership.
5. Preserve work you did not create. Check `git status` first, stage files by name, and never reset,
   clean, stash or overwrite someone else's changes.
6. Give each assistant working at the same time its own branch and its own checkout or worktree.

## 2. Who leads what

The table in [CONTRIBUTING.md](CONTRIBUTING.md#who-leads-what) names the lead for each area. If a task
crosses into the other developer's area or a shared file, say so in the pull request and keep that part small.
There must be one authoritative calculation for each financial figure. Reuse it; never add a second.

## 3. Current baseline

- `main` holds the complete v3.1 application: accounts, transactions, obligations, invoices and bills,
  projects, inventory, commissions, foreign exchange, reports, health score, forecasts and document review.
- It has no complete balanced general ledger, statutory tax filing or certified accounting compliance.
  Do not describe it as if it does.
- Flyway migrations V1 to V52 are frozen.
- Documents under `docs/` that name another branch, an older commit or older migration numbers are dated
  records. Use them as evidence of what happened, not as instructions.

---

## 4. Financial & Architecture Discipline

1.  **Backend Calculation Authority:** All financial balances, outstanding amounts, funding gaps, forecasts, FX gains/losses, and scores originate from the backend. The UI formats and validates inputs, but never re-computes financial authority.
2.  **No Live Mock Fallback:** Live mode (`NEXT_PUBLIC_DATA_MODE=live`) must surface real backend API failures. No synthetic mock fallback in live mode. Explicit demo mode (`NEXT_PUBLIC_DATA_MODE=demo`) remains isolated.
3.  **Preserve Existing Financial Model:** Historical monthly records, `health-score-v1` weights (30/25/20/15/10), normalization formulas, and deterministic advice engines must not be redesigned or broken.
4.  **Currency Scale & Precision:** Use `BigDecimal` with currency-specific scale based on metadata (e.g. JPY scale 0, BHD scale 3, PKR/USD scale 2) and separate FX rate precision (scale 6).
5.  **Database & Migration Discipline:**
    *   Migrations V1–V52 must never be modified, renamed or deleted.
    *   Suleman allocates new numbers from V53. Never assume a number is free because it is absent locally.
    *   Runtime role (`finsight_app`) remains restricted to DML only. Migrations run under the `finsight_migrator` role.
6.  **Security Controls:**
    *   Preserve parent-user locking on MFA enrollment and pending session lifecycle validation.
    *   Preserve AES-256-GCM encryption with mandatory production ConfigTree secret `crypto_key_k1`.
    *   Preserve immutable document extractions and append-only correction triggers.

---

## 5. Verification & Evidence Rules

1.  **No False Claims of Execution:** Historical recorded test evidence must not be presented as a fresh local run.
2.  **Distinguish Verification Tiers:**
    *   *Unit / Regression Suites:* Fast local execution without external services.
    *   *PostgreSQL Integration Tests:* Requires disposable PostgreSQL instance (embedded or container). Exclusions (`DatabaseRolePrivilegesPostgreSqlIT`, `PostgreSqlTlsConnectionIT`) are conditional on unavailable production fixtures and must be explicitly reported in evidence.
    *   *Production Gates:* Container image builds, PostgreSQL 17 TLS/HBA, staging recovery drills, persistent volume recreation, real browser journeys, and external provider deliveries (Google Vision, SMTP, WhatsApp) are separate gates and must be recorded as pending until run on capable infrastructure.
3.  **Active Work:** Check open pull requests before starting, to see which shared files and migration numbers are in use.
