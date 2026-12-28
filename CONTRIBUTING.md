# How we develop Zarwia

Two developers work on this repository: Suleman (`@aviongg`) and Fatima (`@fasghar2003`).
These rules also apply to any AI assistant working for either of them.
They replace older instructions elsewhere in this repository about where to work and how to merge.

## Branches

- `main` is the only permanent branch. Nobody pushes to it directly.
- Start each piece of work from the latest `main`, on its own short-lived branch:
  `<type>/<person>/<topic>`, for example `feat/suleman/ledger-posting`, `fix/fatima/report-totals`
  or `docs/fatima/metric-definitions`. Types are `feat`, `fix`, `docs`, `test`, `chore` and `ci`.
  A name set by a tool, such as `claude/...`, is fine too.
- One branch holds one coherent piece of work with its tests and documentation. Do not split it into
  tiny pull requests, and do not mix unrelated changes.
- Aim to merge within a few days, then delete that branch. The older branches from before v3.1 stay until
  Fatima approves their cleanup.
- Never force-push a branch the other person has used or reviewed.
- `dev/fatima` and `dev/suleman` are retired. Do not start new work on them.

## Pull requests

- Every change reaches `main` through a pull request. Open it as a draft while you are still working.
- Write the title as `type(area): result`, for example `fix(reports): count refunds once`.
- The other developer reviews and approves, from their own account. Nobody approves their own work
  through a second account.
- GitHub requests that review by itself when a pull request is ready, because `.github/CODEOWNERS` names
  both developers and leaves out the author. So open it from the account of the person the work is for:
  Fatima's work goes to Suleman, and Suleman's goes to Fatima. Request the review by hand only if it is missing.
- Update the branch from `main` before asking for review, because later changes need a new approval.
- Changing the code after approval cancels it, and whoever pushed last cannot be the one to approve. Resolve every review comment before merging.
- Required checks must pass on a branch that is up to date with `main`. Never skip, disable or
  weaken a test to get there.
- Squash-merge ordinary work. Use a merge commit only when the branch history must survive, such
  as the v3.1 integration.
- `main` must always work. If a merge breaks it, revert it with a pull request first and repair it after.

## Merging

**Routine changes** need no further go-ahead. The author, or an assistant working for them, may merge once:

- the other developer has approved the final version and every comment is resolved;
- all required checks pass. If another check fails, the pull request names the documented problem that already
  exists on `main`, and shows that the change neither causes it nor makes it worse; and
- nothing in the list below applies.

**These also need a clear yes from both developers in the pull request.** The reviewer's approval is one,
and the author's written comment is the other. An assistant never writes that comment for them:

- any financial calculation, or accounting, tax or recognition policy;
- a database migration, or anything that changes or deletes stored data;
- authentication, permissions, business separation, encryption or secrets;
- a security exception, or a known advisory left open for longer than the times below;
- a breaking API change, a major dependency upgrade, or a change to product scope or architecture;
- CI workflows, required checks, `CODEOWNERS` or this policy.

If it is unclear which kind a change is, treat it as the second. Never bypass branch protection,
make up a review or accept a new security vulnerability without saying so.

Merging is not permission to deploy. Production deployment, real customer data, repository settings and
destructive actions, such as deleting branches or tags, are always decided separately.

## Who leads what

The lead decides the approach and answers for quality. The other person reviews.

| Lead | Areas |
| --- | --- |
| Suleman | Ledger, accounts, posting, obligations, reconciliation, tax, login and permissions, configuration, Docker, backups, CI, migration numbers |
| Fatima | Reports, health score, risk, forecasts, projects, inventory economics, navigation, English and Urdu text, demo cases |
| Both | API contracts and test fixtures used by both sides, and any change to how money is recognised, valued or rounded |

One person at a time edits these shared files; say so before you start: `backend/pom.xml`,
`frontend/package.json` and `pnpm-lock.yaml`, `application*.properties`, `globals.css`,
the root layout and navigation, and the security configuration.

