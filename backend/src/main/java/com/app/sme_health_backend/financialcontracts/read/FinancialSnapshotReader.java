package com.app.sme_health_backend.financialcontracts.read;

import com.app.sme_health_backend.identity.dto.BusinessAccessContext;

import java.time.LocalDate;

/**
 * The one source of figures for statements and metrics. The first implementation wraps today's calculations; a later
 * one reads the ledger. Consumers do not change when it switches.
 */
public interface FinancialSnapshotReader {
    FinancialSnapshot snapshot(BusinessAccessContext context, LocalDate from, LocalDate to);
}
