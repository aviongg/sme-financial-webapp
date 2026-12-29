package com.app.sme_health_backend.financialcontracts.posting;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

/**
 * What the ledger did with an event.
 *
 * @param journalId      present for POSTED and ALREADY_POSTED only
 * @param entryNumber    present for POSTED and ALREADY_POSTED only
 * @param accountingDate the date the journal carries; present for POSTED and ALREADY_POSTED only
 * @param policyVersion  the posting rules used; present for POSTED and ALREADY_POSTED only
 * @param ledgerPosition the ledger's position after this journal; present for POSTED and ALREADY_POSTED only
 * @param failureCode    present for SHADOW_FAILED only
 */
public record PostingReceipt(
        Status status,
        UUID journalId,
        Long entryNumber,
        LocalDate accountingDate,
        String policyVersion,
        Long ledgerPosition,
        String failureCode
) {
    public enum Status {
        POSTED,
        /** The same event posted earlier. The receipt names that journal. */
        ALREADY_POSTED,
        /** SHADOW mode only: no journal remains, the failure is recorded, and the caller's action continues. */
        SHADOW_FAILED,
        /** The business is in OFF mode. */
        NOT_POSTED
    }

    public PostingReceipt {
        Objects.requireNonNull(status, "status must not be null");
        boolean journal = status == Status.POSTED || status == Status.ALREADY_POSTED;
        if (journal != (journalId != null && entryNumber != null && accountingDate != null && policyVersion != null && ledgerPosition != null)
                || !journal && (journalId != null || entryNumber != null || accountingDate != null || policyVersion != null || ledgerPosition != null)) {
            throw new IllegalArgumentException("journal details belong to POSTED and ALREADY_POSTED, and are all required there");
        }
        if ((status == Status.SHADOW_FAILED) != (failureCode != null)) {
            throw new IllegalArgumentException("failureCode belongs to SHADOW_FAILED, and is required there");
        }
    }
}
