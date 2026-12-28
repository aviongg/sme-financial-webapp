# Current Phase 2 implementation state

> **Historical record.** This document describes earlier work and may name branches, commits and migration numbers that are no longer current. For how to work today, see [CONTRIBUTING.md](../../CONTRIBUTING.md).

## Zarwia v3.1 presentation application completion — 17 November 2026 (Asia/Karachi)

User-authorized isolated branch `integration/finsight-production-candidate-v3.1`,
worktree `tmp/finsight-production-candidate-v3.1`, created at exact frozen v3
`23e28c12bcd593be824d30cda0a2b79dcbe9d1f5`. First operation: no-ff merge of complete
DEF-11 `36802558ae185dd073fb99cda863d57013afacca`, merge
`a1e077e959e86ad2aaddf9709a2559fb8db1acca`, no conflicts.
Completed application/frontend ownership: DEF-09 activity copy, DEF-12 evidence
selection, DEF-14 relationships, DEF-16 query prefill, DEF-19 login/Back, DEF-20
mobile business context, safe DEF-15 camera entry; related EN/UR copy/tests and
presentation branding where approved; frontend next/eslint-config-next to verified
16.4.5 with pnpm frozen lock. Preserve DEF-11 session/draft isolation and existing
provider/accounting boundaries. No backend contract/financial/migration change.
Claude owns deployment/infrastructure; no .github, Docker or deployment scripts
are reserved for editing here. No deployment, main/Suleman change, customer data
or live provider activation. Existing worktrees/untracked files remain untouched.

Completed application/test head: `4a2e2af40bef55aea9abe87a999365ccbab180ab`.
DEF-11 is integrated, and the requested DEF-09/12/14/16/19/20 flows are corrected.
DEF-15 has separate camera entry without removing PDF/file upload; device behavior
remains unverified. The historical suite caught an introduced registration-hint
regression; `d3c5f69a18032c56558a4a01a16b30fce9cf4796` fixes it with stronger
Back/Forward/reload coverage. No assertion suppression or infrastructure edits.
Normal `pnpm test:browser:product` now enforces 36 real product/presentation checks
plus nine real DEF-11 multi-tab journeys. Legacy explicit `--candidate-v2` replay
remains available for the original independent provider QA. Frontend 488, strict
OSV/npm audits, OCR/HTTPS, historical and provider gates pass; full results and
remaining operator/device/production-target conditions are in
[the v3.1 release report](../release/CANDIDATE_V31_PRESENTATION_RELEASE.md).
Final exact-head hosted runs are dispatched manually because existing push
filters omit v3.1; Claude's workflow/deployment ownership remains intact. This is
an application handoff for private synthetic staging, not a deployment or pilot
approval. Resolve the documentation-publication HEAD from Git and verify origin;
do not substitute another worktree, source fix head or an older CI run.


## Candidate v3 Stage C application disclosure integration — 16 November 2026

Authorized continuation from exact Stage B `ce3d1b06436c478b71f792b700b8e42467ad5e84`
on `integration/finsight-production-candidate-v3`. Normal no-ff merge of exact
WhatsApp fix `7ecf6097779cbb64963baf3f50f6bb724f0dd140` is
`10e4b71937177b3957f3c333117b06abfec22156`, without conflicts. Source fix is based
on Stage-A `93c268d`, so Stage-B-only demo and historical-driver changes are
explicitly retained. CI/package/lockfile, shutdown scripts, migrations and all
original independent DEF-08 assertions remain unchanged from Stage B.
Reserved: read-only contract/security verification, pinned full regression and
Stage-C evidence/docs only. Do not modify shutdown tooling or integrate Claude's
unfinished correction. Candidate v3 remains non-final pending that separate fix
and existing Docker/operator/production acceptance conditions. Current report:
`docs/release/CANDIDATE_V3_STAGE_C_VERIFICATION.md` (verification in progress).
Combined verification head `5cf46349272960baadd261140a61aebc8602a5b6` passed full
hosted release/security/historical CI: backend 1,837 cases (one Windows-only skip
on Linux), all 91 PostgreSQL classes/485 cases (zero skips), frontend 482/type/lint/
build, OCR 248, operations 63/17/14, real product 26/smoke 6, historical 86, expanded
provider browser 10 and standalone 3 CSS/21 JS assets. Local Windows unit has the
complementary symlink skip; all 12 demo contracts, 12 capability PostgreSQL cases
and 15 explicit OCR HTTPS checks passed. BOTH original independent DEF-08 assertions
pass unchanged against combined real Spring/PostgreSQL with EMPTY delivery history.
Extra capability probe: strict two-field/no-secret response, anonymous 401, all four
write verbs 405 with valid CSRF, exact account/transaction/month/delivery facts equal.
DEF-08 is resolved in tested disclosure scenarios, not real-provider acceptance.
Shutdown source is unchanged from Stage B and its separate correction is not
integrated; candidate stays NON-FINAL pending that review/integration plus Docker/
operator and production acceptance conditions. Original Stage-A/B red evidence is
retained. Final containing publication and its own CI status are reported outside
this file; no app/test/gate/shutdown source changes after the verified merge.


## Candidate v3 Stage B integration — 16 November 2026 (Asia/Karachi)

Authorized continuation on `integration/finsight-production-candidate-v3` from
exact Stage-A `93c268dacf9825f600f8e7997f6db1ad63c40ecb`; normal no-ff merge of
exact final demo tooling `086957dfdb421e1d62bed64c43e124c97cc1f915` is
`ce68723e5526b98b70be4cd74984ebc3438b0b54`. Two expected textual conflicts in
validation.yml/package.json were resolved as a union, preserving Stage-A provider,
security, historical and full v3 gates plus the new standalone gate.
Reserved: integration gate preservation, disposable verification and Stage-B
release evidence/handoff only. Production application functionality and V1–V52
are unchanged. No incomplete WhatsApp fix, public tunnel or deployment is included.
Docker CLI is absent on this Windows host; full init/start/stop rehearsal remains
unverified. Corrected demo behavior is reviewed/tested only within explicit fixture
and runtime boundaries. Existing DEF-08 empty-history P1 remains open; v3 is not final.
Results: `docs/release/CANDIDATE_V3_STAGE_B_VERIFICATION.md` (publication pending).
Stage-B verification `aa0b9e15ebc6dd1274983c31b2338fcce7e0e132` passed hosted release/
security, 1,833 unit cases (one Windows-only skip on Linux), all 88 PostgreSQL
classes/473 cases (zero skips), frontend 479/type/lint/build, OCR 248, operations
63/17/14, smoke 6/full 26, provider browser 9 and standalone 3 CSS/21 JS HTTP 200.
Windows unit also passed with one symlink skip; all 12 demo contracts, five new
seeder PostgreSQL cases and explicit HTTPS 15 passed locally. Five seeded logins
and 40 memberships were verified through real disposable Spring; salesperson
general financial read remains 403. Positive PID/start-time owned-child shutdown
passed. Original hosted historical phase-two re-login/navigation race was retained;
the narrow driver repair awaits authenticated inline settings before navigation,
preserving all assertions; all five drivers/86 checks then pass locally.
Open: DEF-08 empty-history WhatsApp P1; demo container-name shutdown without runtime
ownership proof (safe Docker-function-only negative fixture); full Windows/Docker
operator drill (Docker absent), plus existing production acceptance conditions.
No application/migration/demo-source changes beyond the exact authorized merge.
Final containing publication and its own CI statuses are reported outside this file.


## Candidate v3 Stage A integration — 16 November 2026 (Asia/Karachi)

Authorized isolated branch `integration/finsight-production-candidate-v3`, worktree
`tmp/finsight-production-candidate-v3`, created at exact frozen v2
`71ac4e0e7e74cbfe2f08fe3a049d37cd26b0c7c3`. Normal no-ff merges include exact
provider disclosure `0f3729f27a015457b3a3aee98deea6ea1a9244e4` and historical
browser reconciliation `380acac342cc162f11e39c2a33651d2b916802ab`, without conflicts.
Reserved integration edits: CI branch conditions/required historical gate, release
verification evidence and this handoff only. No migration, business logic, provider
activation or demo-tooling integration. Independent v2 QA remains historical at
`a70f1860628c4d0659ba86a90c4366f81fb2f5c6`; it is not v3 runtime evidence.
Stage A is not final; demo-tooling Stage B requires separate authorization.
Current results will be recorded in `docs/release/CANDIDATE_V3_STAGE_A_VERIFICATION.md`.
Stage-A verification head `3ab1069615932664c570336da2306d2d84a915d3` passed hosted
release/security/historical workflows: 1,821 Linux unit cases (0 skips), all 87
PostgreSQL classes/468 cases, frontend 473/type/lint/build, OCR 248, operations
63/17/14, real smoke 6/full 26, provider fixture browser 9 and historical 86 checks.
Local full unit has one Windows symlink-capability skip; explicit OCR HTTPS is 15/15.
Independent original DEF-08 retest remains RED: Copilot fallback now passes;
WhatsApp delivery rows pass EN/UR but the outbound card still lacks disclosure
when history is empty. Do not claim full DEF-08 closure. DEF-11 remains a UX/product
decision; tenant isolation is unchanged. Demo-tooling and external deployment/
provider/recovery acceptance remain pending. Final containing publication adds
test/evidence/docs only; exact remote SHA is reported outside this file.


## Historical browser reconciliation — 16 November 2026

User authorizes test/fixture-only reconciliation on
`test/finsight-v2-historical-browser-reconciliation`, isolated worktree
`tmp/finsight-v2-browser-reconciliation`, starting exactly at frozen v2
`71ac4e0e7e74cbfe2f08fe3a049d37cd26b0c7c3`.
Reserved: the five named historical browser drivers, their synthetic fixture
helpers, a disposable test runner/configuration, test-only regression checks and
reconciliation evidence. No production application/backend/migration/dependency
upgrade is authorized. Genuine application defects must be documented and that
specific fix stopped. Candidate v2/main/source branches remain untouched.
Original supplemental failures remain in `docs/release/CANDIDATE_V2_VERIFICATION.md`.

Reconciled results: landing 20/20, main 24/24, extra 10/10, risk 12/12;
phase-two 19 passed plus a hard **P1 DEF-08** failure: deterministic
`provider_unavailable` Copilot answer retains only the status-derived AI badge.
No application fix attempted. The historical aggregate remains RED.
Frontend 468/468 tests, TypeScript, production webpack build passed;
ESLint zero errors / 51 existing application warnings. Declared Playwright
Chromium, disposable loopback 13100/18080 only. No real backend/provider claim.
See `docs/release/CANDIDATE_V2_HISTORICAL_BROWSER_RECONCILIATION.md` and its
committed JSON evidence for original/repaired coverage and clean-clone commands.
Dedicated strict historical CI preserves artifacts for 90 days; check hosted
status against the published head. Do not merge into candidate v2/main.

## Candidate v2 integration — 16 November 2026 (Asia/Karachi)

Authorized branch `integration/finsight-production-candidate-v2`, isolated worktree
`tmp/finsight-production-candidate-v2`, created exactly from candidate v1
`493cda58de25f8815e1b0b73d5bb385dfcd997f9`. Normal no-ff merges include core
`f9d686da811ae9f53c7a0dd6c1414601085356f0` and frontend
`be4441644fe4f7d57406e098ac3b3713911a8ad3`, without conflicts or overlapping files.
Other branches/worktrees and frozen infrastructure HEAD remain untouched.

Reserved scope: existing CI trigger/branch conditions for v2; additive integration
contract/browser verification and candidate-v2 evidence/runbook/state. Fixes limited
to integration regressions or essential candidate blockers supported by evidence.
No migration, financial policy or unrelated feature change is reserved. DEF-22 was
retracted: actual inventory writes are `/api/inventory/**`; retained stock history
reads stay available under disabled modules and existing role/tenant checks.
Current evidence: `docs/release/CANDIDATE_V2_VERIFICATION.md` and its provenance
JSON. Published CI head `d3a613f01dc98d4ca50efe59178b1fae37869d20` passed 1,821
Linux unit cases, all 87 PostgreSQL classes/468 cases, frontend 463/type/lint/build,
OCR/ops, smoke 6/full browser 20 and security. Additive v2 browser gate is published
at `399764bce1cb3fe690aecefd9eac11621334d60d`, with 26 real cross-stack checks
passing locally. Full local unit passed with one Windows symlink capability skip;
Linux ran it with zero skips. Five supplemental historical synthetic UI drivers
failed (one cash-forecast driver passed 11 checks); no suppressed assertions or
speculative product fixes. Existing DEF-08/10/11 and DEF-12–20 carry forward to QA;
DEF-22 remains retracted. Final containing evidence commit is discoverable via
git log and its exact remote HEAD is reported outside the commit. No merge to
main, deployment or further feature scope.

## Production security/recovery continuation — 14 November 2026 (Asia/Karachi)

