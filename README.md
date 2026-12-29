# Zarwia: SME financial platform

Zarwia, previously called FinSight, helps small and medium businesses keep financial records and understand their financial health. **`main` is the only permanent branch and holds the complete current application, v3.1.**

- **Working on the code:** read [CONTRIBUTING.md](CONTRIBUTING.md) first. It covers branches, reviews, tests, migrations and AI-generated code.
- **AI assistants:** follow [AGENTS.md](AGENTS.md).
- **Deploying or demonstrating v3.1:** start with the [deployment handoff](docs/handoff/zarwia-v3.1/README.md).

The application covers accounts and transactions, receivables and payables, invoices and bills, projects, inventory, commissions, foreign exchange, bank reconciliation, reports, an explainable health score, forecasts, reviewed document extraction, team access and a Zakat preview, in English and Urdu. Live mode uses authenticated backend APIs. Sample data appears only in explicit demo mode.

## Application architecture

| Directory | Responsibility |
| --- | --- |
| `frontend/` | Next.js 16 / React 19 / TypeScript application, English/Urdu and RTL, authenticated business workflows |
| `backend/` | Java 21 / Spring Boot 4.1 API, JDBC sessions, CSRF, MFA, tenant isolation, RBAC, encryption, audit, financial calculations and persistence |
| `ai-service/` | FastAPI document OCR/parsing service with a Google Cloud Vision adapter; authenticated backend transport and user-reviewed extraction |
| `backend/src/main/resources/db/migration/` | Authoritative Flyway migrations **V1–V52**, which are frozen; new ones start at V53 |
| `docker/`, `docker-compose.prod.yml` | Production ingress, database role/TLS, secret, storage and OCR transport configuration |
| `scripts/` | Deployment checks, dependency auditing and encrypted backup/staging recovery tooling |
| `docs/` | Current setup, security, verification and historical handoffs |

The application does not yet have a complete balanced general ledger, statutory tax filing or certified accounting compliance.

## Start from main

```sh
git clone https://github.com/aviongg/sme-financial-webapp.git
cd sme-financial-webapp
git switch -c feat/<your-name>/<topic>
```

In an existing checkout, run `git switch main` and `git pull --ff-only` before creating the branch.

Use [frontend setup](frontend/README.md) for live and demo configuration, [OCR setup](ai-service/README.md) for the extraction service, and the [production runbook](docs/PRODUCTION_RUNBOOK.md) for services, secrets, database roles and migrations. Migrations run separately from the restricted runtime application. A checkout does not supply production credentials or verified external providers.

## Current limits

**Passing CI is not production acceptance.** Container builds, PostgreSQL 17 roles and TLS, backup and restore, deployed browser behaviour, and real OCR, email and WhatsApp delivery still need their own acceptance. Do not use real customer data before then.

Do not deploy the OCR service while its Pillow security advisory ([GHSA-rr9w-vmjp-9cg9](https://github.com/advisories/GHSA-rr9w-vmjp-9cg9)) is open.

## Older documents

Documents under `docs/` that name another branch, such as `dev/fatima` or `dev/suleman`, are dated records. They explain past decisions and evidence. They are not current instructions.
