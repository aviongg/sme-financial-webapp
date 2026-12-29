package com.app.sme_health_backend.financialcontracts;

import com.app.sme_health_backend.financialcontracts.posting.PostingMode;
import com.app.sme_health_backend.financialcontracts.posting.PostingReceipt;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import tools.jackson.databind.JsonNode;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import static org.assertj.core.api.Assertions.assertThat;

/** Works every expected total out again from the journals, so a mistyped fixture cannot become the standard. */
class ContractFixtureArithmeticTests {
    private static final JsonNode ACCOUNTS = ContractFixtures.load("accounts");

    @ParameterizedTest
    @ValueSource(strings = {"trading-pkr", "trading-illustrative-tax", "services", "missing-cost", "two-businesses"})
    void journalsProduceTheExpectedBalancesAndFigures(String fixture) {
        for (JsonNode business : ContractFixtures.load(fixture).get("businesses")) {
            Map<String, BigDecimal> balances = new TreeMap<>();
            Set<String> keys = new HashSet<>();
            for (JsonNode posting : business.get("postings")) {
                JsonNode event = posting.get("event"), source = event.get("source");
                assertThat(keys.add(event.get("type").asString() + source)).as("repeated event").isTrue();
                Map<String, BigDecimal> journal = balances(posting.get("journal"));
                assertThat(sum(journal.values())).as(posting.get("ref").asString()).isZero();
                assertThat(journal.getOrDefault("BANK", BigDecimal.ZERO)).isEqualByComparingTo(cashMovement(event));
                journal.forEach((account, amount) -> balances.merge(account, amount, BigDecimal::add));
            }
            balances.values().removeIf(amount -> amount.signum() == 0);
            assertThat(balances).as("trial balance").isEqualTo(balances(business.get("trialBalance")));
            assertThat(balances).as("every bill for stock was received").doesNotContainKey("GOODS_RECEIVED_CLEARING");
            assertFigures(business.get("snapshot").get("figures"), balances);
            assertAccountingEquation(business.get("snapshot").get("figures"));
        }
    }

    @Test
    void theBlueprintTotalsHold() {
        JsonNode trading = figures("trading-illustrative-tax");
        assertThat(total(trading, "CASH", "RECEIVABLES", "INVENTORY", "INPUT_TAX", "FIXED_ASSETS")).isEqualByComparingTo("1360400");
        assertThat(total(trading, "PAYABLES", "ACCRUED_LIABILITIES", "OUTPUT_TAX")).isEqualByComparingTo("282400");
        assertThat(total(trading, "PROFIT")).isEqualByComparingTo("78000");
        assertThat(total(figures("trading-pkr"), "PROFIT")).as("tax does not change profit").isEqualByComparingTo("78000");
        JsonNode services = figures("services");
        assertThat(total(services, "CASH")).isEqualByComparingTo("225000");
        assertThat(total(services, "RECEIVABLES")).isEqualByComparingTo("40000");
        assertThat(total(services, "EQUITY")).isEqualByComparingTo("260000");
    }

    @Test
    void marginsFollowFromTheFiguresAndAMissingCostGivesNone() {
        JsonNode trading = figures("trading-pkr");
        assertThat(metric("trading-pkr").get("value").asString()).isEqualTo(percent(trading, "GROSS_PROFIT"));
        JsonNode services = figures("services");
        assertThat(metric("services").get("value").asString()).isEqualTo(percent(services, "PROFIT"));
        assertThat(metric("missing-cost").get("value").isNull()).isTrue();
        assertThat(metric("missing-cost").get("state").asString()).isEqualTo("UNAVAILABLE");
        assertThat(figures("missing-cost").get("REVENUE").get("state").asString()).isEqualTo("VALID");
    }

    @Test
    void overdueBillsLeaveCashTodayUnlessRescheduled() {
        JsonNode fixture = ContractFixtures.load("overdue-bills"), expected = fixture.get("expected");
        LocalDate asOf = LocalDate.parse(fixture.get("asOf").asString());
        BigDecimal cash = amount(fixture.get("openingCash")), overdue = BigDecimal.ZERO, leftOut = BigDecimal.ZERO;
        Map<LocalDate, BigDecimal> moves = new TreeMap<>();
        for (JsonNode bill : fixture.get("payables")) {
            LocalDate due = LocalDate.parse((bill.get("rescheduledTo").isNull() ? bill.get("dueDate") : bill.get("rescheduledTo")).asString());
            if (due.isBefore(asOf)) {
                overdue = overdue.add(amount(bill.get("openAmount")));
                due = asOf;
            }
            moves.merge(due, amount(bill.get("openAmount")).negate(), BigDecimal::add);
        }
        for (JsonNode invoice : fixture.get("receivables")) {
            LocalDate due = LocalDate.parse(invoice.get("dueDate").asString());
            if (due.isBefore(asOf)) {
                leftOut = leftOut.add(amount(invoice.get("openAmount")));
            } else {
                moves.merge(due, amount(invoice.get("openAmount")), BigDecimal::add);
            }
        }
        assertThat(overdue).isEqualByComparingTo(amount(expected.get("overduePayables")));
        assertThat(leftOut).isEqualByComparingTo(amount(expected.get("overdueReceivablesLeftOut")));
        for (JsonNode day : expected.get("closingCash")) {
            cash = cash.add(moves.getOrDefault(LocalDate.parse(day.get("date").asString()), BigDecimal.ZERO));
            assertThat(cash).as(day.get("date").asString()).isEqualByComparingTo(amount(day));
        }
    }