User independently accepted infrastructure HEAD `28bc6ba6fd49e35ebc0626e698a1a803e337c8b5`
and explicitly authorized dependency triage/minimal upgrades, V52 paired recovery,
integrated production privilege tests and release evidence hardening on the same
`codex/production-closure-infra-tests` branch. Remote and clean status verified after fetch.
Core recurring concurrency, monthly read/materialization, document path validation and
financial lifecycle behavior remain Claude-owned; their failing assertions/evidence stay intact.
The `ec7323c` health/readiness implementation is frozen for review; no second probes.

Editing reservation: frontend package/lock/workspace dependency declarations; OCR
`pyproject.toml`/tested constraints; dependency audit/triage and release evidence scripts;
backup/recovery scripts, fixtures and versioned recovery/grant inventories; integrated
production/disposable grant acceptance tests and additive test-support catalog/drill tools;
CI workflows, artifact/image metadata and release/staging/backup documentation.
Follow-up reservation after hosted run 43601102295: frontend root layout font-source
imports plus pinned same-family font assets/licenses/provenance and integrity check.
The separate browser build exposed a next/font/google remote-URL parsing failure;
remove this build-time network dependency without changing UI/accounting/session flows.
No migration reserved or V1–V52 edit authorized. Disposable synthetic targets only;
no demo/customer data, deployment or paid/live provider activation.
Six scoped commits through `bfeca63fb51fe81705622b8dfc37ee1ef4bc15f0` were
successfully published and recovered clean after shutdown; baseline unchanged.
Current handoff: `docs/release/CONTINUATION_HANDOFF.md`; full commit list, individual
advisory triage, validation evidence and external PG17/operator gates are recorded
there. Strict OSV now zero matches/errors; full V52 catalog/grant inventory and
paired DB/document/key verifier added. Overall release remains RED on unchanged
core tests and external acceptance. No merge or provider/deployment activation.

## Production closure infrastructure — 13–14 November 2026 (Asia/Karachi)

Release-engineering work is isolated on `codex/production-closure-infra-tests`,
created exactly from published baseline `153e94b214ba24ac1d81a094eff3805334edaad9`.
The demo checkout, canonical handoff branch and other development branches are read-only.
Scope: reproducible validation, CI, operational probes and release/recovery documentation.
No financial implementation, accounting policy, OCR recognition semantics or V1–V52 migration edits.

Shared-file reservation for this worktree: `backend/pom.xml`, frontend dependency
manifest/lockfiles and browser harness, Docker build/Compose health configuration,
`scripts/test_production_configuration.py`, release verification scripts,
`docs/PRODUCTION_RUNBOOK.md`, `docs/phase2/DEVELOPMENT_SETUP.md` and this entry.
Additional reservations after the audit: `scripts/audit_dependencies.py`,
backup validation/tests, the stale landing session-hint assertion and one explicit
upload link event type needed by TypeScript. No authentication behavior changes.
Operational probe ownership also covers the additive health controller/tests,
frontend health route and the production Hikari connection-acquisition bound.
Independent PostgreSQL verification additionally reserves the synthetic score JSON
and fixture-read assertion in `financialquery/FinancialQueryPostgreSqlIT.java`.
Its stored component keys do not match `ComponentScoresDto`, causing fallback warnings
while the read-only test passes. Only the fixture contract is repaired; values,
production scoring, financial services and migrations remain unchanged.
New CI/release files are owned by this closure task. No migration reserved.
Measured results, remaining external gates and resumption instructions are recorded in
[the release closure record](../release/PRODUCTION_CLOSURE.md); historical entries below
are not current V52 release acceptance.

Delivered scoped commits: `b3ebd83` (frozen pnpm/declared Playwright, baseline frontend
test/type repairs), `ec7323c` (private health/readiness probes and release tags),
`7f13a0a` (pinned CI gates, portable browser, report integrity and security inventory),
`3adcbbe` (valid synthetic score fixture plus the newly exposed invariant).
First three were pushed and remote verified before clean-clone CI; the containing
documentation/publication commit is discoverable with `git log -1 -- docs/phase2/IMPLEMENTATION_STATE.md`.
No PR, merge, production deployment, financial-service or migration modification.

