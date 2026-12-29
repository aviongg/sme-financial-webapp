# Feature workflow for AI-assisted sessions

This replaces the October workflow, which worked directly on `dev/fatima`. That version is in Git history.
[CONTRIBUTING.md](../../CONTRIBUTING.md) and [AGENTS.md](../../AGENTS.md) are the authority. This page adds only
what a new session needs to pick up and hand over a feature.

## Start

1. Read `AGENTS.md`, `CONTRIBUTING.md` and the relevant feature, contract and policy documents. Treat dated
   audits as maps to check, not as current truth.
2. Run `git status` and `git fetch origin`. Preserve any uncommitted work, then branch from `origin/main`.
3. Check open pull requests for shared files and migration numbers already in use.
4. Confirm that the services you depend on exist in `main`, and that any financial policy you rely on was
   really approved. A generated draft is not an approval.
5. State the bounded result you will deliver. If something it needs is missing, say so. Never fill the gap
   with fake production balances.

## Finish

1. Run the tests that `CONTRIBUTING.md` requires for the change, and record the exact commands, commit,
   totals, failures and skips. A mocked test is not database, browser or production evidence.
2. Review the full diff for secrets, generated files and unrelated edits. Stage files by name.
3. Push the branch, open a pull request and ask the other developer to review it.

## Handoff

If work stops before the pull request is ready, leave this in its description:

```text
Date/time and timezone:
Repository / branch / last fetched origin main:
Feature / slice / owner / reviewer:
Baseline and delivered commit(s); pull request:
Implemented user journeys / explicitly incomplete journeys:
Changed source/docs/contracts / frozen versions / approval evidence:
Latest migration / reservations / upgrade results:
Tests: exact commands, environment, counts, skips, failures:
Browser/API fixtures versus real DB/deployed/provider evidence:
Financial/source/tenant reconciliation evidence:
Known defects, absent producer services, pending policy decisions:
Local uncommitted/untracked work preserved:
Next concrete authorized step:
```