    @Test
    void onlyTheUnscheduledBalanceIsAssumedPaidTodayAndTheRestCountsOnce() {
        JsonNode fixture = ContractFixtures.load("overdue-bill-part-scheduled"), expected = fixture.get("expected");
        JsonNode bill = fixture.get("payables").get(0);
        BigDecimal unpaid = amount(bill.get("originalAmount")).subtract(amount(bill.get("paidAmount"))), unscheduled = unpaid;
        Map<LocalDate, BigDecimal> moves = new TreeMap<>();
        for (JsonNode part : bill.get("scheduled")) {
            moves.merge(LocalDate.parse(part.get("date").asString()), amount(part).negate(), BigDecimal::add);
            unscheduled = unscheduled.subtract(amount(part));
        }
        moves.merge(LocalDate.parse(fixture.get("asOf").asString()), unscheduled.negate(), BigDecimal::add);
        assertThat(sum(moves.values()).negate()).as("counted once").isEqualByComparingTo(unpaid);
        assertThat(unscheduled).isEqualByComparingTo(amount(expected.get("overduePayables")));
        BigDecimal cash = amount(fixture.get("openingCash"));
        assertThat(cash).isEqualByComparingTo(amount(expected.get("recordedCash")));
        for (JsonNode day : expected.get("closingCash")) {
            cash = cash.add(moves.getOrDefault(LocalDate.parse(day.get("date").asString()), BigDecimal.ZERO));
            assertThat(cash).as(day.get("date").asString()).isEqualByComparingTo(amount(day));
        }
    }

    @Test
    void aReversalUsesTheOriginalDateOrTheFirstOpenDayAfterIt() {
        for (JsonNode example : ContractFixtures.load("reversal-dates").get("cases")) {
            LocalDate today = LocalDate.parse(example.get("today").asString());
            LocalDate date = LocalDate.parse(example.get("originalDate").asString());
            while (!date.isAfter(today) && !open(example.get("openPeriods"), date)) {
                date = date.plusDays(1);
            }
            JsonNode expected = example.get("expected");
            assertThat(expected.get("accepted").asBoolean()).as(example.get("case").asString()).isEqualTo(!date.isAfter(today));
            assertThat(expected.get("reversalDate").isNull() ? null : expected.get("reversalDate").asString())
                    .as(example.get("case").asString()).isEqualTo(date.isAfter(today) ? null : date.toString());
        }
    }

    private static boolean open(JsonNode periods, LocalDate date) {
        for (JsonNode period : periods) {
            if (!date.isBefore(LocalDate.parse(period.get("from").asString()))
                    && !date.isAfter(LocalDate.parse(period.get("to").asString()))) {
                return true;
            }
        }
        return false;
    }

    @Test
    void aManualJournalReachesAControlAccountOnlyAsAnOpeningOrAnExceptionalCorrection() {
        JsonNode fixture = ContractFixtures.load("manual-journals");
        Set<String> control = new HashSet<>();
        fixture.get("controlAccounts").forEach(account -> control.add(account.asString()));
        assertThat(control).allMatch(account -> ACCOUNTS.get("types").has(account));
        for (JsonNode example : fixture.get("cases")) {
            BigDecimal net = BigDecimal.ZERO;
            boolean touchesControl = false, known = true;
            for (JsonNode line : example.get("lines")) {
                BigDecimal value = amount(line.get("money"));
                net = net.add(line.get("side").asString().equals("DEBIT") ? value : value.negate());
                touchesControl |= control.contains(line.get("accountCode").asString());
                known &= ACCOUNTS.get("types").has(line.get("accountCode").asString());
            }
            String type = example.get("type").asString();
            String refusal = type.equals("CASH_SALE") ? "POSTS_BY_RULE"
                    : net.signum() != 0 ? "UNBALANCED"
                    : !known ? "ACCOUNT_NOT_AVAILABLE"
                    : touchesControl && type.equals("MANUAL_JOURNAL") ? "CONTROL_ACCOUNT"
                    : example.get("approval").isNull() ? "APPROVAL_REQUIRED"
                    : example.get("preparedBy").asString().equals("MANAGER") ? "NOT_PERMITTED"
                    : example.get("period").asString().equals("CLOSED") ? "PERIOD_CLOSED" : null;
            JsonNode expected = example.get("expected").get("refusal");
            assertThat(expected.isNull() ? null : expected.asString()).as(example.get("case").asString()).isEqualTo(refusal);
        }
    }

