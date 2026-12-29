package com.app.sme_health_backend.financialcontracts.posting;

import com.app.sme_health_backend.identity.dto.BusinessAccessContext;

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
 * <p>A SHADOW failure must also be caught before it leaves any transactional method. Spring marks the whole transaction
 * for rollback when an exception crosses one, even if the caller catches it, and the user's action is then lost.
 *
 * <p>{@code contracts/fixtures/posting-modes.json} lists the cases every implementation must pass, through the
 * application's own transaction manager.
 */
public interface PostingPort {
    PostingReceipt post(BusinessAccessContext context, AccountingEvent event);

    /**
     * Posts the exact opposite of an earlier journal. Repeating the call returns ALREADY_POSTED.
     *
     * <p>The ledger chooses the date: the original accounting date if its period is open, otherwise the first open day
     * after it, never later than today. If there is none the posting fails; a period is never reopened silently. The
     * original journal stays unchanged, and the reversal keeps the reason and the time it was really made.
     * {@link PostingReceipt#accountingDate()} tells the user which date was used.
     */
    PostingReceipt reverse(BusinessAccessContext context, EventType originalType, SourceRef original, String reason);
}
