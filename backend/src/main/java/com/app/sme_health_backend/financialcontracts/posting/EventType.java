package com.app.sme_health_backend.financialcontracts.posting;

/** Business events the ledger understands. The ledger alone turns an event into accounts, debits and credits. */
public enum EventType {
    CASH_SALE,
    EXPENSE_PAID,
    TRANSFER,
    CUSTOMER_RECEIPT,
    SUPPLIER_PAYMENT,
    ADVANCE_APPLIED,
    INVOICE_RECOGNISED,
    BILL_RECOGNISED,
    CREDIT_NOTE,
    DEBIT_NOTE,
    MANUAL_OBLIGATION,
    STOCK_RECEIVED,
    STOCK_ISSUED,
    STOCK_RETURNED,
    STOCK_ADJUSTED,
    COMMISSION_EARNED,
    COMMISSION_PAID,
    COMMISSION_ADVANCED,
    FX_SETTLED,
    FX_TRANSFERRED,
    CATEGORY_CHANGED,
    CAPITAL_IN,
    DRAWINGS,
    LOAN_RECEIVED,
    LOAN_REPAID,
    ASSET_PURCHASED,
    /** Reviewed entry for something with no module yet, such as an accrual or simple depreciation. */
    MANUAL_JOURNAL(true),
    OPENING_BALANCE(true),
    /** A correction outside the normal reversal of the source record. */
    EXCEPTIONAL_CORRECTION(true);

    private final boolean approvalRequired;

    EventType() {
        this(false);
    }

    EventType(boolean approvalRequired) {
        this.approvalRequired = approvalRequired;
    }

    public boolean approvalRequired() {
        return approvalRequired;
    }
}
