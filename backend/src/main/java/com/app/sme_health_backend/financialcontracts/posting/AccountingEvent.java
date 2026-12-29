package com.app.sme_health_backend.financialcontracts.posting;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * A finished business action, described for the ledger by the module that owns it.
 *
 * @param accountingDate the business date in Asia/Karachi
 * @param counterpartyId nullable
 * @param projectId      nullable
 * @param fx             nullable; present only when the original amount was not PKR
 * @param taxDecisionId  nullable; stays null while live tax is disabled
 * @param approval       required exactly when {@link EventType#approvalRequired()}
 * @param evidence       other records that support the event, such as the stock movements behind an invoice
 */
public record AccountingEvent(
        String schemaVersion,
        EventType type,
        SourceRef source,
        LocalDate accountingDate,
        Instant occurredAt,
        UUID counterpartyId,
        UUID projectId,
        List<EventComponent> components,
        FxDetail fx,
        UUID taxDecisionId,
        ApprovalEvidence approval,
        List<SourceRef> evidence
) {
    public static final String SCHEMA_VERSION = "1.0";

    public AccountingEvent {
        if (!SCHEMA_VERSION.equals(schemaVersion)) {
            throw new IllegalArgumentException("unsupported schemaVersion: " + schemaVersion);
        }
        Objects.requireNonNull(type, "type must not be null");
        Objects.requireNonNull(source, "source must not be null");
        Objects.requireNonNull(accountingDate, "accountingDate must not be null");
        Objects.requireNonNull(occurredAt, "occurredAt must not be null");
        components = components == null ? List.of() : List.copyOf(components);
        evidence = evidence == null ? List.of() : List.copyOf(evidence);
        if (components.isEmpty()) {
            throw new IllegalArgumentException("an event needs at least one component");
        }
        if (type.approvalRequired() != (approval != null)) {
            throw new IllegalArgumentException(type.approvalRequired()
                    ? type + " cannot post without approval"
                    : type + " posts by rule and takes no approval");
        }
    }
}
