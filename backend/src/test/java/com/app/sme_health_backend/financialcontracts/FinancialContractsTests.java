package com.app.sme_health_backend.financialcontracts;

import com.app.sme_health_backend.financialcontracts.posting.AccountingEvent;
import com.app.sme_health_backend.financialcontracts.posting.ApprovalEvidence;
import com.app.sme_health_backend.financialcontracts.posting.EventComponent;
import com.app.sme_health_backend.financialcontracts.posting.EventType;
import com.app.sme_health_backend.financialcontracts.posting.JournalLine;
import com.app.sme_health_backend.financialcontracts.posting.PostingReceipt;
import com.app.sme_health_backend.financialcontracts.posting.SourceRef;
import com.app.sme_health_backend.financialcontracts.read.FinancialFigure;
import com.app.sme_health_backend.financialcontracts.read.FinancialSnapshot;
import com.app.sme_health_backend.financialcontracts.read.MetricResult;
import com.app.sme_health_backend.financialcontracts.read.ResultState;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import tools.jackson.databind.JsonNode;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

class FinancialContractsTests {
    private static final UUID PREPARER = new UUID(0, 1), APPROVER = new UUID(0, 2);
    private static final Instant NOW = Instant.parse("2026-11-30T08:00:00Z");
    private static final Money TEN = new Money(new BigDecimal("10.00"), "PKR");

    @ParameterizedTest
    @ValueSource(strings = {"trading-pkr", "trading-illustrative-tax", "services", "missing-cost", "two-businesses"})
    void everyFixtureSurvivesJsonBothWays(String fixture) {
        for (JsonNode business : ContractFixtures.load(fixture).get("businesses")) {
            for (JsonNode posting : business.get("postings")) {
                assertSameJson(posting.get("event"), AccountingEvent.class);
            }
            assertSameJson(business.get("snapshot"), FinancialSnapshot.class);
            for (JsonNode metric : business.get("metrics")) {
                assertSameJson(metric, MetricResult.class);
            }
        }
    }

    @Test
    void moneyIsAPlainStringAndNeverRoundsSilently() {
        assertThat(ContractFixtures.JSON.writeValueAsString(new Money(new BigDecimal("1E+3"), "PKR")))
                .isEqualTo("{\"amount\":\"1000\",\"currency\":\"PKR\"}");
        assertThatIllegalArgumentException().isThrownBy(() -> new Money(new BigDecimal("1.00001"), "PKR"));
        assertThatIllegalArgumentException().isThrownBy(() -> new Money(BigDecimal.ONE, "Rs"));
    }

    @Test
    void componentsAreNeverNegativeAndOnlyCashNamesAnAccount() {
        assertThatIllegalArgumentException().isThrownBy(() -> new EventComponent(
                EventComponent.Role.NET, new Money(new BigDecimal("-1"), "PKR"), null, null));
        assertThatIllegalArgumentException().isThrownBy(() -> new EventComponent(
                EventComponent.Role.CASH_IN, TEN, null, null));
        assertThatIllegalArgumentException().isThrownBy(() -> new EventComponent(
                EventComponent.Role.NET, TEN, UUID.randomUUID(), null));
    }

    @Test
    void onlyExceptionalEntriesNeedApproval() {
        ApprovalEvidence approval = approval(ApprovalEvidence.Kind.INDEPENDENT, APPROVER, "Checked");
        for (EventType type : EventType.values()) {
            boolean exceptional = List.of(EventType.MANUAL_JOURNAL, EventType.OPENING_BALANCE,
                    EventType.EXCEPTIONAL_CORRECTION).contains(type);
            assertThat(event(type, exceptional ? approval : null).type()).isEqualTo(type);
            assertThatIllegalArgumentException().isThrownBy(() -> event(type, exceptional ? null : approval));
        }
    }

    @Test
    void preparerAndApproverDifferExceptUnderTheReasonedSoleOwnerException() {
        assertThatIllegalArgumentException().isThrownBy(
                () -> approval(ApprovalEvidence.Kind.INDEPENDENT, PREPARER, "Checked"));
        assertThatIllegalArgumentException().isThrownBy(
                () -> approval(ApprovalEvidence.Kind.SOLE_OWNER_EXCEPTION, APPROVER, "Only owner"));
        assertThatIllegalArgumentException().isThrownBy(
                () -> approval(ApprovalEvidence.Kind.SOLE_OWNER_EXCEPTION, PREPARER, " "));
        assertThat(approval(ApprovalEvidence.Kind.SOLE_OWNER_EXCEPTION, PREPARER, "Only owner").reason())
                .isEqualTo("Only owner");
    }

