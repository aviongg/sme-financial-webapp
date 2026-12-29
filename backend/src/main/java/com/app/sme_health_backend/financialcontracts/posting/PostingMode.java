package com.app.sme_health_backend.financialcontracts.posting;

/** How far a business has moved to the ledger. Every business starts at {@link #OFF}. */
public enum PostingMode {
    /** Nothing posts. */
    OFF,
    /** Journals post beside today's calculations. A posting failure is recorded and the user's action still succeeds. */
    SHADOW,
    /** The ledger decides the figures. A posting failure cancels the user's whole action. */
    AUTHORITATIVE
}
