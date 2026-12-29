package com.app.sme_health_backend.financialcontracts.read;

import com.app.sme_health_backend.financialquery.dto.FinancialEvidenceReference;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

/**
 * One financial-health metric, with what an owner needs to trust it.
 *
 * @param formulaVersion a later version never overwrites an earlier result
 * @param value          null exactly when the state carries no value
 * @param accountingBasis accrual or cash
 * @param reason         required for every state except VALID
 */
public record MetricResult(
        String key,
        String formulaVersion,
        LocalDate from,
        LocalDate to,
        AccountingBasis accountingBasis,
        Unit unit,
        @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal value,
        ResultState state,
        String reason,
        List<FinancialEvidenceReference> evidence
) {
    public enum AccountingBasis { ACCRUAL, CASH }

    public enum Unit { PERCENT, RATIO, DAYS, MONTHS, PKR }

    public MetricResult {
        Objects.requireNonNull(key, "key must not be null");
        Objects.requireNonNull(formulaVersion, "formulaVersion must not be null");
        Objects.requireNonNull(from, "from must not be null");
        Objects.requireNonNull(to, "to must not be null");
        Objects.requireNonNull(accountingBasis, "accountingBasis must not be null");
        Objects.requireNonNull(unit, "unit must not be null");
        Objects.requireNonNull(state, "state must not be null");
        evidence = evidence == null ? List.of() : List.copyOf(evidence);
        if (state.carriesValue() != (value != null)) {
            throw new IllegalArgumentException(state + (value == null ? " needs a value" : " cannot carry a value"));
        }
        if (state != ResultState.VALID && (reason == null || reason.isBlank())) {
            throw new IllegalArgumentException(state + " needs a reason");
        }
    }
}