    @Test
    void anAccountantMayChooseAccountsAndTheTypesRefuseWhatNeedsNoLedger() {
        Set<String> refusedByTheTypes = Set.of("UNBALANCED", "APPROVAL_REQUIRED", "POSTS_BY_RULE");
        for (JsonNode example : ContractFixtures.load("manual-journals").get("cases")) {
            EventType type = EventType.valueOf(example.get("type").asString());
            ApprovalEvidence approval = example.get("approval").isNull() ? null
                    : approval(ApprovalEvidence.Kind.INDEPENDENT, APPROVER, "Checked");
            List<JournalLine> lines = new ArrayList<>();
            for (JsonNode line : example.get("lines")) {
                assertSameJson(line, JournalLine.class);
                lines.add(ContractFixtures.JSON.treeToValue(line, JournalLine.class));
            }
            JsonNode expected = example.get("expected");
            assertThat(expected.get("accepted").asBoolean()).isEqualTo(expected.get("refusal").isNull());
            String name = example.get("case").asString();
            if (!expected.get("refusal").isNull() && refusedByTheTypes.contains(expected.get("refusal").asString())) {
                assertThatIllegalArgumentException().as(name).isThrownBy(() -> journal(type, lines, approval));
            } else {
                AccountingEvent event = journal(type, lines, approval);
                assertThat(event.lines()).as(name).hasSameSizeAs(lines);
                assertSameJson(ContractFixtures.JSON.valueToTree(event), AccountingEvent.class);
            }
        }
    }

    @Test
    void anEventHasFactsOrChosenAccountsButNeverBothOrNeither() {
        ApprovalEvidence approval = approval(ApprovalEvidence.Kind.INDEPENDENT, APPROVER, "Checked");
        List<JournalLine> lines = List.of(line(JournalLine.Side.DEBIT), line(JournalLine.Side.CREDIT));
        assertThatIllegalArgumentException().isThrownBy(() -> journal(EventType.MANUAL_JOURNAL, List.of(), approval));
        assertThatIllegalArgumentException().isThrownBy(() -> new AccountingEvent("1.0", EventType.MANUAL_JOURNAL,
                new SourceRef("TEST", new UUID(0, 9), null, 1), LocalDate.of(2026, 11, 30), NOW, null, null,
                List.of(new EventComponent(EventComponent.Role.NET, TEN, null, "ACCRUED_UTILITIES")), lines, null, null, approval, null));
    }

    private static JournalLine line(JournalLine.Side side) {
        return new JournalLine("UTILITIES", side, TEN, null, null, null);
    }

    private static AccountingEvent journal(EventType type, List<JournalLine> lines, ApprovalEvidence approval) {
        return new AccountingEvent("1.0", type, new SourceRef("TEST", new UUID(0, 9), null, 1),
                LocalDate.of(2026, 11, 30), NOW, null, null, null, lines, null, null, approval, null);
    }

    @Test
    void aReceiptNamesAJournalOnlyWhenOneExists() {
        assertThatIllegalArgumentException().isThrownBy(() -> new PostingReceipt(
                PostingReceipt.Status.SHADOW_FAILED, UUID.randomUUID(), 1L, LocalDate.of(2026, 11, 30), "1", 1L, "UNBALANCED"));
        assertThatIllegalArgumentException().isThrownBy(() -> new PostingReceipt(
                PostingReceipt.Status.SHADOW_FAILED, null, null, null, null, null, null));
        assertThatIllegalArgumentException().isThrownBy(() -> new PostingReceipt(
                PostingReceipt.Status.POSTED, UUID.randomUUID(), 1L, null, "1", 1L, null));
        assertThatIllegalArgumentException().isThrownBy(() -> new PostingReceipt(
                PostingReceipt.Status.NOT_POSTED, null, null, null, "1", null, null));
    }

    @Test
    void anUnknownFigureHasAReasonAndNoAmount() {
        for (ResultState state : ResultState.values()) {
            BigDecimal right = state.carriesValue() ? BigDecimal.TEN : null, wrong = state.carriesValue() ? null : BigDecimal.ZERO;
            assertThat(new FinancialFigure(right, "PKR", state, "WHY", null).state()).isEqualTo(state);
            assertThatIllegalArgumentException().isThrownBy(() -> new FinancialFigure(wrong, "PKR", state, "WHY", null));
            if (state != ResultState.VALID) {
                assertThatIllegalArgumentException().isThrownBy(() -> new FinancialFigure(right, "PKR", state, null, null));
            }
        }
    }

    @Test
    void aSnapshotMayNotLeaveAnItemOut() {
        assertThatIllegalArgumentException().isThrownBy(() -> new FinancialSnapshot("1.0", LocalDate.of(2026, 11, 1),
                LocalDate.of(2026, 11, 30), FinancialSnapshot.Basis.LEGACY_CALCULATION, null, Map.of(),
                Map.of(FinancialSnapshot.Item.REVENUE, new FinancialFigure(BigDecimal.TEN, "PKR", ResultState.VALID, null, null))));
    }

    private static <T> void assertSameJson(JsonNode expected, Class<T> type) {
        T value = ContractFixtures.JSON.treeToValue(expected, type);
        assertThat(ContractFixtures.JSON.readTree(ContractFixtures.JSON.writeValueAsString(value))).isEqualTo(expected);
    }

    private static AccountingEvent event(EventType type, ApprovalEvidence approval) {
        return new AccountingEvent("1.0", type, new SourceRef("TEST", new UUID(0, 9), null, 1),
                LocalDate.of(2026, 11, 30), NOW, null, null,
                List.of(new EventComponent(EventComponent.Role.NET, TEN, null, null)), null, null, null, approval, null);
    }

    private static ApprovalEvidence approval(ApprovalEvidence.Kind kind, UUID approver, String reason) {
        return new ApprovalEvidence(kind, PREPARER, approver, NOW, reason);
    }
}
