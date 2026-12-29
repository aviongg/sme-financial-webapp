package com.app.sme_health_backend.financialcontracts.posting;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * Who prepared and who approved an entry that may not post automatically.
 *
 * <p>The approver is someone other than the preparer. A business whose owner is its only eligible approver may use
 * {@link Kind#SOLE_OWNER_EXCEPTION}, which needs a written reason and is always audited. The ledger, not the caller,
 * checks that the approver has permission and that the exception really applies.
 */
public record ApprovalEvidence(Kind kind, UUID preparedBy, UUID approvedBy, Instant approvedAt, String reason) {
    public enum Kind { INDEPENDENT, SOLE_OWNER_EXCEPTION }

    public ApprovalEvidence {
        Objects.requireNonNull(kind, "kind must not be null");
        Objects.requireNonNull(preparedBy, "preparedBy must not be null");
        Objects.requireNonNull(approvedBy, "approvedBy must not be null");
        Objects.requireNonNull(approvedAt, "approvedAt must not be null");
        if (reason == null || reason.isBlank()) {
            throw new IllegalArgumentException("an approved entry needs a reason");
        }
        if (kind == Kind.INDEPENDENT && preparedBy.equals(approvedBy)) {
            throw new IllegalArgumentException("the preparer cannot approve their own entry");
        }
        if (kind == Kind.SOLE_OWNER_EXCEPTION && !preparedBy.equals(approvedBy)) {
            throw new IllegalArgumentException("the sole-owner exception is only for approving one's own entry");
        }
    }
}