    @Test
    void shadowNeverCancelsAUserActionThatAuthoritativeWould() {
        List<String> statuses = Arrays.stream(PostingReceipt.Status.values()).map(Enum::name).toList();
        for (JsonNode example : ContractFixtures.load("posting-modes").get("cases")) {
            JsonNode modes = example.get("expected"), off = modes.get("OFF"), shadow = modes.get("SHADOW"), live = modes.get("AUTHORITATIVE");
            assertThat(modes.propertyNames()).containsExactlyInAnyOrderElementsOf(
                    Arrays.stream(PostingMode.values()).map(Enum::name).toList());
            assertThat(shadow.get("userAction")).as(example.get("case").asString()).isEqualTo(off.get("userAction"));
            for (JsonNode mode : List.of(off, shadow, live)) {
                if (!mode.get("receipt").isNull()) {
                    assertThat(statuses).containsAll(List.of(mode.get("receipt").asString().split(" and ")));
                }
            }
            if (live.get("userAction").asString().equals("ROLLED_BACK")) {
                assertThat(live.get("journalsAdded").asInt() + live.get("failuresRecorded").asInt()).isZero();
            }
        }
    }

    private static void assertFigures(JsonNode figures, Map<String, BigDecimal> balances) {
        Map<String, BigDecimal> expected = new TreeMap<>();
        ACCOUNTS.get("snapshotItems").properties().forEach(entry -> {
            BigDecimal balance = balances.getOrDefault(entry.getKey(), BigDecimal.ZERO);
            boolean debit = List.of("ASSET", "EXPENSE").contains(ACCOUNTS.get("types").get(entry.getKey()).asString());
            expected.merge(entry.getValue().asString(), debit ? balance : balance.negate(), BigDecimal::add);
        });
        expected.put("GROSS_PROFIT", expected.get("REVENUE").subtract(expected.get("COST_OF_SALES")));
        expected.put("PROFIT", expected.get("GROSS_PROFIT").subtract(expected.get("OPERATING_EXPENSES")));
        expected.put("EQUITY", balances.get("CAPITAL").negate().add(expected.get("PROFIT")));
        figures.properties().forEach(entry -> {
            if (!entry.getValue().get("amount").isNull()) {
                assertThat(amount(entry.getValue())).as(entry.getKey())
                        .isEqualByComparingTo(expected.getOrDefault(entry.getKey(), BigDecimal.ZERO));
            }
        });
    }

    private static void assertAccountingEquation(JsonNode figures) {
        List<String> assets = List.of("CASH", "RECEIVABLES", "SUPPLIER_ADVANCES", "INVENTORY", "INPUT_TAX", "FIXED_ASSETS");
        List<String> claims = List.of("PAYABLES", "ACCRUED_LIABILITIES", "CUSTOMER_ADVANCES", "OUTPUT_TAX", "LOANS", "EQUITY");
        List<String> all = new ArrayList<>(assets);
        all.addAll(claims);
        if (all.stream().noneMatch(item -> figures.get(item).get("amount").isNull())) {
            assertThat(total(figures, assets.toArray(String[]::new)))
                    .isEqualByComparingTo(total(figures, claims.toArray(String[]::new)));
        }
    }

    private static Map<String, BigDecimal> balances(JsonNode lines) {
        Map<String, BigDecimal> balances = new TreeMap<>();
        for (JsonNode line : lines) {
            assertThat(ACCOUNTS.get("types").has(line.get("account").asString())).isTrue();
            assertThat(line.has("debit")).as("one side only").isNotEqualTo(line.has("credit"));
            BigDecimal amount = new BigDecimal(line.get(line.has("debit") ? "debit" : "credit").asString());
            assertThat(amount).isPositive();
            balances.merge(line.get("account").asString(), line.has("debit") ? amount : amount.negate(), BigDecimal::add);
        }
        return balances;
    }

    private static BigDecimal cashMovement(JsonNode event) {
        BigDecimal cash = BigDecimal.ZERO;
        for (JsonNode component : event.get("components")) {
            switch (component.get("role").asString()) {
                case "CASH_IN" -> cash = cash.add(amount(component.get("money")));
                case "CASH_OUT" -> cash = cash.subtract(amount(component.get("money")));
                default -> { }
            }
        }
        return cash;
    }

    private static JsonNode figures(String fixture) {
        return ContractFixtures.load(fixture).get("businesses").get(0).get("snapshot").get("figures");
    }

    private static JsonNode metric(String fixture) {
        return ContractFixtures.load(fixture).get("businesses").get(0).get("metrics").get(0);
    }

    private static String percent(JsonNode figures, String numerator) {
        return total(figures, numerator).multiply(BigDecimal.valueOf(100))
                .divide(total(figures, "REVENUE"), 2, RoundingMode.HALF_UP).toPlainString();
    }

    private static BigDecimal total(JsonNode figures, String... items) {
        return sum(Arrays.stream(items).map(item -> amount(figures.get(item))).toList());
    }

    private static BigDecimal amount(JsonNode node) {
        return new BigDecimal(node.get("amount").asString());
    }

    private static BigDecimal sum(Iterable<BigDecimal> amounts) {
        BigDecimal total = BigDecimal.ZERO;
        for (BigDecimal amount : amounts) {
            total = total.add(amount);
        }
        return total;
    }
}
