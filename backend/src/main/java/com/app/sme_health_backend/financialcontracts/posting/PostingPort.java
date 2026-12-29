package com.app.sme_health_backend.financialcontracts.posting;

import com.app.sme_health_backend.identity.dto.BusinessAccessContext;

import java.time.LocalDate;

/**
 * The only way to write to the ledger. A module calls it inside the database transaction of its own action.
 *
 * <p><strong>Failure boundary.</strong> The balance check is a deferred database constraint, so left alone it would
 * run at commit, after any savepoint is gone, and cancel the user's action even in SHADOW mode. An implementation must
 * therefore force the check before it returns:
 * <ol>
 *   <li>flush the caller's own pending changes, so their errors are never mistaken for a posting failure;</li>
 *   <li>in SHADOW mode, open a savepoint;</li>
 *   <li>write the journal, then run the ledger's constraints immediately and set them back to deferred;</li>
 *   <li>in SHADOW mode, on failure roll back to the savepoint, record the failure and return SHADOW_FAILED;</li>
 *   <li>in AUTHORITATIVE mode, let the failure propagate so the whole action is cancelled.</li>
 * </ol>
 * {@code contracts/fixtures/posting-modes.json} lists the cases every implementation must pass.
 */
public interface PostingPort {
    PostingReceipt post(BusinessAccessContext context, AccountingEvent event);

    /** Posts the exact opposite of an earlier journal. Repeating the call returns ALREADY_POSTED. */
    PostingReceipt reverse(BusinessAccessContext context, EventType originalType, SourceRef original,
                           LocalDate reversalDate, String reason);
}