Fresh evidence on `7f13a0a`: Linux unit 1,789 cases / 1 failure (storage-path contract),
PostgreSQL 80 classes / 447 cases / 1 error (recurring race), frontend 460 plus TypeScript/
lint/webpack and browser smoke 6 checks / 36 page loads passed. OCR/operations and source
secret scan passed. Dependency scan is red (10 packages, 95 advisory records, no lookup
errors). The fixture repair reran 6 PostgreSQL cases: 5 passed / 1 failure, exposing
monthly snapshot materialization under the existing facade read-only assertion.
See [Claude's core follow-up](../release/CORE_BACKEND_FINDINGS.md) and
[dependency findings](../release/DEPENDENCY_FINDINGS.md). No failing assertion was disabled.

Windows-only recovery limits, command/environment evidence, staging/rollback and P1/P2
findings are in the closure record. D: scratch storage is task-local, not a repository
prerequisite. The original checkout remains `dev/fatima` at `228e593` with its existing
untracked DOCX/tmp preserved. Canonical handoff remains exactly `153e94b`.
Next authorized step: Claude resolves the documented backend contracts/race; review
dependency patches and complete real PostgreSQL 17/TLS/images/provider/V52 recovery
acceptance. Require CI statuses through repository rules before release promotion.

## FinSight PK public landing page (`/landing`) — 9 November 2026 (Asia/Karachi), LOCAL ONLY

Frontend-only marketing slice in isolated worktree `C:/Users/Hp/FYP/wt-finsight-landing`, local branch `claude/finsight-pk-landing`, based exactly on `dev/fatima` `228e593cda645a5203073ff7e4241a72ff09473c`; `dev/suleman` `cca8de3ce6f1f6f7dbfefdb506f211495707fd14` was inspected read-only for copy accuracy (re-checked at `b585dda3bfe9f116cad0bd9609199ca16f748f0b` on 10 November 2026: no claim inaccurate). The polish commit `a67eefa` passed the final production-runtime acceptance (standalone `server.js`, landing browser 20/20 plus the supplementary probes); see the implementation record. **Not pushed, not integrated.** No backend, API, migration, financial calculation or score change. `/` remains the authenticated application entry; the root-route swap waits for A+B integration.

Shared-file editing reservations (only these existing files change): `frontend/src/components/layout/IntegrationBoundary.tsx` (explicit public-route allow-list check), `frontend/src/components/auth/AuthScreen.tsx` (optional `?auth=register` initial mode for the Get Started CTA), `frontend/src/components/auth/SessionProvider.tsx` (audit follow-up: initial identity probe deferred only on exact public routes) and this file. **Deploy only with the unified A+B product**: the copy advertises Developer-A capabilities absent from standalone `dev/fatima`. New files live under `frontend/src/app/landing/`, `frontend/src/components/marketing/`, `frontend/src/lib/routing/public-routes.ts`, `frontend/src/lib/i18n/translations/landing.ts`, `frontend/tests/landing*.mjs` and `docs/landing/`. Contract and evidence: [FIN_SIGHT_PK_LANDING_IMPLEMENTATION.md](../landing/FIN_SIGHT_PK_LANDING_IMPLEMENTATION.md).

## Final Developer-B candidate on `dev/fatima` (F09 V35, F06 V36, F08 V37, UX hardening) — 31 October 2026 (Asia/Karachi)

**Status:** the integrated candidate, built locally on `311de78f1b517aaaf09420914ebe6a32371280e1` and verified below, was authorized for publication to `dev/fatima` by **fast-forward only**, after `origin/dev/fatima` was re-checked as `311de78`. The publishing commit is the one that adds [DEVELOPER_B_FINAL_HANDOFF.md](DEVELOPER_B_FINAL_HANDOFF.md); its exact SHA is reported externally and is visible in `git log`. **No Developer-A review, production acceptance or full accounting scope is claimed.** The temporary integration branch `claude/dev-b-integration-v35-v37` was never pushed. Evidence: [integrated candidate JSON](verification/2026-10-31-dev-b-integration-v35-v37.json).

Commits, in integration order: F09 `f44fd6c` (fast-forward, original identity) → F06 Phase B `dcafe76` (cherry-pick of `8ac5da2`; isolated V33 renumbered **V36**) → F08 Phase A `6088d61` (cherry-pick of `cd0f624`) → UX hardening `9cb1272` (clean cherry-pick of `f22a1ed`) → integration tests/alignment `bd84142` → docs `73a7d11` → final privilege-test definitions and handoff. The four source worktrees and commits are unchanged and are kept until Developer-A combined integration is accepted.

* **Migrations:** fresh history exactly **V1–V17, V30 config, V31 dashboard, V32 monthly integrity, V33 F05, V34 F04, V35 F09, V36 F06, V37 F08**; no duplicate version, no Developer-B V18–V29, no V38. Shared and feature fresh-history assertions all expect `1–17, 30–37`; `DeveloperBIntegratedMigrationPostgreSqlIT` proves a populated V34 → V35 → V36 → V37 upgrade preserving actuals, score, configuration, dashboard preferences, F05 budgets and F04 documents, with each new feature's rows surviving later migrations.
* **Conflicts resolved semantically** (full list in the evidence): migration-history tests (complete V1–V37 list; F08's temporary `<= 34` filter removed), `navigation.ts` (`/samples/new` and `/estimates/new`), `AuditEventType` (SAMPLE_* 8 + ESTIMATE_* 9 + INVENTORY_ITEM_* 3), `DisposableDatabaseRolesIT` (estimate + inventory deny statements), `Sidebar`/`MobileNav` (Samples and Inventory entries/actions together), docs. UX hardening applied without conflict; its error-token fix was extended to the later F06 `EstimateRegister`, and `/samples` and `/estimates` nested routes now highlight like the other feature registers (guarded by source tests).
* **Boundaries preserved:** F09 `PLANNED_ONLY`; F06 persisted estimates with exact-fit-only conversion (`conversion_precision_unrepresentable`, no rounding, F05 DRAFT/PLANNED_ONLY target; production code identical to `8ac5da2` except comments); F08 catalog plus non-authoritative stateless WAC preview; F04 non-posting; F05 planning-only. No COGS, stock journal, AR/AP posting, cash/payment effect or `health-score-v1` change.

| Gate | Result |
|---|---|
| Backend default | **1,154 run, 0 failures/errors, 1 existing Windows symlink skip** |
| Accepted PostgreSQL | **41 classes, 196 cases, 0 failures/errors/skips** in eight sequential memory-safe batches (targeted F09/F06/F08/F05/F04/monthly/config/dashboard/role batches first). Production-target `DatabaseRolePrivilegesPostgreSqlIT` and `PostgreSqlTlsConnectionIT` (19 cases) excluded and not accepted |
| Final privilege-test definitions | Test-only follow-up: `DatabaseRolePrivilegesPostgreSqlIT` now defines runtime/backup assertions for the three V35 sample tables (app DML, backup SELECT only), V36 `estimate_project_conversions` (app SELECT+INSERT only) and V37 `inventory_items` (app SELECT+INSERT+UPDATE, no DELETE), plus ALTER/DROP/TRUNCATE denial, exactly matching the migration grants. It compiles; it was **not executed** (no production-target environment) and remains an external release gate. The local equivalent `DisposableDatabaseRolesIT` gained the same coverage inside existing methods: **6/6** plus `DeveloperBIntegratedMigrationPostgreSqlIT` **2/2** re-run green; case counts unchanged. No production code or migration SQL changed |
| Frontend | **158/158**; TypeScript pass; ESLint 0 errors, 1 existing SessionProvider warning; production `next build --webpack` pass |
| Real browser | **11 suites, 181 checks passed**: integrated UX/navigation 11, F09 20, F08 15, F06 Phase B 22, F06 Phase A 14, F05 24, F04 22, F12B 15, F13 16, F02 11 (previously failing in the isolated F06 run; fixed by UX hardening), Pilot 11 |
| Mobile `+` sheet | All **10** actions (Projects, Samples, Invoices, Bills, Inventory, Costing, Reports, monthly entry, scan, upload) at 390×844 and 390×600 in EN and UR/RTL: panel fits the viewport, region scrolls internally, every action visible and unobstructed, close button persists, no horizontal overflow; Samples/Inventory actions navigate |
| Financial isolation | Integrated journey: 18 protected tables whole-row identical, zero write statements except 77 **pre-existing** no-op `score_results` UPDATEs (Hibernate dirty-check inside the unchanged class-level `@Transactional` `AdviceContextService`; rows identical). Feature harnesses: F09/F08/F04 zero protected writes; F06 only one F05 DRAFT planning budget plus lineage |

Browser runs used production Next on 3108 → Spring 8088 because 3100 was held by a stale Codex F09 `next start` server at the time; that process was later identified (Codex node, F09 worktree log) and stopped. The harnesses accept `FINSIGHT_BROWSER_BASE_URL`/`FINSIGHT_BROWSER_BACKEND_PORT` with unchanged defaults.

**Known existing behaviour (technical debt, not a data-integrity failure):** dashboard/advice reads issue no-op `UPDATE score_results` statements (77 in the integrated journey) because they run inside the class-level `@Transactional` `AdviceContextService` (unchanged since before `311de78`) and Hibernate dirty-check flushes identical values. Every score row stayed byte-for-byte identical; no numerical score mutation occurred. Deliberately not changed in this milestone.

**Remaining before or at A+B integration:** Developer-A V18–V29 must become the contiguous bridge between V1–V17 and V30–V37, and every fresh-history assertion (shared and feature) updated to the unified list; execute the production-target role/TLS suites (19 cases) in their acceptance environment; recreate any database that applied isolated F06 V33 or F09 V32; Developer-A review of F06 conversion, F08 draft WAC policy and F09 planning. The sections below are the individual feature records and remain historical for their isolated branches. Final summary: [DEVELOPER_B_FINAL_HANDOFF.md](DEVELOPER_B_FINAL_HANDOFF.md).

## F09 Phase A — PARTIAL_VERIFIED locally, one local commit, not integrated, 31 October 2026 (Asia/Karachi)

**Current status (supersedes the in-progress checkpoint below):** bounded F09 Phase A is implemented and verified in the same worktree/branch on base `311de78f1b517aaaf09420914ebe6a32371280e1` and recorded by one local commit (`feat(samples): add phase-a cost planning`; exact SHA reported externally). **Not pushed, not integrated into `dev/fatima`, no remote F09 branch.** Reciprocal Developer-A review and integration approval remain pending. Migration is **V35__sample_cost_planning_foundation.sql** on this branch only: V35 is **not** on `dev/fatima`, whose published sequence remains V1–V17, V30–V34. `financialBasis=PLANNED_ONLY`; no inventory movements/WAC/COGS, cash, AR/AP, payments, ledger, MonthlyRecord, score, actual project cost, F04 posting or F06 conversion effect.

Measured results ([evidence](verification/2026-10-31-f09-phase-a.json), [contract](F09_PHASE_A_IMPLEMENTATION.md)): F09 unit 65/65; F09 PostgreSQL 11/11; full backend default 1,119 run (1,118 passed, 1 existing Windows symlink skip); full accepted local PostgreSQL 36 classes/184 cases passed (production-target role 15 + TLS 4 cases excluded); fresh history exactly V1–V17, V30–V35 and populated V33→V34→V35; frontend 134/134, TypeScript and ESLint (0 errors, 1 existing SessionProvider warning) re-confirmed on the final tree on 31 October; production webpack build passed; F09 real browser 20/20 checks; seven shared browser regressions 113 checks; 15 unchanged table snapshots and zero protected write statements.

Codex hit its usage limit after all application/browser checks and before the final documentation/commit; Claude completed only the final documentation, the cheap frontend re-confirmation and the local commit, with no source change. Integration risks: V36 (F06 Phase B) and V37 (F08 Phase A) live in separate unintegrated worktrees, and each branch's fresh-history assertions (`CommercialDocumentMigrationPostgreSqlIT`, `MonthlyIntegrityMigrationPostgreSqlIT`) and `AuditEventType`/`Sidebar`/`MobileNav`/`navigation.ts` additions must be merged additively and V1–V37 re-verified; the frontend UX-hardening branch also edits `Sidebar`/`MobileNav`.

## F09 Phase A — reconciled checkpoint (historical), 30 October 2026 (Asia/Karachi)

The user explicitly authorized the SAME F09 worktree `C:/Users/Hp/FYP/wt-f09-sampling-planning` and branch `codex/f09-sampling-planning-phase-a` to advance from `cae92058bca1063a948e4e67e6c8c2694f87aa58` to `311de78f1b517aaaf09420914ebe6a32371280e1`. All 58 WIP files (8 tracked, 50 untracked) were recorded with Git blob/SHA256 hashes and verified in retained stash `3525b88428951a92c7c7f7cf5095a53f685e6e27` before a normal fast-forward and stash application. No reset or preservation commit was used. Three conflicts are resolved semantically: retain the full Candidate A history plus this current F09 checkpoint; retain canonical CommercialDocumentMigrationPostgreSqlIT and MonthlyIntegrityMigrationPostgreSqlIT assertions while adding V35 to their fresh-history expectation. Existing F09 implementation is preserved.

Migration reservation is now **V35__sample_cost_planning_foundation.sql**, replacing only this task's former V32 filename with unchanged SQL statements (the F04 version in its descriptive header is updated to V34). Canonical V1–V17 and V30–V34 are immutable. Fresh F09-local history must be exactly **1–17,30–35**; combined populated upgrade is **V33 -> V34 -> V35**, preserving F04 fixtures. V36 remains reserved for separate F06 work. No F06 or frontend-hardening worktree/branch is changed or imported; `claude/frontend-ux-hardening` remains `f22a1ed71e880c7fd11178efbf146c90c547c970`. Main/dev/suleman, persistent dev/fatima, user DOCX/tmp and unrelated work remain untouched.

Scope remains SAMPLE / PRODUCTION_COST_ACTIVITY, optional same-business F05 project context, planned cost/recovery revisions, immutable approval/supersession and EN/UR/RTL/mobile. `financialBasis=PLANNED_ONLY`; no inventory/WAC/COGS, cash/AR/AP, recognized recovery, F04 documents, project budgets/actuals, ledger, MonthlyRecord or score mutations. [F09 contract and reconciliation](F09_PHASE_A_IMPLEMENTATION.md) records the earlier recovery history.

Editing reservations: backend owns samples source and V35; frontend owns samples routes/components/API/helpers/translations/tests and the existing Samples-only navigation changes; verification owns sample tests/harness and the two shared fresh migration-history expectations; primary owns docs including the additive DEVELOPMENT_SETUP reproduction section, review and all backend/browser execution. No existing F04/F05/F06/F12B/F13 production source edits are planned. Final delivery remains **one local commit, NO PUSH**, no integration and no worktree/branch deletion. Validation subsequently completed on the new base (see current status above); prior-base results are historical.

## F08 Phase A inventory catalog and valuation preview — 31 October 2026 (Asia/Karachi), LOCAL ONLY

**Not integrated into `dev/fatima` and not pushed.** Developed in isolated worktree `C:/Users/Hp/FYP/wt-f08-inventory-phase-a`, local branch `claude/f08-inventory-phase-a`, based exactly on `dev/fatima` `311de78f1b517aaaf09420914ebe6a32371280e1`, in parallel with the separate F09 work. Status: **PARTIAL_VERIFIED locally (bounded Phase A only)**; no Developer-A approval is claimed. Contract and evidence: [F08_PHASE_A_IMPLEMENTATION.md](F08_PHASE_A_IMPLEMENTATION.md).

* Scope: `inventory_items` catalog (identity only; no quantity/value/opening stock/movements), pure `WeightedAverageCostCalculator` under draft policy `f08-wac-draft-1` (scale 4, HALF_EVEN; not approved accounting policy), stateless `POST /api/inventory/valuation/preview` (`authoritative=false`, `persisted=false`, `financialEffect=NONE`), item API under `/api/inventory/items`, `/inventory` and `/inventory/valuation-preview` UI (EN/UR/RTL/mobile), audit events `INVENTORY_ITEM_CREATED/UPDATED/ARCHIVED`. No stock journal, COGS, MonthlyRecord/score write or posting. No new `BusinessPermission`; ModuleRegistry `inventory` remains future.
* Migration: `V37__inventory_catalog_foundation.sql` only. The isolated branch history was `V1–V17, V30–V34, V37` (V35 F09 and V36 F06 reserved, absent, no placeholders), with shared history tests filtered through V34. In the local integrated Developer-B candidate (top section) these assert the exact `V1–V17, V30–V37` history. The complete `V1–V37` sequence is re-verified in that candidate.
* Shared files touched (integration conflict candidates): `AuditEventType.java` (3 enum values), `DisposableDatabaseRolesIT.java` (runtime-deny statements), `CommercialDocumentMigrationPostgreSqlIT.java` and `MonthlyIntegrityMigrationPostgreSqlIT.java` (history scoped to ≤V34 on the isolated branch; exact V1–V37 in the integrated candidate), `Sidebar.tsx` (one nav item and active-prefix entry), `MobileNav.tsx` (one quick action), this file and `FEATURE_REGISTER.md`. The local UX-hardening commit `f22a1ed` also edits `Sidebar.tsx` (collapse props/state) in separate hunks; F08 adds a ninth mobile quick action, which relies on the `f22a1ed` sheet-scroll fix for comfortable use at short viewports. `DatabaseRolePrivilegesPostgreSqlIT` (production-target) was not extended for `inventory_items` on the isolated branch; the final Developer-B candidate adds those definitions (compiled, not executed; see top section).
* Evidence (31 October 2026): 16 new unit tests; 5 new PostgreSQL ITs + 10 shared migration/role cases; backend default 1,070 run / 0 failures / 1 existing symlink skip; full accepted PostgreSQL regression **complete: 36 classes, 178 cases, 0 failures/errors/skips** (a first run stopped by the host for low memory after 31 classes/154 cases; the remaining five classes, 24 cases, then passed individually with no source change; 19 production-target cases excluded); frontend 125/125, TypeScript clean, ESLint 0 errors (1 existing warning), webpack production build passes; real-browser `F08InventoryBrowserAcceptance` 15/15 (production Next, real Spring/session/CSRF, disposable PostgreSQL; 16 protected tables byte-identical, zero protected write statements).

## Developer-B migration resequencing (Candidate A) — 30 October 2026 (Asia/Karachi)

Developer A and Developer B agreed **Candidate A**: the five already-published Developer-B migrations are renumbered so that **V18–V29 are reserved for the unified Developer-A migration history** during later branch integration. Work was done in isolated worktree `C:/Users/Hp/FYP/wt-migration-resequence`, local branch `claude/migration-resequence-v30-v34`, based exactly on `dev/fatima` `cae92058bca1063a948e4e67e6c8c2694f87aa58`. After user review it was **integrated into `dev/fatima` by fast-forward** to source commit `c6a81fe663c3ee1174aeb57b6cb6ecaba3b2d813` (sole parent `cae9205`, no merge commit); this docs-only follow-up records the integration. The exact pushed SHA is reported in the external handoff. The temporary worktree and local branch are removed after push verification; no remote resequencing branch was created.

| Former file | Current file | Feature |
|---|---|---|
| `V18__business_configuration.sql` | `V30__business_configuration.sql` | F02 Business Configuration |
| `V19__dashboard_preferences.sql` | `V31__dashboard_preferences.sql` | F13 Dashboard Preferences |
| `V29__monthly_record_integrity.sql` | `V32__monthly_record_integrity.sql` | Client-pilot R02 Monthly Record Integrity |
| `V30__project_planning_foundation.sql` | `V33__project_planning_foundation.sql` | F05 Phase A Project Planning |
| `V31__commercial_documents_foundation.sql` | `V34__commercial_documents_foundation.sql` | F04 Phase A Commercial Documents |

* Relative order is unchanged (configuration → dashboard → monthly integrity → project planning → commercial documents). The renames are pure `git mv` renames: every SQL body is **byte-identical** (100% rename similarity, identical blob SHAs), so Flyway checksums are unchanged; none of the five files contained an explicit Flyway version reference.
* The standalone Developer-B branch history is intentionally **V1–V17, V30–V34**. There are no Developer-B migrations at V18–V29, and no placeholder or copied Developer-A migrations; the Flyway gap is intentional.
* Migration tests now expect fresh history `1–17, 30, 31, 32, 33, 34` and the populated upgrades V17→V30 (configuration), V30→V31 (dashboard), V31→V32 (monthly integrity), V32→V33 (F05) and V33→V34 (F04).
* **Not integrated yet:** the isolated, uncommitted F09 worktree `C:/Users/Hp/FYP/wt-f09-sampling-planning` then had local `V32__sample_cost_planning_foundation.sql`; it has since been reconciled locally to **V35** (see the F09 section above). The F06 Phase B worktree `C:/Users/Hp/FYP/wt-f06-persisted-estimates` (`8ac5da2366160c372364a0e879df79a67a924425`) still has local `V33__persisted_estimates_and_conversion.sql` and must later be reconciled to **V36**. Neither worktree was changed by this task. No V35 or V36 exists on this branch.
* Any database that already applied the former versions (for example a local or pilot database built from `dev/fatima` before this change) records V18/V19/V29/V30/V31 in `flyway_schema_history` and will fail validation against the renumbered files. It needs a recreate or an explicitly approved history repair before it can use this branch; no shared or production database was touched.
* Existing checkouts with an earlier build keep the old `V18/V19/V29/V30/V31` copies in ignored `backend/target/classes/db/migration`; Flyway then fails with "Found more than one migration with version 30". Remove that generated directory (or clean the build) before testing. Do not blindly `mvn clean` the persistent checkout: `backend/target/frontend-pr-worktree` is a registered git worktree. The integrated smoke on `dev/fatima` (13/13 migration and role cases) passed after removing only the stale generated migration directory.
* Dated sections and `verification/*.json` evidence below keep the version numbers that were current when they were recorded. Read them through the mapping above.

| Gate (30 October 2026, disposable embedded PostgreSQL 14.22) | Result |
|---|---|
| Fresh empty database | Flyway applied exactly 22 migrations V1→V17→V30→V31→V32→V33→V34 with no duplicate-version or ordering error; `flyway_schema_history` is exactly `1–17, 30, 31, 32, 33, 34` (asserted by `CommercialDocumentMigrationPostgreSqlIT` and `MonthlyIntegrityMigrationPostgreSqlIT`), so V18–V29 are absent |
| Populated upgrades | V17→V30 configuration, V30→V31 dashboard, V31→V32 monthly integrity (legacy MonthlyRecord values/nulls/scores preserved, no invented provenance), V32→V33 F05 and V33→V34 F04 (existing financial/score/profile/project rows unchanged) all pass |
| Targeted PostgreSQL | **56 passed**, 0 failures/errors/skips: Configuration/Workspace/MonthlyIntegrity/ProjectPlanning/CommercialDocument migration ITs, `DisposableDatabaseRolesIT`, `BusinessConfigurationPostgreSqlIT`, `WorkspacePostgreSqlIT`, `MonthlyIntegrityPostgreSqlIT`, `ProjectPlanningPostgreSqlIT`, `CommercialDocumentPostgreSqlIT` |
| Full accepted local Failsafe | **34 classes, 173 cases, 0 failures/errors/skips** in one run (`-Ppostgres-it '-Dit.test=*IT,!DatabaseRolePrivilegesPostgreSqlIT,!PostgreSqlTlsConnectionIT'`). The 19 production-target cases (`DatabaseRolePrivilegesPostgreSqlIT` 15, `PostgreSqlTlsConnectionIT` 4) remain excluded and are not counted as passed; only a comment in the former was renumbered |
| Full backend default suite | **1,054 run: 1,053 passed, 1 existing Windows symlink skip** (`LocalFileSystemStorageServiceTests`), 0 failures/errors |
| Frontend | No frontend file changed and no frontend source references Flyway versions; frontend checks were not rerun |
## F06 Phase B persisted estimates + F05 conversion — isolated record, 28 October 2026 (Asia/Karachi)

**Renumbering note:** this section is the historical isolated record on base `cae9205`, where the migration was `V33__persisted_estimates_and_conversion.sql`. In the local integrated Developer-B candidate (`claude/dev-b-integration-v35-v37`) the same SQL is **`V36__persisted_estimates_and_conversion.sql`** after canonical V33 (F05) and V34 (F04) and F09 V35; the integration gate below is superseded by that candidate.

Explicitly requested **F06 Phase B**: persisted estimates, DRAFT/APPROVED/SUPERSEDED revisions, approval, and exact-fit conversion of an APPROVED revision into an existing F05 project's DRAFT planning budget. It was built in temporary worktree `C:/Users/Hp/FYP/wt-f06-persisted-estimates`, local branch `claude/f06-persisted-estimates-phase-b`, base `cae92058bca1063a948e4e67e6c8c2694f87aa58`, as one local commit (resolve with `git log -1 --format=%H claude/f06-persisted-estimates-phase-b`). **Nothing pushed; no remote branch; `dev/fatima`, `main`, `dev/suleman` and the F09 worktree were not touched; no foreign implementation was inspected.** User `docs/Phase_1_Backend_Remaining_Work.docx` and `tmp/` in the persistent checkout were preserved. Contract: [F06 Phase B](F06_PHASE_B_IMPLEMENTATION.md); evidence: [dated JSON](verification/2026-10-28-f06-phase-b.json).

Precision decision (user-approved): persist the full Phase A precision; conversion is exact-fit only (`conversion_precision_unrepresentable`, field/line details); no conversion rounding of any kind; **P10 remains OPEN** and no rounding policy is claimed.

V33 reservation: `{version:33,feature:"F06 Phase B persisted estimates and F05 conversion",author:"Developer B",reviewer:"Developer A (pending)",filename:"V33__persisted_estimates_and_conversion.sql",status:"IMPLEMENTED_LOCALLY_VERIFIED (isolated, V32 absent)",producerBranch:"claude/f06-persisted-estimates-phase-b (local temporary)",producerCommit:"containing commit",baseCommit:"cae92058bca1063a948e4e67e6c8c2694f87aa58",date:"2026-10-28"}`. V32 belongs to the separate F09 worktree and is **absent here**; this is **not** combined migration acceptance.

| Gate | Result / qualification |
|---|---|
| Migration | Only **V33** added; V1–V31 unchanged; fresh history exactly 1–19,29,30,31,33; populated V31→V33 upgrade preserves monthly/score/profile/project/budget/commercial rows; full Phase A numeric capacity, CHECKs, cross-business trigger rejection (composite FKs as backstop), one DRAFT/one APPROVED, immutable history, safe draft deletion, insert-only lineage, TRUNCATE protection and `finsight_app`/`finsight_backup` grants verified on disposable PostgreSQL 14.22 |
| Phase B backend unit | **19 passed** (`ProjectConversionValidatorTests` 10 incl. the seven required precision fixtures, `EstimatePersistenceParityTests` 4, `EstimateRequestReaderTests` 5) |
| Phase B PostgreSQL | **5 passed** (`EstimatePlanningMigrationPostgreSqlIT` 2, `EstimatePlanningPostgreSqlIT` 3: lifecycle/approval/supersession/conversion/lineage/isolation; OWNER/ACCOUNTANT/MANAGER/VIEWER/cross-business/attribution; real races for draft creation, approvals, stale edits, duplicate conversions and target-draft contention) |
| Phase A + F05 regression | Phase A unit 33 and `EstimatePreviewPostgreSqlIT` 8 unchanged and passing; F05 unit 42 and PostgreSQL 5 passing |
| Full backend default | **1,073 run: 1,072 passed, 1 existing Windows symlink skip**, 0 failures/errors |
| Full local Failsafe | **36 classes, 178 cases, 0 failures/errors/skips** in one run (`-Ppostgres-it '-Dit.test=*IT,!DatabaseRolePrivilegesPostgreSqlIT,!PostgreSqlTlsConnectionIT'`). The production-target 19 cases remain excluded and unaccepted; their table lists were extended for V33 but not executed |
| Frontend | **129 passed** (119 existing + 10 `estimatePlanning.test.mjs`); TypeScript pass; ESLint 0 errors, 1 existing SessionProvider warning; production `next build --webpack` (Next 16.3.8) pass with existing middleware/Edge warnings |
| Real F06 Phase B browser | **22 checks passed** (`F06PersistedEstimatesBrowserAcceptance`; production Next 3100, real Spring/session/CSRF 8080, disposable PostgreSQL, Edge). Java verified twelve full-table snapshots unchanged and **zero write statements** on monthly_records, score_results, document_financial_contributions and commercial tables; exactly one F05 DRAFT budget (1500.2500) and one lineage row. Eight screenshots reviewed; one mobile Urdu register overflow (474px) found and fixed by moving the quick-preview link out of the shared header before the passing run |
| Browser regressions | F06 Phase A **14** (now at `/estimates/preview`), F04 **22**, F05 **24**, F12B **15**, Pilot **11**, F13 **16** passed. **F02 FAILED 3/3**: 8 checks passed, then the mobile-Urdu settings overflow assertion (`scrollWidth` 491, no overflowing element inside `main`), the same signature F04 recorded as an existing AppShell timing race. This diff touches no layout/settings/auth/global-style file; not fixed here and **not accepted** |

Shared-file edits (append-only/minimal, editors released): `AuditEventType` (nine ESTIMATE_* values); `ProjectPlanningService` (internal `createDraftBudgetFromEstimate` filling existing `source_estimate_ref`; public F05 behavior unchanged); `EstimateCostCalculator`/`PricingCalculator` (raw exact values exposed; preview output identical); shared DB test lists (V33 tables, version 33); `navigation.ts` (`/estimates/new` requires RECORD_CREATE_UPDATE); `EstimateEditor` refactored onto shared `EstimateInputs` with identical markup/test IDs; `scripts/test_f06_browser.mjs` URL only. ModuleRegistry `costing`, F13 widgets, MonthlyRecord and `health-score-v1` unchanged.

**Integration gate (do not skip):** 1) F09/V32 integrates into `dev/fatima`; 2) take the new canonical SHA; 3) reconcile this worktree onto it, preserving F04/F05/F09 navigation/docs and adding `"32"` to the exact migration lists; 4) run combined V31→V32→V33 verification; 5) combined regressions (re-examine F02); 6) integrate and push `dev/fatima` only under explicit authorization; 7) verify the remote; 8) remove this worktree and local branch.

