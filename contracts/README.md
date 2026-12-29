# Financial contracts

What the ledger, the modules that post to it, and everything that reads from it have agreed. Types and worked examples
only: **nothing here is connected to the application yet**, and no ledger exists in `main`.

- Backend types: `backend/src/main/java/com/app/sme_health_backend/financialcontracts/`
- Frontend types: `frontend/src/lib/api/financial-contracts.ts`
- Worked examples: `contracts/fixtures/`, read by the tests of both sides

Both developers approve any change here, before the code that needs it. Adding an optional field keeps the version.
Changing a meaning needs a new version. All data is made up.

## Posting

1. The module that owns a business action sends an `AccountingEvent` through `PostingPort`, inside its own database
   transaction. It gives business facts. For automatic events, only the ledger chooses accounts, debits and credits.
2. Business, event type and source (type, id, line, revision) identify a posting. The same event posts once.
3. Journals are never changed. A correction is a reversal, then a new entry. The ledger dates a reversal: the original
   date if it is open, otherwise the first open day after it, never later than today. If no day is open, the reversal is
   refused. No period is ever reopened silently. The original entry, the reason and the real time are kept.
4. Normal verified actions post by rule. `MANUAL_JOURNAL`, `OPENING_BALANCE` and `EXCEPTIONAL_CORRECTION` need
   `ApprovalEvidence`.
5. `taxDecisionId` stays null. Live tax is disabled until a qualified professional has approved the rules.

### Modes and the failure boundary

| Mode | Posting succeeds | Posting fails |
| --- | --- | --- |
| `OFF` | Nothing posts | Not applicable |
| `SHADOW` | Journal kept | No journal, failure recorded, user's action still succeeds |
| `AUTHORITATIVE` | Journal kept | The whole action is cancelled |

A journal's balance is checked by a deferred constraint. Left deferred, it runs at commit, when the savepoint is gone,
and cancels the user's action even in `SHADOW`. So the check runs inside the savepoint
(`SET CONSTRAINTS … IMMEDIATE`) and then returns to deferred, or the next journal in the same transaction would fail on
its first line. `ShadowPostingBoundaryPostgreSqlIT` proves each of these on PostgreSQL through the application's transaction
manager. An exception must also be caught before it leaves a transactional method, or Spring rolls the whole action back at
commit. `fixtures/posting-modes.json` lists the cases the real implementation must pass, through the application's own
transaction manager.

A lost database connection or a failed commit still cancels the action in every mode. A savepoint cannot prevent that.

### Manual journals

An accountant can post any legitimate adjustment, choosing the accounts. `MANUAL_JOURNAL`, `OPENING_BALANCE` and
`EXCEPTIONAL_CORRECTION` may carry `lines`: account, side, amount, description, and optionally a counterparty or project.
There is no limit on the number of lines. The controls are:

- **Balance:** lines total to zero in PKR. The types refuse anything else, and the database checks it again.
- **Accounts:** every account is active and in the business's own chart. A `MANUAL_JOURNAL` cannot reach an account that
  another module controls, such as receivables or stock, because the two would then disagree. That change goes through
  the owning module. An approved `EXCEPTIONAL_CORRECTION` can, when the ledger itself is wrong.
- **People:** preparing and approving are permissions, checked by the ledger. See Approval below.
- **Period:** a closed period refuses the entry.
- **History:** the source revision, preparer, approver, reason and times are kept, and a posted entry only changes by
  reversal. Editing a draft makes a new revision, which needs a new approval.

**Templates are optional shortcuts.** A `MANUAL_JOURNAL` may instead name one in a component's `category`, such as
`ACCRUED_UTILITIES`, and the ledger fills in the accounts. A template never limits what an accountant can enter by hand.
The entry screen can come later without changing this contract. `fixtures/manual-journals.json` lists the cases.

### Approval

The approver is an active owner or accountant, and is not the preparer. When the owner is the only eligible approver,
they may approve their own entry with a written reason, and the audit log marks the exception. `fixtures/approvals.json`
lists who may approve what.

## Reading

- Statements and metrics start from one `FinancialSnapshot`. `basis` says whether it came from the ledger or from
  today's calculations, so consumers do not change when the ledger takes over.
- Every figure has a state. An unknown figure is null with a reason, never zero.
- `STALE` and `PROVISIONAL` figures are shown with a label. `CONFLICTING` shows no single figure.
- Amounts are decimal strings with at most four decimals. Dates are `YYYY-MM-DD` in Asia/Karachi. Times are UTC.

Trial balance, drilldown and reconciliation reads are added with the ledger reads package, S7. Tax types come with S9.

## Fixtures

| File | Proves |
| --- | --- |
| `trading-pkr` | The engineering business for Gates B, C and D: PKR only, no tax lines |
| `trading-illustrative-tax` | The same business with the blueprint's 18% example. Arithmetic only: it approves no rate or treatment |
| `services` | Receivables and accruals with no stock. No cost of sales is normal here |
| `missing-cost` | One sale without a stock issue makes cost, profit, stock and equity unavailable |
| `two-businesses` | One business can never see or total the other's figures |
| `overdue-bills` | Overdue bills are assumed paid immediately unless rescheduled |
| `overdue-bill-part-scheduled` | Only the unpaid, unscheduled balance is assumed paid at once; the rescheduled part counts once |
| `reversal-dates` | Which date a reversal or void carries, and when it is refused |
| `manual-journals` | Journals with accounts chosen by a person, and every reason one is refused |
| `posting-modes`, `approvals` | The posting and approval cases above |

`accounts.json` names accounts for the fixtures only. It is not the product's chart of accounts, and these examples do
not certify an accounting framework for any real business.

Still to come, each with the package that needs it: statements across a closed period (S3), foreign currency (S5), loss-making and
no-history businesses (F7), and construction (F9, after its revenue policy is approved separately).
