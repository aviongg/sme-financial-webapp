package com.app.sme_health_backend.financialcontracts.read;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * One amount with its state.
 *
 * @param amount        null exactly when the state carries no value
 * @param reason        required for every state except VALID
 * @param affectedCount how many records cause the state, when that can be counted; nullable
 */
public record FinancialFigure(
        @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal amount,
        String currency,
        ResultState state,
        String reason,
        Integer affectedCount
) {
    public FinancialFigure {
        Objects.requireNonNull(currency, "currency must not be null");
        Objects.requireNonNull(state, "state must not be null");
        if (state.carriesValue() != (amount != null)) {
            throw new IllegalArgumentException(state + (amount == null ? " needs an amount" : " cannot carry an amount"));
        }
        if (state != ResultState.VALID && (reason == null || reason.isBlank())) {
            throw new IllegalArgumentException(state + " needs a reason");
        }
    }
}