## F04 Phase A commercial documents — integrated on dev/fatima 28 October 2026 (Asia/Karachi)

Explicitly requested **F04 Invoice/Bill Phase A** (record-only commercial documents, `financialEffect = NONE`) was implemented in temporary worktree `C:/Users/Hp/FYP/wt-f04-commercial-documents` (local branch `claude/f04-commercial-documents-phase-a`) as single source commit `f5aac5a53f6ad2d8cc14188c28ab13e5dc8c4701`, whose sole parent is the previous verified `dev/fatima` tip `34d9cd86b237cc35ec2fad2cc4ef69ec6de0f877`. With `origin/dev/fatima` re-fetched and still at that SHA, `dev/fatima` was **fast-forwarded** to the exact verified commit (no conflicts, no rewritten history); this documentation-only follow-up records the completed regression. The temporary worktree and local branch are removed after push verification; no remote feature branch was ever created. `main` (`b51e276`) and `dev/suleman` (`f2ed9bd`) were not modified and no foreign implementation was inspected. User `docs/Phase_1_Backend_Remaining_Work.docx` and `tmp/` were preserved. Contract and non-goals: [F04 Phase A](F04_PHASE_A_IMPLEMENTATION.md); evidence: [dated JSON](verification/2026-10-28-f04-phase-a.json). The exact pushed SHA is reported in the external handoff.

| Gate | Result / qualification |
|---|---|
| Migration | Only **V31** added; V1–V19/V29/V30 unchanged. Fresh history is exactly 1–19,29,30,31; populated V30→V31 upgrade preserves monthly/score/profile/project rows; CHECKs, composite tenant FK, number/line uniqueness, draft-only creation and deletion, finalized/void immutability, monotonic sequences, TRUNCATE protection and `finsight_app`/`finsight_backup` grants pass on disposable PostgreSQL 14.22 |
| F04 backend unit | **14 passed** (`CommercialDocumentCalculatorTests` 8, `CommercialDocumentRequestReaderTests` 4, `CommercialDocumentLifecycleTests` 2) |
| F04 PostgreSQL | **5 passed** (`CommercialDocumentMigrationPostgreSqlIT` 2, `CommercialDocumentPostgreSqlIT` 3) plus updated `MonthlyIntegrityMigrationPostgreSqlIT` 2 and `DisposableDatabaseRolesIT` 6 — 13/13, zero failures/skips |
| Concurrency (real PostgreSQL) | 8 invoices + 1 bill finalized in parallel → exactly INV-000001..000008 and BILL-000001; same-document double finalize → one number, loser `document_already_finalized`/`stale_document_version`; concurrent same-version edits → one winner, one `stale_document_version`, no lost update; rolled-back finalization releases its number with no gap |
| Full backend default suite | **1,054 run: 1,053 passed, 1 existing Windows symlink skip**, 0 failures/errors |
| Full local Failsafe | **Complete: 34 accepted classes, 173 cases, 0 failures/errors/skips** (`-Ppostgres-it '-Dit.test=*IT,!DatabaseRolePrivilegesPostgreSqlIT,!PostgreSqlTlsConnectionIT'`). The first combined run was stopped by host memory pressure after 25 classes/131 cases passed; the remaining 9 classes (42 cases) then ran in three sequential memory-safe batches on the unchanged commit. The production-target `DatabaseRolePrivilegesPostgreSqlIT` (15) and `PostgreSqlTlsConnectionIT` (4) — 19 cases — remain explicitly excluded and unaccepted; their table lists were extended for V31 but not executed |
| Frontend | **119 passed** (incl. 9 `commercial.test.mjs`); TypeScript passed; ESLint 0 errors, 1 existing SessionProvider warning; production Next 16.3.8 `next build --webpack` passed (existing middleware-deprecation/dynamic-rendering warnings) |
| Real F04 browser | **22 checks passed** (production Next 3100, real Spring/session/CSRF 8080, disposable PostgreSQL, Edge): invoice with three lines, backend preview and not-exact rejection, draft save/edit, 409 conflict with preserved edits and reload, keyboard finalize with no-financial-effect dialog, INV-000001, read-only finalized view, void with reason, mobile bill BILL-000001 independent of INV-000002, Urdu/RTL with LTR numbers/amounts, no overflow, business switching isolation, VIEWER read-only, settlement fields absent. Java verified twelve complete table snapshots unchanged and **zero write statements** on monthly_records, score_results, document_financial_contributions and the three project tables; counterparty names are ciphertext-only at rest. Six screenshots visually reviewed (three layout defects found and fixed before the final run) |
| Browser regressions (final source build) | F05 **24**, F12B **15**, F06 **14**, F13 **16**, Pilot **11** passed. F02 failed once on its existing mobile-Urdu settings overflow check (`scrollWidth` 491, no overflowing element inside `main`, AppShell transition timing) and then passed **11/11 twice** unchanged; recorded as an existing harness timing race, not fixed here |

