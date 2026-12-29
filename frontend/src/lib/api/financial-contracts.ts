/**
 * What the backend sends for shared financial figures. The meaning and worked examples are in contracts/README.md;
 * tests/financial-contracts.test.mjs checks this file against the same examples as the backend.
 */

/** Whether a figure in each state has a value to show. When false it is null with a reason, never zero. */
export const RESULT_STATES = {
  VALID: true,
  PROVISIONAL: true,
  STALE: true,
  CONFLICTING: false,
  INSUFFICIENT_HISTORY: false,
  UNAVAILABLE: false,
  NOT_APPLICABLE: false,
} as const;
export type ResultState = keyof typeof RESULT_STATES;

export const SNAPSHOT_ITEMS = [
  'REVENUE', 'COST_OF_SALES', 'GROSS_PROFIT', 'OPERATING_EXPENSES', 'FINANCE_COST', 'INCOME_TAX', 'PROFIT',
  'CASH', 'RECEIVABLES', 'SUPPLIER_ADVANCES', 'INVENTORY', 'INPUT_TAX', 'FIXED_ASSETS',
  'PAYABLES', 'ACCRUED_LIABILITIES', 'CUSTOMER_ADVANCES', 'OUTPUT_TAX', 'LOANS', 'EQUITY',
] as const;
export type SnapshotItem = typeof SNAPSHOT_ITEMS[number];

export interface FinancialFigure {
  /** A decimal string. Never convert it to a number before showing it. */
  amount: string | null;
  currency: string;
  state: ResultState;
  /** Present for every state except VALID. */
  reason: string | null;
  affectedCount: number | null;
}

export interface FinancialSnapshot {
  contractVersion: '1.0';
  from: string;
  to: string;
  basis: 'LEDGER' | 'LEGACY_CALCULATION';
  ledgerPosition: number | null;
  policyVersions: Record<string, string>;
  figures: Record<SnapshotItem, FinancialFigure>;
}

export interface MetricResult {
  key: string;
  formulaVersion: string;
  from: string;
  to: string;
  accountingBasis: 'ACCRUAL' | 'CASH';
  unit: 'PERCENT' | 'RATIO' | 'DAYS' | 'MONTHS' | 'PKR';
  value: string | null;
  state: ResultState;
  reason: string | null;
  evidence: { entityType: string; entityId: string; description: string; recordedAt: string }[];
}