## Tests each change needs

Every pull request runs the full set of checks. The table says what the author must add or show.

| Change | Required |
| --- | --- |
| Financial calculation or posting | Worked example with exact expected amounts; rounding, zero, missing and negative cases; a repeated request posts once; reversal restores balances; PostgreSQL test for anything stored. Missing data shows as unavailable, never as zero |
| Login, permission or business data | A test that another business cannot read or change it; a test for each role that must be refused; session and CSRF protection kept |
| Database migration | Upgrade from the previous version with data in the tables, and a fresh install; correct grants for the restricted `finsight_app` role; a note on how to recover if it fails |
| API used by the other side | Shared example updated and tested by both sides; a breaking change needs both approvals |
| Screen | Unit test, plus browser test for a main journey; English, Urdu and right-to-left; loading, empty and error states |
| Dependency, CI or Docker | Relevant suite passes; release images build when Docker files or base images change |

Tests must not depend on today's date. Fix the clock, or build expected dates from the record under test.

Run before asking for review:

```sh
cd backend && ./mvnw -B test
python scripts/release/postgres_gate.py          # from the repository root
cd frontend && pnpm test && pnpm typecheck && pnpm lint && pnpm build:release
cd ai-service && python -m pytest -q
```

State what you ran, on which commit, and what you skipped. A pass on an older commit does not count as a pass now.

## Database migrations

- Migrations V1 to V52 are frozen. Never edit, rename or delete a merged migration; add a new one.
- Suleman allocates numbers from V53 upwards. Get yours before writing the migration, then open a draft
  pull request with the number in its title, so it is visible as taken. Keep one migration per pull request.
- The `migration-guard` check refuses edited, renamed, deleted or renumbered migrations and reused numbers.
- Change structure in steps: add the new, move the data, and remove the old in a later release.
- Test only against disposable databases with made-up data, never a shared or customer database.

## AI-generated code

AI assistants may write code, tests and documents here. A person stays responsible for all of it.

- **Author.** Whoever asked for the change is its author. They read every line and can explain it
  before asking for review. If they can't, it is not ready.
- **Disclosure.** Say in the pull request which parts an AI wrote and what you checked yourself.
- **Review.** The other developer reviews it as they would any code. An AI review can help, but it
  never counts as the approval.
- **Money, tax and permissions.** Check formulas, tax rates and accounting treatment against an
  approved policy or official source, and cite it. An assistant's own statement is not a source.
- **Tests.** Compare expected amounts with a figure worked out independently, not with the code's own
  output. Look closely at any existing test the assistant changed.
- **Dependencies.** Confirm that a suggested package exists, is maintained and is really needed.
- **Data.** Never give an assistant real customer data, credentials or private keys.
- **Limits.** An assistant may work on a branch and open a pull request. It may
  commit, push its branch, request the review and fix failing checks without asking first. It merges
  only under [Merging](#merging). It never pushes to `main` or approves a pull request. It changes
  repository settings, deletes branches or tags, or deploys only when a developer asks for that exact
  step. It never uses a real customer database.

## Security and data

- This repository is public. Never commit credentials, tokens, private keys, real customer names,
  tax numbers, invoices, bank data or document scans. Use made-up examples.
- If a secret is committed, treat it as stolen: revoke and replace it first, then tell the other
  developer. Deleting the file is not enough, because the history is public.
- When the dependency check reports an advisory, the lead for that part responds: critical or high
  within 2 working days, others within 2 weeks. Update it, or record in the pull request why it does
  not affect us, who agreed and when to look again.
- Dependabot proposes updates. Review and test them like any other change.
- Never hide a finding by ignoring it in the scanner or removing the check.
- Report a suspected vulnerability privately to the other developer, not in a public issue.

## Done means

It works against the real API, the tests above exist and pass, the other developer has approved it,
and the documentation matches. Passing CI is not approval to deploy or to use real customer data.