| Integrated smoke on `dev/fatima` | F04 unit **14/14**, F04/shared PostgreSQL **13/13**, `commercial.test.mjs` **9/9**, TypeScript pass, production webpack build pass, F04 real browser **22/22** (Projects/Reports/Estimates/Invoices/Bills navigation asserted). Integration was a fast-forward, so shared layout/navigation files are byte-identical to the verified commit |

Shared-file edits are append-only: `AuditEventType` (five COMMERCIAL_DOCUMENT_* values), `navigation.ts`, `Sidebar.tsx`, `MobileNav.tsx` (Invoices/Bills added; Projects, Reports, Estimates, Ask FinSight and record/document navigation preserved) and the shared DB test lists. ModuleRegistry `invoices`, F13 widgets, F05/F06/F12B/F13 production code, MonthlyRecord and `health-score-v1` are unchanged. All F04 reservations are released. The separate F09 worktree (then V32) edits `MonthlyIntegrityMigrationPostgreSqlIT`; it has since been reconciled to V35 with V1–V17, V30–V35 history expectations.

Next step (historical; done for F09 as V35 with combined V33→V34→V35 verification): reconcile the F09 worktree onto this base, preserving F04 navigation/docs. Full F04 (C04 obligations, settlement, ISSUED/APPROVED) remains blocked on Developer A services and policy approval.

## F05 integrated after F12B — verification complete; handoff 28 October 2026 (Asia/Karachi)

Completed F05 source `0323948acfb824c4be9d3328cabcb7ac9069a113` (sole parent `ea8e812f1d891c07362883a4374754e48485c884`) is integrated onto the verified F12B baseline `ba2e3bc5f1884c00ebdf98070b17df3ed26a80cd` on `dev/fatima`. The interrupted `cherry-pick --no-commit` was recovered without reapplying it. Conflicts in this file, `Sidebar.tsx` and `MobileNav.tsx` were resolved by retaining both complete feature sections and both Reports and Projects navigation; Estimates and other existing actions remain. `navigation.ts` applied cleanly. The containing commit is the delivery identity; exact push/remote SHA is recorded in the external final handoff, avoiding a self-referencing commit.

Measured combined verification was completed 26–27 October and recovered unchanged on 28 October. See [machine-readable evidence](verification/2026-10-28-f05-integration.json) and [F05 contract and browser reproduction](F05_PHASE_A_IMPLEMENTATION.md). Historical isolated-development results below remain dated history, not the current combined gate. All editor reservations are released.

| Combined gate | Result / qualification |
|---|---|
| F05 backend | **42 unit + 11 disposable PostgreSQL cases passed**, zero failures/errors/skips |
| F12B backend | **25 unit + 9 PostgreSQL cases passed**, zero failures/errors/skips; read-only flow/snapshot/CSV semantics retained |
| Full backend | **1,040 default cases: 1,039 passed, 1 existing Windows symlink skip**; **168 local Failsafe cases passed**. Production-target classes `DatabaseRolePrivilegesPostgreSqlIT` and `PostgreSqlTlsConnectionIT` (19 cases) explicitly excluded and unaccepted |
| Frontend | **110 passed**, including projects11/reports13/estimates15; TypeScript passed; ESLint passed with one existing SessionProvider ref-cleanup warning; production Next webpack build passed |
| True F05 browser | **24 checks passed** with production Next, real Spring/CSRF/session, disposable PostgreSQL and Edge. All PROJECT/JOB/ORDER forms, two approvals/supersession, exact planned totals, VIEWER restrictions, EN/UR/RTL and mobile verified. Four screenshots visually reviewed. Nine complete table snapshots unchanged; **zero MonthlyRecord and zero score write statements**. Intentional profile-language updates excluded from immutable table snapshots |
| Browser regressions | F12B **15**, Pilot **11**, F02 **11**, F13 **16**, F06 **14** checks passed. All six suites: zero runtime/CSP/hydration errors and zero unexpected external requests |
| Migration | Only **V30** added; V1–V19/V29 byte-preserved, no V20–V28/V31+. Fresh migration and populated V29→V30, scoped keys, unique code, single draft/approved, immutable history, draft cleanup and runtime/backup privileges passed on disposable PostgreSQL |

Integration review found and fixed a V30 history loophole: an UPDATE could move a line out of an approved/superseded parent into a draft. The 14-line OLD-parent check closes it, with failing-before/passing-after assertions and preserved draft deletion. The older monthly-integrity migration test now checks the exact ordered versions1–19,29,30 instead of an obsolete count20. No original financial assertions were weakened.

Other failed attempts remain recorded in the evidence: the navigation source-shape assertion was resolved by restoring separate gated spreads; F05 browser ancillary dashboard reads were replaced by existing read-only score/widget-metadata endpoints so the strict full-row and zero-write assertions verify the requested project journey. Those ancillary full-dashboard reads can issue same-value score updates; this integration does not alter or claim to fix that independent behavior. An F12B harness race after language switching was fixed by awaiting completed session revalidation before switching business; all15 unchanged acceptance assertions pass. **F12B production code and contract remain unchanged**; its sole test-script delta is this synchronization.

F05 remains **PLANNED_ONLY** (`planningOnly=true`, actual financials `NOT_IMPLEMENTED_PHASE_A`). No actual revenue/cost/profitability, ledger/monthly posting, invoice/AR/AP/inventory/COGS/commission/funding-gap/FX/tax logic or persisted F06 conversion is introduced. F06, F13, MonthlyRecord and health-score-v1 implementations are unchanged. ModuleRegistry `projects` and `reports` remain future/unimplemented; F13 project-margin remains unavailable. Full F05/F12B and reciprocal review remain pending beyond these bounded slices.

Protected local `main` remains `b51e27696cccc59b94aa9d9c9388ad0faa5b4176`; local `dev/suleman` remains `f2ed9bda671404598bd73729563c6e0ceb2b08d1` and its tracking ref remains `f1049c1c78f9c091945555b1e6dfde8759e16911`. No foreign implementation was inspected/imported. User DOCX and `tmp/` were preserved and never staged/cleaned. No shared/production database, deployment or paid-provider action occurred. Local Java26 (release21), PostgreSQL14.22 and Next16.3.8 evidence does not establish Java21/PostgreSQL17/TLS or production/client acceptance. Stop after the authorized normal dev/fatima push and exact remote verification; no next feature is authorized here.

## F12B Phase A bounded read-only financial reporting — completed local validation 25 October 2026 (Asia/Karachi)

The explicitly requested **F12B Phase A** bounded slice (stateless, read-only business financial summary report, UTF-8 CSV export and print view at `/reports` with full English/Urdu/RTL support) is complete and locally verified on isolated branch `codex/f12b-reports-phase-a` in worktree `C:/Users/Hp/FYP/wt-f12b-reports`, based on `dev/fatima` commit `ea8e812f1d891c07362883a4374754e48485c884`. No remote branch or push was performed, and `dev/fatima`, `main`, `dev/suleman` and `C:/Users/Hp/FYP/wt-f05-phase-a` were not modified.

**No Flyway migration was reserved or authored.** `git diff ea8e812f1d891c07362883a4374754e48485c884 -- backend/src/main/resources/db/migration` is empty; `V1–V19` and `V29` remain unchanged. The `reports` entry in F02 `ModuleRegistry` remains `implemented: false` because Phase A is a core-finance reporting capability over existing `MonthlyRecord` and `ScoreResult` stores; full F12B (financial operations calendar, document-to-entity links, persisted `report_runs`, `report_schedules`, retained artifacts, automated distribution, and future F01/F03/F04/F05/F08/F09/F11/C11 domain producers) remains unimplemented (`PARTIAL_VERIFIED` for bounded Phase A only; `BLOCKED_DEPENDENCY` / `DRAFT` for full F12B). Detailed contract and semantics are in [F12B_REPORTS_PHASE_A.md](F12B_REPORTS_PHASE_A.md).

| Reserved scope (branch `codex/f12b-reports-phase-a`) | Sole editor | Status |
|---|---|---|
| `backend/.../reports/{controller,dto,service}`, read-only repository finders in `MonthlyRecordRepository` and `ScoreResultRepository`, and unit/PostgreSQL tests | B / isolated F12B worktree | Complete and locally verified |
| `frontend/src/app/reports/page.tsx`, `components/reports/BusinessFinancialReportView.tsx`, `lib/api/reports.ts`, `lib/reports/{format,period}.ts`, `lib/i18n/translations/reports.ts`, `Sidebar.tsx`, `MobileNav.tsx`, `globals.css`, `lib/api/client.ts` and `tests/reports.test.mjs` | B / isolated F12B worktree | Complete and locally verified |
| `backend/.../testsupport/F12bReportsBrowserAcceptance.java` and `scripts/test_f12b_reports_browser.mjs` | B / isolated F12B worktree | Complete and locally verified |
| `docs/phase2/F12B_REPORTS_PHASE_A.md`, `FEATURE_REGISTER.md` and `IMPLEMENTATION_STATE.md` | B / isolated F12B worktree | Complete in containing local commit |

| Final F12B Phase A gate | Result / qualifications |
|---|---|
| Targeted backend unit tests | **25 passed** (`BusinessFinancialReportAssemblerTests`: 14, `BusinessFinancialReportCsvTests`: 8, `ReportRequestReaderTests`: 3), 0 failures, 0 errors, 0 skips |
| Targeted PostgreSQL integration test | **9 passed** (`BusinessFinancialReportPostgreSqlIT`), 0 failures, 0 errors, 0 skips; verifies exact flow/snapshot/health assembly, UTF-8 CSV + formula-injection neutralization, CSRF/session/permission/tenant isolation, closed request reader (unknown fields, `businessId`/`userId`/`sql`/`metrics` rejection, 2,048-byte limit, 24-month cap) and zero database mutations across 10 tables |
| Full local backend verify | **998 default cases: 997 passed, 1 existing Windows symlink skip; 163 local PostgreSQL integration cases passed**, 0 failures, 0 errors. Nineteen production-target cases (`DatabaseRolePrivilegesPostgreSqlIT`, `PostgreSqlTlsConnectionIT`) explicitly excluded, not accepted |
| Frontend unit tests | **99 passed** (including **13** F12B report tests in `tests/reports.test.mjs`), 0 failures, 0 skips |
| Static checks & production build | **TypeScript passed; ESLint passed** (0 errors, 1 pre-existing warning in `SessionProvider.tsx`); **production Next webpack build (`next build --webpack`) passed** |
| Real F12B browser acceptance | **15 checks passed** (`F12bReportsBrowserAcceptance`), production Next (`127.0.0.1:3100`) + real Spring (`127.0.0.1:8080`) + disposable PostgreSQL 14.22; desktop EN, mobile EN, mobile UR/RTL and desktop UR/RTL screenshots visually inspected; CSV download verified; print rules verified in EN and UR RTL; business switch, invalid range and session expiry verified; 0 runtime/CSP/hydration errors, 0 external requests |
| Real browser regressions | **52 checks passed** across `PilotHardeningBrowserAcceptance` (11), `F13BrowserAcceptance` (16), `F06BrowserAcceptance` (14) and `F02AiBrowserAcceptance` (11) |

Post-interruption continuation defects found and fixed before final validation:
1. Preserved the previous session's post-browser fix in `BusinessFinancialReportView.tsx` storing `'exported' | 'failed' | null` in `exportNote` so switching to Urdu after CSV export translates the status note (`CSV ڈاؤن لوڈ ہو گئی۔` instead of remaining English `CSV downloaded.`), and added an explicit browser assertion in `scripts/test_f12b_reports_browser.mjs`.
2. Fixed `capture()` in `scripts/test_f12b_reports_browser.mjs` to await `document.fonts?.ready` and `document.getAnimations({ subtree: true })` completion before capturing screenshots so resizing from `390x844` mobile to `1440x1000` desktop RTL does not capture `AppShell` mid-transition while its 200ms `margin-right` transition is still in flight.
## F05 Phase A (Project Planning + Budgeting Foundation) — completed local validation 25 October 2026 (Asia/Karachi)

The explicitly requested **F05 — Project / Job / Order Finance (Phase A Only: Project Planning + Budgeting Foundation)** vertical slice is implemented and locally verified in isolated worktree `C:/Users/Hp/FYP/wt-f05-phase-a` (`codex/f05-project-planning-phase-a`), based strictly on `dev/fatima` commit `ea8e812f1d891c07362883a4374754e48485c884`. The persistent `dev/fatima` checkout, `main`, and `dev/suleman` were not touched, and no remote push or remote branch was created. Detailed implementation scope and non-goals are recorded in [F05_PHASE_A_IMPLEMENTATION.md](F05_PHASE_A_IMPLEMENTATION.md) and [F05_PHASE_A_IMPLEMENTATION_PLAN.md](F05_PHASE_A_IMPLEMENTATION_PLAN.md).

