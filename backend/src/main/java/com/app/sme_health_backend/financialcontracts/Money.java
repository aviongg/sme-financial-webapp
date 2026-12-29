package com.app.sme_health_backend.financialcontracts;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.util.Objects;

/** An amount in one currency. Written to JSON as a plain string, with at most four decimals. */
public record Money(@JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal amount, String currency) {
    public static final int MAX_SCALE = 4;

    public Money {
        Objects.requireNonNull(amount, "amount must not be null");
        Objects.requireNonNull(currency, "currency must not be null");
        amount = plain(amount);
        if (!currency.matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("currency must be a three-letter ISO code");
        }
    }

    /** Refuses hidden precision instead of rounding it, and removes exponent notation. */
    static BigDecimal plain(BigDecimal amount) {
        if (amount.scale() > MAX_SCALE) {
            throw new IllegalArgumentException("amount must have at most " + MAX_SCALE + " decimals");
        }
        return amount.scale() < 0 ? amount.setScale(0) : amount;
    }
}
