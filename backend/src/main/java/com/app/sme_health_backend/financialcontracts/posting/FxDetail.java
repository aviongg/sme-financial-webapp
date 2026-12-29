package com.app.sme_health_backend.financialcontracts.posting;

import com.app.sme_health_backend.financialcontracts.Money;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.util.Objects;

/** The original foreign amount and the rate that turned it into PKR. */
public record FxDetail(
        Money original,
        @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal rateToPkr,
        String rateSource
) {
    public FxDetail {
        Objects.requireNonNull(original, "original must not be null");
        Objects.requireNonNull(rateToPkr, "rateToPkr must not be null");
        Objects.requireNonNull(rateSource, "rateSource must not be null");
        if (rateToPkr.signum() <= 0) {
            throw new IllegalArgumentException("rateToPkr must be positive");
        }
    }
}
