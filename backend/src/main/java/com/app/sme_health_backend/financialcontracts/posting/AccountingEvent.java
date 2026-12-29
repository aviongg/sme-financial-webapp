package com.app.sme_health_backend.financialcontracts.posting;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * A finished business action, described for the ledger by the module that owns it.
 *
 * <p>An automatic event states business facts in {@code components}, and the ledger's rules choose the accounts. An
 * event that needs approval may carry {@code lines} instead, where a person chose the accounts. It has one or the other.
 * An approval covers exactly these contents: a change makes a new source revision, which needs a new approval.
 *
 * @param accountingDate the business date in Asia/Karachi
 * @param counterpartyId nullable
 * @param projectId      nullable
 * @param lines          a balanced journal with chosen accounts; only when {@link EventType#approvalRequired()}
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
        List<JournalLine> lines,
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
        lines = lines == null ? List.of() : List.copyOf(lines);
        evidence = evidence == null ? List.of() : List.copyOf(evidence);
        if (components.isEmpty() == lines.isEmpty()) {
            throw new IllegalArgumentException("an event has components or journal lines, and never both");
        }
        if (!lines.isEmpty() && !type.approvalRequired()) {
            throw new IllegalArgumentException(type + " posts by rule, so its accounts cannot be chosen");
        }
        if (!lines.isEmpty() && total(lines, JournalLine.Side.DEBIT).compareTo(total(lines, JournalLine.Side.CREDIT)) != 0) {
            throw new IllegalArgumentException("journal lines do not balance");
        }
        if (type.approvalRequired() != (approval != null)) {
            throw new IllegalArgumentException(type.approvalRequired()
                    ? type + " cannot post without approval"
                    : type + " posts by rule and takes no approval");
        }
    }

    private static BigDecimal total(List<JournalLine> lines, JournalLine.Side side) {
        return lines.stream().filter(line -> line.side() == side).map(line -> line.money().amount())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
