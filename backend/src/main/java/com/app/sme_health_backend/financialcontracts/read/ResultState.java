package com.app.sme_health_backend.financialcontracts.read;

/** How far a figure can be trusted. */
public enum ResultState {
    /** Complete and reconciled. */
    VALID(true),
    /** Usable, but the period is open or some items are unclassified. */
    PROVISIONAL(true),
    /** The source changed after the calculation. */
    STALE(true),
    /** Two sources disagree beyond tolerance. */
    CONFLICTING(false),
    /** Too few periods. */
    INSUFFICIENT_HISTORY(false),
    /** A required input is missing. */
    UNAVAILABLE(false),
    /** Does not apply to this business. */
    NOT_APPLICABLE(false);

    private final boolean carriesValue;

    ResultState(boolean carriesValue) {
        this.carriesValue = carriesValue;
    }

    /** Whether one figure may be shown. When false the figure is null with a reason, never zero. */
    public boolean carriesValue() {
        return carriesValue;
    }
}