| Check | Result |
|---|---|
| Migration (`V30__project_planning_foundation.sql`) | Fresh V1–V19 + V29 + V30 and populated V29→V30 upgrade verified; UUID tenant-scoped composite FKs, partial unique indexes (`single_draft`, `single_approved`), immutability triggers (`APPROVED`/`SUPERSEDED` financial immutability + `BEFORE TRUNCATE`), and `finsight_app`/`finsight_backup` grants verified |
| Targeted backend unit tests | **42 / 42 passed** (`ProjectBudgetCalculatorTests`: 26, `ProjectRequestReaderTests`: 14, `ProjectLifecycleTests`: 2) |
| PostgreSQL integration tests (`-Ppostgres-it`) | **11 / 11 passed** (`ProjectPlanningMigrationPostgreSqlIT`: 1, `ProjectPlanningPostgreSqlIT`: 4, `DisposableDatabaseRolesIT`: 6) |
| Frontend unit / helper / AST tests | **97 / 97 passed** (`tests/*.test.mjs`, including 11 F05 tests in `projects.test.mjs` and 15 F06 tests in `estimates.test.mjs`) |
| TypeScript / ESLint / production Next build | **Pass / pass (zero errors, zero warnings on F05 files) / production webpack build pass** |
| Preserved boundaries | V1–V19 and V29 untouched; F06 source (`estimates/`), `MonthlyRecord`, `ScoringService` (`health-score-v1`), `ModuleRegistry`, and F13 `WidgetRegistry` unchanged; all project figures strictly **PLANNED** (`PKR` / `APPLICATION_FIXED_PKR`) |

## Client-pilot hardening — completed local validation 24 October 2026 (Asia/Karachi)

The explicitly requested R01/R02/R03, numeric-bound and F06-documentation pass is complete on **dev/fatima**, based on `14cc912a078485ef7499c58cb5b76641c436f7f0`. The coordinated migration is **V29**. Only this branch was fetched during the continuation; no other developer implementation was inspected, copied or imported. The user authorized one normal push after all checks. The containing commit is the delivery identity (`git log -1 -- docs/phase2/PILOT_HARDENING.md`); exact post-push SHA and remote verification are recorded in the external final handoff rather than a self-referencing commit. No production/shared database or deployment action was taken.

Historical allocation: the initial unpublished V20 was this task's own SQL. Work stopped on 21 October when another developer's external reservation was discovered. The explicit continuation allocated V29; only the filename/references changed. The final migration set is unchanged V1–V19 plus V29, with no V20–V28/V30 imported or authored here.

| Continuation-start WIP | Retained and completed |
|---|---|
| Records version/locking/provenance, confirmation DTO/service, V20 SQL and partly adapted tests | Retained; renamed own unpublished migration V29; completed exact numeric checks, JSON compatibility, mandatory transactions, real concurrency/rollback/tenant/source tests |
| OCR attempts/recovery, upload and WhatsApp actor changes | Retained; unified stale timestamp interpretation, required audit dependencies, exact persisted token checks, terminal audit transactions and deterministic races |
| Frontend saved workspace draft | Reviewed and applied; stale-version reload, editable source-floor error, explicit duplicate acknowledgement, EN/UR and browser acceptance completed |
| F06 publication documentation and upgrade/role test draft | Retained; publication facts corrected; V29 upgrade/constraint/privilege evidence completed; current handoff and API/policy boundary recorded |

No valid WIP was discarded, reset or stashed. Only incomplete implementations and test fixtures were corrected; no user-owned files were written or staged. Detailed design is in [PILOT_HARDENING.md](PILOT_HARDENING.md) and machine-readable evidence in [2026-10-24-pilot-hardening.json](verification/2026-10-24-pilot-hardening.json).

| Check | Result |
|---|---|
| Targeted hardening | 100 default cases and 44 PostgreSQL cases passed, zero failures/errors/skips |
| Full backend regression | 973 default cases: 972 passed, 1 existing Windows symlink skip; 154 local PostgreSQL cases passed, zero failures/errors |
| Frontend | 86 unit tests passed; TypeScript and ESLint passed (one existing SessionProvider warning); production Next webpack build passed |
| Synthetic browser | 53 checks passed (24 + 10 + 19); eight screenshots visually reviewed |
| Real production-frontend browser | Pilot hardening: 11 checks; F02: 11 checks; F13: 16 checks; F06: 14 checks; all passed with real Spring/session/CSRF/disposable PostgreSQL and synthetic accounts; external providers simulated/disabled |
| Migration/permissions | Fresh V1–V19 then V29 and populated V19→V29 passed; legacy null/negative values and scores preserved; scoped FK, unique document, append-only and runtime/backup privileges verified |
| Preserved boundaries | V1–V19, F06 source, scoring/CashFlowService, AI/F13 and ModuleRegistry unchanged; main untouched; no other developer code imported |

Earlier failed runs are retained as failures: the first targeted default run had two confirmation request errors because an omitted primitive duplicate flag failed JSON deserialization; the fix normalizes omitted/null to false. The next targeted run had six missing business-profile fixture errors and two insufficient-scoring-fixture failures. Fixtures were completed with real required parent rows and known synthetic repayment evidence. The new pilot browser fixture likewise needed sufficient unchanged scoring inputs while preserving its zero/null assertions. F02 mobile width initially failed before the Urdu font/viewport settled; the test now awaits fonts and two animation frames before the unchanged width assertion and records measured layout diagnostics (390px viewport/390px scroll width, no overflowing elements). The first full regression had one older deliberate-edit test omit expectedVersion; it now submits the initial response version and asserts version advancement while retaining all snapshot-replacement/null assertions. A subsequent full run exposed the new migration fixture leaving a plaintext full name in the shared disposable database; the fixture now uses the existing encryption implementation and test key, preserving strict authentication decryption and all privilege assertions. No assertions, score policy, encryption policy or concurrency checks were weakened. The corrected targeted, browser and final full runs pass.

R01 now has deterministic stale/fresh/equality and old/new attempt PostgreSQL evidence, including the historically flaky recovery scenario on a separate never-dispatched stale document. R02 has same-business parent locks, exact version conflicts, source floors, append-only provenance and human duplicate acknowledgement, with complete rollback tests. R03 uses authenticated actor plus business for interactive financial actions and null actor plus business for background outcomes. Historical failures below remain dated evidence, not current unresolved hardening status.

V29 reservation: `{version:29,feature:"client-pilot R02",author:"Developer B implementation",reviewer:"explicit user pilot policy and coordinated allocation; reciprocal signoff not asserted",filename:"V29__monthly_record_integrity.sql",status:"IMPLEMENTED_LOCALLY_VERIFIED",producerBranch:"dev/fatima",producerCommit:"containing commit",date:"2026-10-24"}`. Tests validate **V1–V19 then V29 / V19→V29 only**. Combined V20–V29 sequencing remains deferred until intentional branch integration. Nineteen production-target cases remain excluded and unaccepted. Java21/PostgreSQL17/TLS, production restore/live-provider/client UAT and reciprocal review remain separate release gates.

## F06 bounded planning — 18–19 October 2026 (Asia/Karachi)

Explicit user request authorizes only a stateless, non-posting cost/pricing preview and EN/UR/RTL user journey. Originally developed on isolated branch `codex/f06-bounded-costing`, base `1f72c6e8500f4a94a103768f1d71f980395af143`, verified after fetching origin. The exact tested tree became commit `14cc912a078485ef7499c58cb5b76641c436f7f0` and was subsequently fast-forwarded into local and remote `dev/fatima` under explicit integration authorization. Integration changed no feature code and preserved the existing untracked files.

| Reserved scope | Sole editor | Status |
|---|---|---|
| New backend estimates package and its unit/endpoint tests | B / backend agent | Complete; editor released |
| Frontend estimates page/components/API, navigation, EN/UR and unit tests | B / frontend agent | Complete; editor released |
| New F06 real browser harness/script | B / browser agent | Complete; editor released |
| F06 documentation/evidence, shared test commands and integrated review | B / root | Complete in containing commit |

No migration reserved or authored; V1–V19 remain unchanged. The preview is a core-finance planning capability using existing permission/session/CSRF/business context, under current `/api` conventions. The future `costing` module and its `projects` dependency remain unchanged/unavailable; no C03/P09 availability semantics change or approval is asserted. P05/P10/P13 remain open; calculation precision is not settlement/accounting rounding. Persistence, approval/history, F05 conversion, tax, FX and all financial posting remain blocked/out of scope.

**Requested bounded development slice complete; full F06 remains PARTIAL_VERIFIED / BLOCKED_DEPENDENCY for persistence and conversion.** [Actual scope and API](F06_IMPLEMENTATION.md), [dated verification](verification/2026-10-19-f06.json). All existing active roles already possess FINANCIAL_DATA_READ; suspended/removed/no-membership and missing-permission paths are tested without inventing a disallowed current role. BigDecimal exact cost arithmetic and explicitly labeled 24-place division calculation precision preserve null denominators; no accounting/settlement policy is approved. Required 800 / 20% fixtures yield 1000 for margin and 960 for markup.

| Fresh F06 gate | Result / qualifications |
|---|---|
| Targeted backend | **33 unit + 8 real PostgreSQL endpoint cases passed**, zero failures/errors/skips |
| Full local backend verify | **968 default cases: 967 passed, 1 existing Windows symlink skip; 122 PostgreSQL cases passed**, zero failures/errors. Includes relevant session/MFA/CSRF/tenant/security tests. Nineteen production-target cases explicitly excluded, not accepted. R01 did not recur; no R01 fix is claimed. |
| Frontend | **81 tests passed**, including 15 F06 cases; TypeScript passed; ESLint zero errors and one existing SessionProvider ref-cleanup warning |
| Production build | **Webpack build passed**, with framework middleware deprecation/Edge runtime warnings; no dependency or lockfile change |
| Real F06 browser | **14 checks passed**, production Next + actual Spring/session/CSRF + disposable PostgreSQL; synthetic accounts/data, AI disabled. Zero browser/CSP/hydration errors or external browser requests. Final evidence capture reviewed in desktop and Urdu/mobile. |
| Existing browser regressions | **24 + 10 + 19 = 53 checks passed** against separate controlled synthetic API fixtures on the production frontend; distinct from real backend evidence |
| Financial/source integrity | Before/after full-row snapshots across nine financial/configuration tables and actual browser monthly/score equality pass. Financial/security/identity/configuration production source, V1–V19, and R01/R02/R03 source/tests unchanged. |

Runtime: Java 26.0.1 compiling release 21, Maven 3.9.16, disposable PostgreSQL 14.22, Node 24.19.0, Next 16.3.8 and Edge. Local fixtures do not establish production Java21/PostgreSQL17/TLS or release acceptance. Initial sandbox dependency copy/JVM inspection stalled; frozen offline pnpm installation lacked policy metadata. Normal permitted frozen installation passed registry policy checks with unchanged manifests/lockfiles. Feature tests passed on first execution; a later browser rerun improves screenshot position only. Details and exact commands are in the verification record.

Published F06 commit: `14cc912a078485ef7499c58cb5b76641c436f7f0`, sole parent `1f72c6e8500f4a94a103768f1d71f980395af143`. The subsequent integration was a clean fast-forward and normal push, verified on `origin/dev/fatima`, without rewriting or retesting an unchanged tree. The test results above describe that exact F06 tree, not later hardening changes. Main and dev/suleman remained unchanged. Full F06 remains PARTIAL_VERIFIED; production acceptance and the nineteen production-target cases were not performed.


## F13 client-pilot remediation — 18 October 2026 (Asia/Karachi, isolated branch `f13-client-pilot-remediation`)

Bounded fixes on base `13c2851c916f6a35968841bfccc8a404708b299a`; not pushed to `dev/fatima` and not merged. Scope: F13 order normalization (`WorkspaceResolver` baseline now filters unavailable widgets before seeding), live recommendation text/status/actions with read-only preview, 409 reload that rebases the unsaved draft onto the latest server layout, language switch that no longer remounts an open draft (non-boundary session revalidation), neutral cash-flow presentation for unknown net using the authoritative `netCashFlow` field, V18/V19 role-privilege test coverage, and first/last keyboard focus retention. No migration, `health-score-v1`, `CashFlowService` or accounting change. `DatabaseRolePrivilegesPostgreSqlIT` is production-target and was updated but not executed locally; `DisposableDatabaseRolesIT` covers the same privileges on disposable PostgreSQL.


## F13 development completion — 17 October 2026 (Asia/Karachi)

The user's explicit F13 implementation request authorizes the complete independent MVP workspace journey. Fetched `HEAD=origin/dev/fatima=9f5b2b46bf9aaa8bacc462c7217a45db46b0fc77`; origin/main remains `b51e27696cccc59b94aa9d9c9388ad0faa5b4176`. Existing untracked document and tmp files are preserved. C03/C10/C12/P09 reciprocal review is pending; no approval or financial policy change is implied.

