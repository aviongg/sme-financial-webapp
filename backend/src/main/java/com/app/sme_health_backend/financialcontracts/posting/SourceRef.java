package com.app.sme_health_backend.financialcontracts.posting;

import java.util.Objects;
import java.util.UUID;

/**
 * The record that caused an event. Together with the business and the event type it identifies one posting,
 * so sending the same event again never posts twice.
 */
public record SourceRef(String type, UUID id, UUID lineId, int revision) {
    public SourceRef {
        Objects.requireNonNull(type, "type must not be null");
        Objects.requireNonNull(id, "id must not be null");
        if (type.isBlank()) {
            throw new IllegalArgumentException("type must not be blank");
        }
        if (revision < 1) {
            throw new IllegalArgumentException("revision starts at 1");
        }
    }
}
