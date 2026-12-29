package com.app.sme_health_backend.financialcontracts.posting;

import com.app.sme_health_backend.financialcontracts.Money;

import java.util.Objects;
import java.util.UUID;

/**
 * One amount inside an event, described in business terms. It never names a ledger account, a debit or a credit.
 *
 * @param cashAccountId the cash or bank account, required for {@link Role#CASH_IN} and {@link Role#CASH_OUT} only
 * @param category      a business classification such as {@code RENT}, {@code STOCK} or {@code SALE}; nullable
 */
public record EventComponent(Role role, Money money, UUID cashAccountId, String category) {
    public enum Role {
        CASH_IN, CASH_OUT,
        /** Value before tax. */
        NET,
        TAX, FEE,
        /** Stock at the cost its own module calculated. */
        COST,
        /** Part of a receipt or payment that settles an open item. */
        APPLIED,
        /** Part of a receipt or payment with nothing to settle yet. */
        ADVANCE,
        PRINCIPAL, INTEREST, GAIN, LOSS
    }

    public EventComponent {
        Objects.requireNonNull(role, "role must not be null");
        Objects.requireNonNull(money, "money must not be null");
        if (money.amount().signum() < 0) {
            throw new IllegalArgumentException("a component is never negative; the event type gives the direction");
        }
        boolean cash = role == Role.CASH_IN || role == Role.CASH_OUT;
        if (cash != (cashAccountId != null)) {
            throw new IllegalArgumentException("cashAccountId belongs to CASH_IN and CASH_OUT, and only to them");
        }
    }
}
