package com.app.sme_health_backend.forecast.service;

import java.time.LocalDate;

/**
 * When the cash forecast assumes an overdue supplier bill is paid. This is a planning assumption, not a posting
 * rule, and it is the only place to change it.
 *
 * <p>Working rule: overdue bills are paid immediately, on the evaluation date. A bill with a payment plan follows
 * the plan instead, so only plan dates that have already passed count as overdue.
 */
final class OverdueBillPolicy {

    static final int ASSUMED_PAYMENT_DELAY_DAYS = 0;

    private OverdueBillPolicy() {
    }

    static LocalDate assumedPaymentDate(LocalDate asOfDate) {
        return asOfDate.plusDays(ASSUMED_PAYMENT_DELAY_DAYS);
    }
}
