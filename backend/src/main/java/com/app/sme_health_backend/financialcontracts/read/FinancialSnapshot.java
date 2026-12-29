package com.app.sme_health_backend.financialcontracts.read;

import java.time.LocalDate;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

/**
 * The figures every statement and metric starts from. {@code from} and {@code to} bound the period; balances are at the
 * end of {@code to}.
 *
 * @param basis          whether the figures come from the ledger or from the calculations that came before it
 * @param ledgerPosition present for {@link Basis#LEDGER} only, so two screens can show that they used the same data
 * @param policyVersions the version of each policy or calculation used
 * @param figures        one entry for every {@link Item}, so a missing figure is always stated
 */
public record FinancialSnapshot(
        String contractVersion,
        LocalDate from,
        LocalDate to,
        Basis basis,
        Long ledgerPosition,
        Map<String, String> policyVersions,
        Map<Item, FinancialFigure> figures
) {
    public static final String CONTRACT_VERSION = "1.0";

    public enum Basis { LEDGER, LEGACY_CALCULATION }

    public enum Item {
        REVENUE, COST_OF_SALES, GROSS_PROFIT, OPERATING_EXPENSES, FINANCE_COST, INCOME_TAX, PROFIT,
        CASH, RECEIVABLES, SUPPLIER_ADVANCES, INVENTORY, INPUT_TAX, FIXED_ASSETS,
        PAYABLES, ACCRUED_LIABILITIES, CUSTOMER_ADVANCES, OUTPUT_TAX, LOANS,
        /** Capital less drawings, plus all profit to date. */
        EQUITY
    }

    public FinancialSnapshot {
        if (!CONTRACT_VERSION.equals(contractVersion)) {
            throw new IllegalArgumentException("unsupported contractVersion: " + contractVersion);
        }
        Objects.requireNonNull(from, "from must not be null");
        Objects.requireNonNull(to, "to must not be null");
        Objects.requireNonNull(basis, "basis must not be null");
        if (to.isBefore(from)) {
            throw new IllegalArgumentException("to must not be before from");
        }
        if ((basis == Basis.LEDGER) != (ledgerPosition != null)) {
            throw new IllegalArgumentException("ledgerPosition belongs to the LEDGER basis, and is required there");
        }
        policyVersions = policyVersions == null ? Map.of() : Map.copyOf(policyVersions);
        if (figures == null || figures.size() != Item.values().length || figures.containsValue(null)) {
            throw new IllegalArgumentException("a snapshot states every item, using UNAVAILABLE where nothing is known");
        }
        figures = Collections.unmodifiableMap(new EnumMap<>(figures));
    }
}