| Reserved scope | Sole editor | Status |
|---|---|---|
| V19__dashboard_preferences.sql; backend dashboard/workspace package and workspace tests; AuditEventType additions | B / backend agent | Complete; reservation made before editing, V18→V19 upgrade verified; editor released |
| Frontend workspace components/API/translations, LiveDashboard, CashFlowTrend compatibility, F02 preset-help EN/UR strings and workspace helper tests | B / frontend agent | Complete; existing components and financial source values reused; editor released |
| Synthetic browser fixtures and three existing browser suite compatibility edits | B / review agent | Complete; existing assertions preserved and empty-state coverage added; editor released |
| F13 real browser harness/script, docs/contracts/state and integrated validation | B / root | Complete in the containing acceptance milestone; editor released |

**Requested development scope is complete. Formal status is PARTIAL_VERIFIED pending reciprocal C03/C10/C12/P09 review; production acceptance is separate.** Read the [actual F13 contract](F13_IMPLEMENTATION.md) and [dated machine-readable evidence](verification/2026-10-17-f13.json). Four meaningful F02 presets, authenticated batched workspace data, actor/business-scoped versioned overrides, and complete EN/UR add/hide/reorder/resize/preview/save/cancel/reset journeys work end to end. Permission/module restrictions precede saved layout. Empty businesses have one useful first-record state; their layout remains editable. Future producers remain unavailable. Existing authoritative financial services, `health-score-v1`, role grants and global AI defaults are unchanged; no paid provider calls.

**Publication:** M1/M2 backend milestone was pushed and verified at `8ec373c1a600a2a480a1c9813512b2302a403319`. The initial backend gate passed 11 unit + 8 PostgreSQL cases; two later tests strengthened validation and inactive-order retention. M3–M5 frontend/personalization/F02-AI integration was pushed and live-verified at `277eb00945475ae51ab0e23e754bc635ba64fc3e`. M6 records the integrated evidence below. Resolve the final acceptance commit with `git log -1 --format=%H -- docs/phase2/verification/2026-10-17-f13.json`, then verify live origin/dev/fatima/ancestry. The exact final remote SHA is reported after publication, not embedded recursively in its own commit.

| Final gate | Result / scope |
|---|---|
| Full local backend verify, 16 October | **931 default cases: 930 passed, 1 existing Windows symlink skip; 113 PostgreSQL cases passed**, zero failures/errors. R01 did not recur; its historical intermittent defect remains open. Nineteen production-target cases explicitly excluded, not accepted. |
| Final workspace verify, 17 October | **12 unit + 9 real PostgreSQL cases passed**, after the default preset width/order polish. Includes V18→V19 preservation/grants, first-save race, stale versions/configuration, scope and exact source parity. |
| Frontend helpers / static checks / build | **64 passed; TypeScript passed; ESLint zero errors, one existing SessionProvider warning; production webpack build passed**. Final build includes final empty-state and narrow-card fixes. |
| Real F13 browser | **16 checks passed**, production Next + Spring/session/CSRF + real disposable PostgreSQL; all four presets, persistence, concurrency, modules, permissions, business switch, session expiry, Urdu/mobile/keyboard. No runtime/CSP/hydration or external-network errors. |
| Real F02/AI regression | **11 checks passed** on the final frontend, separate Spring/PostgreSQL harness. No paid provider, external-network or browser errors. |
| Synthetic browser regressions | **22 + 10 + 19 = 51 checks passed**, production Next with controlled loopback fixtures; separate from real backend evidence. |
| Visual review | Desktop presets, empty workspace and Urdu mobile screenshots inspected; wide evidence/components avoid tall empty half-rows and narrow money cells retain exact formatted amounts. |

Runtime is Java 26.0.1 compiling release 21, Maven 3.9.16, disposable PostgreSQL 14.22, Node 24.19.0, Next 16.3.8 and Edge. This is not production Java21/PostgreSQL17/TLS acceptance. Sandbox JVM/browser startup and Google Fonts access were blocked; allowed execution succeeded. The network-enabled default Turbopack build failed starting its CSS worker. The supported `next build --webpack` passed without dependency/config changes; the final build retains the existing middleware deprecation warning. All failed attempts remain recorded in the evidence. Browser suites ran sequentially on temporary loopback services with synthetic accounts/data and explicitly simulated AI.

## Historical F02 / AI delivery context

Updated 15 October 2026 (Asia/Karachi). **F02 Business-Specific Configuration + AI-LAUNCH-01 offline development are complete for the requested MVP scope**, explicitly requested by Developer B after onboarding. Formal status remains PARTIAL_VERIFIED pending reciprocal review and the existing full-regression defect R01; client-launch acceptance is deferred. No live model requests, credentials request, production deployment or financial methodology change is authorized. Read [actual scope/contracts](F02_AI_IMPLEMENTATION.md) and the [activation runbook](AI_ACTIVATION_RUNBOOK.md), rather than treating older proposed paths as the implementation.

## Implementation reservation and completion (reserved 12 October 2026)

Fetched baseline: `60f570c53fe0e35248544d24f4d3ac55459564ad`, local and origin/dev/fatima synchronized. Main and dev/suleman are unchanged. V18 is absent in both fetched developer branches (A currently has migrations through V14); unpublished work remains subject to normal coordination.

| Reserved scope | Sole editor | Status |
|---|---|---|
| V18__business_configuration.sql; backend configuration package, related module guards and tests | B / f02_backend | Implemented and tested; editor released; A security review pending |
| backend ai package, schemas/prompts/evaluation resources and tests | B / ai_backend | Offline implementation complete; editor released; no AI migration |
| frontend API/types, onboarding/settings/navigation, translations and AI surfaces/tests | B / feature_frontend | Implemented and tested; editor released; existing permissions and scoring categories retained |
| shared backend configuration, integrated verification, documentation and publication | B / root | Completed in the containing milestone commit; future edits require a new reservation |

The 12 October request authorizes the F02 implementation and a B-owned read-only MVP evidence adapter without waiting for A's future C11. It supersedes the onboarding-only restriction for these two workstreams. It does not approve accounting changes or impersonate Developer A's required review. Existing role permissions remain unchanged. Contract/security review is recorded as pending; real-provider and client-launch acceptance are separate gates.

Implementation direction: preserve mandatory core finance and all legacy MVP defaults; optional module disabling retains historical data/read access and prevents new operational writes; unavailable future modules cannot be enabled. Operating profiles do not change score categories. AI defaults disabled; simulated output requires explicit development configuration and labels. New feature endpoints remain under the existing `/api` convention; the broader `/api/v2` proposal remains unfrozen.

## Repository and publication identity

