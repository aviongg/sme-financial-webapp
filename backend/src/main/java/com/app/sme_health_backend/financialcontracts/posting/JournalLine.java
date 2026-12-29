package com.app.sme_health_backend.financialcontracts.posting;

import com.app.sme_health_backend.financialcontracts.Money;

import java.util.Objects;
import java.util.UUID;

/**
 * One line of a journal whose accounts a person chose. Only events that need approval may carry these.
 *
 * @param accountCode    an active account in the business's own chart; the ledger checks that it may be used here
 * @param description    nullable
 * @param counterpartyId nullable
 * @param projectId      nullable
 */
public record JournalLine(String accountCode, Side side, Money money, String description, UUID counterpartyId,
                          UUID projectId) {
    public enum Side { DEBIT, CREDIT }

    public JournalLine {
        Objects.requireNonNull(side, "side must not be null");
        Objects.requireNonNull(money, "money must not be null");
        if (accountCode == null || accountCode.isBlank()) {
            throw new IllegalArgumentException("a journal line names its account");
        }
        if (money.amount().signum() <= 0) {
            throw new IllegalArgumentException("a journal line is above zero; the side gives the direction");
        }
        if (!"PKR".equals(money.currency())) {
            throw new IllegalArgumentException("the ledger is kept in PKR");
        }
    }
}