| Field | Value |
|---|---|
| Repository / persistent branch | `aviongg/sme-financial-webapp` / `dev/fatima` |
| Fetched F13 implementation baseline | `9f5b2b46bf9aaa8bacc462c7217a45db46b0fc77`, HEAD and origin/dev/fatima synchronized before reservation on 15 October |
| Historical F13 backend milestone | `8ec373c1a600a2a480a1c9813512b2302a403319` on origin/dev/fatima; live `ls-remote` matched and subsequent fetches on 17 October confirmed no intervening remote commits before final publication |
| Historical F13 frontend milestone | `277eb00945475ae51ab0e23e754bc635ba64fc3e`; push and live `ls-remote` confirmed on 17 October before the final acceptance commit |
| Verified origin/main | `b51e27696cccc59b94aa9d9c9388ad0faa5b4176` (PR #3 merged 8 October) |
| Baseline relationship | dev/fatima contains main and the prior onboarding/handoff; no branch history replacement |
| Other developer boundary | Outside this task; no implementation inspection, import, checkout or write during the coordinated continuation. Earlier dated references are not current remote verification. |
| Source tested | Final pilot-hardening source on baseline 14cc912a078485ef7499c58cb5b76641c436f7f0; detailed results above |
| Publication commit | Resolve this containing hardening commit with `git log -1 --format=%H -- docs/phase2/verification/2026-10-24-pilot-hardening.json`; exact final normal-push SHA is verified in the external handoff |
| Latest migration | **V29__monthly_record_integrity.sql**, this authorized hardening; V1–V19 preserved |
| Migration allocation / next candidate | V29 implemented for this pass; V20–V28 reserved externally and absent here. Future numbers require explicit coordination. |

The direct user instruction to use dev/fatima supersedes the supplied work division's phase2/integration procedure. Ownership and required financial review remain as specified in that document. No main PR is authorized. No open PR was returned by GitHub search during the audit; no configured tracked GitHub Actions workflow or baseline status was found. An empty CI response is not a pass.

## Completed onboarding deliverables

* Source-grounded repository audit with backend/security/OCR, frontend/live/demo/i18n, all migrations and financial data flow; live GitHub/ancestry and scope verification.
* All fourteen packages plus committed supporting finance/intelligence mapped to reusable code, missing modules, proposed schema/API/frontend/calculations/auth/tests and concrete DoD in FEATURE_REGISTER and three detailed package files.
* Master architecture, source/cutover/OCR double-count prevention, metric ownership, dependency waves, critical path, Developer B sequence and production acceptance separation.
* C01–C12 draft specifications with types/nullability/errors/transitions/versioning/authorization/examples/tests; **C08 belongs to A**. Draft policy register P01–P14; no fabricated approvals.
* Root AGENTS, repeatable new-chat/recovery/commit/push workflow, prompt standard, migration/shared-file reservation rules, source document transcript/hash and verification evidence.
* Local ignored frontend installation restored to frozen pnpm lockfile (Next 16.3.8); declared OCR multipart test dependency restored. No dependency manifest/lockfile/source edits. No permanent DB/server/secrets provisioned. Test server stopped after verification.

## Historical feature and contract status (15 October 2026)

F02, F13 and AI-LAUNCH-01 are **PARTIAL_VERIFIED** in the register's formal review vocabulary. Their requested development journeys are complete: persistent profile/module settings, personalized dashboards, server capability enforcement, opt-in explanations, bounded Ask FinSight, EN/UR and session/tenant isolation. Remaining gates are reciprocal C03/C10/C12/P09/P12 review; R01 is historically intermittent and passed the 16 October full run without a source fix. There is no missing initial UI/API/DB journey or A implementation dependency for these authorized MVP slices. Real-provider compatibility, model quality and production/client acceptance remain separate and unperformed. No contract is FROZEN, no P01–P14 decision is signed, and no owner/reviewer signoff has been supplied.

Apart from the separately recorded bounded F06 preview above, all other F01/F03/F04/F05/F07/F08/F09/F10/F11/F12A/F12B and supporting packages remain **DRAFT, not implemented**, apart from explicitly reused MVP capabilities. A dependency cannot be considered ready merely because its proposed DTO appears in documentation. The current slices preserve financial recognition, valuation, accounting rounding and `health-score-v1`.

| Contract owner | IDs | Review / readiness |
|---|---|---|
| A | C01 C02 C04 C06 **C08** C09 C11 | B reviewer; all draft / real producer absent |
| B | C03 C05 C07 C10 C12 | A reviewer; C03/configuration, C10/workspace and narrow C12 wire subsets implemented in the actual-scope documents; broader drafts unfrozen; C05/C07 producers absent |

## F02 / AI offline verification, 14–15 October 2026

Exact commands, dates, totals and limitations are preserved in [machine-readable evidence](verification/2026-10-15-f02-ai.json). Results come from individual run logs, not accumulated stale Maven XML. Runtime: Java 26.0.1 compiling release 21, Maven 3.9.16, real disposable PostgreSQL 14.22, Node 24.19.0, Next 16.3.8 and Edge. This is not the Java 21/PostgreSQL 17 production stack.

| Gate | Result | Scope / qualifications |
|---|---|---|
| Final default backend suite | **919 run, 918 passed, 1 existing Windows symlink skip**, zero failures/errors | Included in the final local Maven verify on 15 October |
| Final full local PostgreSQL/package verify | **FAIL: 104 run, 103 passed, 1 failure**, zero errors/skips | R01 document-recovery assertion recurred. All 12 new F02/AI integration cases passed. Nineteen production-target cases explicitly excluded, not accepted. |
| Isolated new PostgreSQL suites | **12 passed**, zero failures/errors/skips | Real login, JDBC sessions/CSRF, tenant/role/module boundaries, audited persistence, V17→V18 upgrade and exact authoritative AI evidence |
| AI evaluation revision 2 | **100 parameterized cases passed** as part of the default suite | 20 families, 30 accepted/45 rejected provider outputs/25 unsupported questions; synthetic contract checks, not model-quality evidence or 100 independent financial situations |
| Frontend helper/API tests | **52 passed**, zero failures/skips | 14 October; final frontend source unchanged afterward |
| TypeScript / ESLint / production Next build | **Pass / pass / pass** | One existing SessionProvider cleanup-ref warning; no dependency/lockfile change |
| Synthetic browser suites | **22 + 10 + 18 = 50 checks passed** | Production Next with loopback fixture API; no browser/CSP/hydration errors; screenshots inspected |
| Real HTTP browser journey | **11 checks passed** on final source, 15 October | Production Next + real Spring/session/CSRF + disposable PostgreSQL, simulated AI and synthetic accounts/data; owner/viewer, persistence, explanations, module/history safety, tenant switching and Urdu mobile; no external browser requests or runtime/CSP/hydration errors; desktop and both Urdu screenshots inspected |
| Source / documentation integrity | **Pass** | V1–V17, authoritative financial services, security/identity services, dependencies and lockfiles unchanged; relative links and whitespace checked; final staged secret scan recorded in evidence |

The initial 14 October full run exposed new test-fixture session/CSRF setup and a missing synthetic document UUID; these were corrected using actual login/JDBC sessions and real CSRF cookies without changing production security. The strengthened evaluation exposed score questions being routed by incidental words such as “recorded”; the explicit-score route now takes precedence, with a regression assertion. The intermediate targeted rerun caught CSRF test-postprocessor contamination; both new suites now use the real token/cookie flow.

One 15 October broad command omitted the documented production-suite exclusions: its default suite passed and all 104 local integration tests passed, but all 19 production-target cases errored on missing explicit acceptance-environment settings. That command is **failed**, not production verification. The corrected final local command then reproduced R01 and remains **failed**; earlier passes do not erase it. No assertions were removed and no unrelated recovery code was changed. OCR/backup/production-configuration fixture results below are historical 10 October evidence, not fresh runs for this milestone.

Offline development is implemented and feature-tested. Real-model quality, real API/billing compatibility and deployed client acceptance are **not run / not accepted**. AI remains disabled by default; development simulation is explicitly labeled. C03/C12/P09/P12 review is pending, and no new A-side implementation is required for this MVP evidence adapter.

## Historical onboarding verification on 10 October 2026

Commands and scopes are detailed in DEVELOPMENT_SETUP and [machine-readable evidence](verification/2026-10-10.json). Counts below come from **current run logs**, not summing stale Maven report files from prior runs. Historical 8 October results are not counted again.

| Gate | Result | Scope / qualifications |
|---|---|---|
| Backend default Maven test | **754 run, 753 passed, 1 skipped**, 0 failures/errors | Unit/MockMvc plus included real embedded PostgreSQL tests; existing Windows storage symlink capability skip |
| Full Maven local PostgreSQL/package verify | **FAIL: 92 integration tests, 91 passed, 1 failure**, 0 errors/skips; Surefire again 754/1 skip | R01 below; two production-target suites excluded explicitly, nineteen cases not accepted. Packaging before Failsafe is not overall build success. |
| Full local Failsafe rerun | **Same 91/92 pass, same failure** | Confirms full regression gate remains failed; no assertions disabled |
| Isolated DocumentSecurityPostgreSqlIT rerun | **2 passed** | Does not erase failure in full runs; possible async race/test isolation issue |
| Java/FastAPI HTTPS/configuration | **15 passed** (4 HTTPS + 11 config) | Actual local TLS/uvicorn/auth; provider output controlled; no Google call |
| Frontend frozen dependency install | **Pass**, 356 packages, Next 16.3.8 | Initial stale 16.3.5 corrected; offline store lacked one package, authorized network install succeeded; lockfiles unchanged |
| Frontend API/helper tests | **36 passed**, no failures/skips | Rerun on restored exact install; mocked fetch and real modules |
| TypeScript / ESLint | **Pass / pass**, one pre-existing lint warning | `tsc --noEmit --incremental false`; SessionProvider cleanup ref warning remains |
| Next production build | **Pass**, live mode | Correct API rewrite; initial font-download block resolved with allowed network; middleware deprecation remains |
| Browser fixture suites | **22 + 10 passed**, zero browser/CSP/hydration errors | Current production Next + Edge + synthetic API on loopback; mobile/Urdu checks and screenshot inspected. No real Spring in browser fixture. |
| OCR regression | **248 passed**, two upstream warnings | Current source; fixture providers only. Also ran using existing integration test interpreter; not two distinct coverage sets. |
| Backup/recovery fixtures | **46 passed** | Real age/AES-GCM but simulated PostgreSQL/process boundary; first environment lacked pyrage, recovered with existing test interpreter |
| Production configuration | **15 passed** | PyYAML + Git Bash shell fixtures; not actual Docker/TLS/provider acceptance |
| Docs/source integrity | **Passed**: links/heading anchors, 14 package IDs, 12 parseable contract examples, 17 unchanged migration hashes, whitespace, Gitleaks scans of new docs and the complete staged diff (zero findings) and unchanged application/configuration/lockfiles | See final verification evidence/commit review; no secret/generated-file commit intended |

## Historical findings and remaining acceptance gates

The observations below retain their original failure evidence. R01–R03 are now remediated and locally verified by the authorized hardening pass at the top of this document; production and reciprocal-review gates remain separate.

| ID | Finding / state | Owner or next review / required action |
|---|---|---|
| R01 | `backend/src/test/java/com/app/sme_health_backend/documents/DocumentSecurityPostgreSqlIT.java:416` failed in two 10 October full runs and recurred in the final 15 October local full run: expected `processing_interrupted`, actual `unavailable`. Other full/isolated runs passed. Test retries asynchronously, then manually sets processing/recovery state. Timing interference is source-consistent, not yet proved as sole cause. | Remediated in this explicit pilot-hardening pass; deterministic PostgreSQL/browser/full-regression evidence and remaining release limits are recorded above. Historical failed runs remain failures. |
| R02 | Source-inferred same-month distinct-document/manual contribution race and lack of economic-source deduplication; snapshot overwrite can lose prior OCR contribution. | Remediated in this explicit pilot-hardening pass; deterministic PostgreSQL/browser/full-regression evidence and remaining release limits are recorded above. Historical failed runs remain failures. |
| R03 | Several monthly/document/WhatsApp audit calls confuse business UUID with actor UUID and omit business linkage. | Remediated in this explicit pilot-hardening pass; deterministic PostgreSQL/browser/full-regression evidence and remaining release limits are recorded above. Historical failed runs remain failures. |
| R04 | Legacy scale validation, source/evidence history, negative cash/overdraft and score-unavailable posting behavior need decisions. | P01/P02/P10/P14; preserve old methodology and missing values. |
| R05 | OCR startup recovery/scheduling/storage has single-node and DB/file-boundary limitations; high-volume search/list unbounded. | Relevant future operational slice; no unsolicited infrastructure replacement. |
| R06 | Required A/B financial policy and interface approvals absent. | Relevant owner/reviewer review; F02 starts with C03/C12/P09 subset, F13 adds C10. No implementation approval inferred from docs push. |
| E01 | Docker/production Java21/PostgreSQL17 TLS/HBA/grants, nineteen target tests, deployed ingress browser, real encrypted restore not run. | A DB/recovery + B Docker/browser, explicitly authorized disposable acceptance environment; production deploy requires separate request. |
| E02 | Real SMTP, Google OCR accuracy/CA/proxy and WhatsApp inbound/outbound provider acceptance absent. | Assigned owners plus approved credentials/consent; fixtures do not close these gates. |

The historical baseline failure remains recorded even if a later run passes. R01 passed the 16 October F13 full run; this does not establish a fix. Current local engineering evidence does not establish production acceptance or reciprocal policy signoff. No unrelated document recovery/source-accounting fix is included in F02/AI/F13.

## Migration and shared-file reservations

| Version | Feature | Author / reviewer | Filename / status / commit |
|---|---|---|---|
| V1–V17 | Existing MVP | Historical | Applied/tested baseline; immutable |
| V30 (formerly V18) | F02 | B author / A reviewer pending | V30__business_configuration.sql (renumbered from V18 on 2026-10-30, byte-identical); implemented and upgrade-tested on dev/fatima; reserved at 60f570c on 2026-10-12; producer is the containing milestone commit |
| V31 (formerly V19) | F13 | B author / A reviewer pending | V31__dashboard_preferences.sql (renumbered from V19 on 2026-10-30, byte-identical); reserved at 9f5b2b4 on 2026-10-15, V18 upgrade tested on 16–17 October; producer `8ec373c1a600a2a480a1c9813512b2302a403319` |
| V32 (formerly V29) | Client-pilot R02 | B author / explicit user policy and coordinated allocation; reciprocal signoff not asserted | V32__monthly_record_integrity.sql (renumbered from V29 on 2026-10-30, byte-identical); V19→V29 and fresh branch schema verified; producer is this hardening commit |
| V33 (formerly V30) | F05 Phase A — Project Planning + Budgeting Foundation | B author / A reviewer pending | V33__project_planning_foundation.sql (renumbered from V30 on 2026-10-30, byte-identical); implemented and V29→V30 upgrade-tested on 2026-10-25 on base `ea8e812f1d891c07362883a4374754e48485c884` (`dev/fatima` via isolated worktree `codex/f05-project-planning-phase-a`); producer is the containing F05 Phase A commit |
| V34 (formerly V31) | F04 Phase A — Commercial Documents | B author / A reviewer pending | V34__commercial_documents_foundation.sql (authored as V31 in `f5aac5a53f6ad2d8cc14188c28ab13e5dc8c4701`, renumbered on 2026-10-30, byte-identical) |
| V18–V29 | Reserved for Developer A unified history | A | Absent on the standalone Developer-B branch by agreement (Candidate A); no placeholders |
| V35 | F09 Sampling Phase A | B author / A reviewer pending | V35__sample_cost_planning_foundation.sql; source commit `f44fd6c` (base `311de78`); in the **local integrated Developer-B candidate** `claude/dev-b-integration-v35-v37` (fresh V1–V17, V30–V37; populated V34→V35→V36→V37); **not on dev/fatima, not pushed** |
| V36 | F06 Phase B persisted estimates | B author / A reviewer pending | V36__persisted_estimates_and_conversion.sql (authored in isolation as V33 at `8ac5da2`, renumbered in the local integrated Developer-B candidate `claude/dev-b-integration-v35-v37`); **not on dev/fatima, not pushed** |
| V37 | F08 Phase A — Inventory catalog foundation | B author / A reviewer pending | `V37__inventory_catalog_foundation.sql`; source commit `cd0f624` (base `311de78`); in the local integrated Developer-B candidate `claude/dev-b-integration-v35-v37` after V35/V36; **not on dev/fatima, not pushed** |

V30 reservation record: `{version:30,feature:"F05 Project / Job / Order Finance — Phase A (Project Planning + Budgeting)",author:"Developer B",reviewer:"Developer A (pending)",filename:"V30__project_planning_foundation.sql",status:"IMPLEMENTED_LOCALLY_VERIFIED",producerBranch:"dev/fatima (via isolated worktree codex/f05-project-planning-phase-a)",producerCommit:"containing commit",baseCommit:"ea8e812f1d891c07362883a4374754e48485c884",date:"2026-10-25"}`.

Shared-file reservations for F05 Phase A (`B / codex/f05-project-planning-phase-a`, completed and released in the containing commit): `backend/src/main/java/com/app/sme_health_backend/audit/model/AuditEventType.java`, `backend/src/test/java/com/app/sme_health_backend/database/DisposableDatabaseRolesIT.java`, `backend/src/test/java/com/app/sme_health_backend/database/DatabaseRolePrivilegesPostgreSqlIT.java`, `frontend/src/lib/api/navigation.ts`, `frontend/src/components/layout/Sidebar.tsx`, `frontend/src/components/layout/MobileNav.tsx`, `docs/phase2/IMPLEMENTATION_STATE.md`, `docs/phase2/F05_PHASE_A_IMPLEMENTATION_PLAN.md`, `docs/phase2/F05_PHASE_A_IMPLEMENTATION.md`.

Reserve `{version,feature,author,reviewer,filename,status,producerBranch,producerCommit,date}` before authoring SQL. Only reuse a cancelled reservation if it was never applied/shared and both agree. Coordinate numbers across branches in this file; do not assume A's unseen WIP cannot collide. No blanket V18–V40 preallocation.

Shared-file editing for this pass is complete and released. V29 adds the documented contribution privileges; financial writes use the bounded integrity contract above. Scoring, cash-flow methodology and other feature implementations remain unchanged. Future slices must renew reservations; A's work remains A-owned regardless of which reviewed source is later integrated into dev/fatima.

## Next actions and recovery

This authorized hardening task ends after its single verified normal push. Do not begin another feature automatically. A later intentional branch integration must validate the combined Developer-A V18–V29 history with the Developer-B V30–V34 chain (see Candidate A resequencing above); production/provider/client and reciprocal-review gates remain separate. F06's bounded preview is already integrated; persistence, approval/history and F05 conversion remain future work requiring a separate request. Historical R01/R02/R03 failures are retained above and superseded for this bounded development scope by the new evidence.

Preserved unrelated local files: `docs/Phase_1_Backend_Remaining_Work.docx` and pre-existing `tmp/`. F13 raw evidence is under `tmp/f13` and `tmp/f13-workspace-postgres*.log`; historical F02 and onboarding evidence remains under its original directories. All are untracked and excluded from publication. Do not clean them by broad recursive deletion. New chats use committed summaries and repeat required checks rather than depending on local scratch. Task-owned loopback servers are stopped after final browser acceptance; harnesses close their own browser/Spring/disposable database. No permanent local server or database was provisioned.
