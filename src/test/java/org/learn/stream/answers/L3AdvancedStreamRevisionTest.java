package org.learn.stream.answers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.learn.stream.answers.L3AdvancedStreamRevision.*;

import java.math.BigDecimal;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.learn.stream.StreamItem;
import org.learn.stream.StreamItem.Gender;
import org.learn.stream.StreamItem.Status;

class L3AdvancedStreamRevisionTest {

    private static BigDecimal bd(String value) {
        return new BigDecimal(value);
    }

    private static final StreamItem TX1 = StreamItem.transaction("TX1", "A1", bd("100"), Status.SUCCESS);
    private static final StreamItem TX2 = StreamItem.transaction("TX2", "A1", bd("200"), Status.SUCCESS);
    private static final StreamItem TX3 = StreamItem.transaction("TX3", "A1", bd("50"), Status.FAILED);
    private static final StreamItem TX4 = StreamItem.transaction("TX4", "A2", bd("500"), Status.FAILED);
    private static final StreamItem TX5 = StreamItem.transaction("TX5", "A2", bd("300"), Status.SUCCESS);
    private static final StreamItem TX6 = StreamItem.transaction("TX6", "A2", bd("150"), Status.SUCCESS);
    private static final StreamItem TX9 = StreamItem.transaction("TX9", "A2", bd("350"), Status.SUCCESS);
    private static final StreamItem TX7 = StreamItem.transaction("TX7", "A3", bd("400"), Status.SUCCESS);
    private static final StreamItem TX8 = StreamItem.transaction("TX8", "A3", bd("250"), Status.FAILED);
    private static final List<StreamItem> TRANSACTIONS = List.of(TX1, TX2, TX3, TX4, TX5, TX6, TX9, TX7, TX8);

    private static final StreamItem YASH = StreamItem.employee("Yash", "Engineering", 90000);
    private static final StreamItem MIRA = StreamItem.employee("Mira", "Engineering", 120000);
    private static final StreamItem NOAH = StreamItem.employee("Noah", "Sales", 75000);
    private static final StreamItem AVA = StreamItem.employee("Ava", "Sales", 95000);
    private static final StreamItem LINA = StreamItem.employee("Lina", "Operations", 110000);
    private static final List<StreamItem> EMPLOYEES = List.of(YASH, MIRA, NOAH, AVA, LINA);

    @Test
    void isPalindrome() {
        assertTrue(L3AdvancedStreamRevision.isPalindrome("madam"));
        assertTrue(L3AdvancedStreamRevision.isPalindrome("noon"));
        assertTrue(L3AdvancedStreamRevision.isPalindrome(""));
        assertFalse(L3AdvancedStreamRevision.isPalindrome("hello"));
    }

    @Test
    void isPrime() {
        assertFalse(L3AdvancedStreamRevision.isPrime(10));
        assertFalse(L3AdvancedStreamRevision.isPrime(1));
        assertFalse(L3AdvancedStreamRevision.isPrime(0));
        assertFalse(L3AdvancedStreamRevision.isPrime(-7));
        assertTrue(L3AdvancedStreamRevision.isPrime(2));
        assertTrue(L3AdvancedStreamRevision.isPrime(3));
        assertTrue(L3AdvancedStreamRevision.isPrime(97));
        assertFalse(L3AdvancedStreamRevision.isPrime(49));
    }

    @Test
    void findFirstNonRepeatingCharacter() {
        assertEquals('w', L3AdvancedStreamRevision.findFirstNonRepeatingCharacter("swiss"));
        assertNull(L3AdvancedStreamRevision.findFirstNonRepeatingCharacter("aabb"));
        assertNull(L3AdvancedStreamRevision.findFirstNonRepeatingCharacter(""));
    }

    @Test
    void findSecondHighestDistinct() {
        assertEquals(15, L3AdvancedStreamRevision.findSecondHighestDistinct(List.of(10, 5, 20, 8, 20, 15)));
        assertNull(L3AdvancedStreamRevision.findSecondHighestDistinct(List.of(7, 7, 7)));
        assertNull(L3AdvancedStreamRevision.findSecondHighestDistinct(List.of()));
        assertEquals(1, L3AdvancedStreamRevision.findSecondHighestDistinct(List.of(1, 2)));
    }

    @Test
    void groupAnagrams() {
        assertEquals(
                List.of(List.of("eat", "tea", "ate"), List.of("tan", "nat"), List.of("bat")),
                L3AdvancedStreamRevision.groupAnagrams(List.of("eat", "tea", "tan", "ate", "nat", "bat")));
    }

    @Test
    void highestPaidEmployeeByDepartment() {
        assertEquals(
                Map.of("Engineering", MIRA, "Sales", AVA, "Operations", LINA),
                L3AdvancedStreamRevision.highestPaidEmployeeByDepartment(EMPLOYEES));
    }

    @Test
    void countStudentsByDepartmentAndGender() {
        List<StreamItem> students = List.of(
                StreamItem.student("Yash", "Engineering", Gender.MALE),
                StreamItem.student("Mira", "Engineering", Gender.FEMALE),
                StreamItem.student("Noah", "Sales", Gender.MALE),
                StreamItem.student("Ava", "Sales", Gender.FEMALE));
        assertEquals(
                Map.of("Engineering", Map.of(Gender.MALE, 1L, Gender.FEMALE, 1L),
                        "Sales", Map.of(Gender.MALE, 1L, Gender.FEMALE, 1L)),
                L3AdvancedStreamRevision.countStudentsByDepartmentAndGender(students));
    }

    @Test
    void totalSuccessfulAmountByAccount() {
        assertEquals(
                Map.of("A1", bd("300"), "A2", bd("800"), "A3", bd("400")),
                L3AdvancedStreamRevision.totalSuccessfulAmountByAccount(TRANSACTIONS));
    }

    @Test
    void highestTransactionByAccount() {
        assertEquals(
                Map.of("A1", TX2, "A2", TX4, "A3", TX7),
                L3AdvancedStreamRevision.highestTransactionByAccount(TRANSACTIONS));
    }

    @Test
    void accountWithMostSuccessfulTransactions() {
        assertEquals("A2", L3AdvancedStreamRevision.accountWithMostSuccessfulTransactions(TRANSACTIONS));
        assertNull(L3AdvancedStreamRevision.accountWithMostSuccessfulTransactions(List.of(TX3, TX4)));
    }

    @Test
    void accountWithHighestSuccessfulTotal() {
        assertEquals("A2", L3AdvancedStreamRevision.accountWithHighestSuccessfulTotal(TRANSACTIONS));
        assertNull(L3AdvancedStreamRevision.accountWithHighestSuccessfulTotal(List.of(TX3, TX4)));
    }

    @Test
    void averageTransactionAmountByAccountIsRoundedToTwoDecimals() {
        assertEquals(
                Map.of("A1", bd("116.67"), "A2", bd("325.00"), "A3", bd("325.00")),
                L3AdvancedStreamRevision.averageTransactionAmountByAccount(TRANSACTIONS));
    }

    @Test
    void transactionCountByAccountAndStatus() {
        assertEquals(
                Map.of("A1", Map.of(Status.SUCCESS, 2L, Status.FAILED, 1L),
                        "A2", Map.of(Status.FAILED, 1L, Status.SUCCESS, 3L),
                        "A3", Map.of(Status.SUCCESS, 1L, Status.FAILED, 1L)),
                L3AdvancedStreamRevision.transactionCountByAccountAndStatus(TRANSACTIONS));
    }

    @Test
    void highestTransactionWithoutOptionalMatchesPlainVersion() {
        assertEquals(
                Map.of("A1", TX2, "A2", TX4, "A3", TX7),
                L3AdvancedStreamRevision.highestTransactionByAccountWithoutOptional(TRANSACTIONS));
    }

    @Test
    void successfulTransactionIdsByAccount() {
        assertEquals(
                Map.of("A1", List.of("TX1", "TX2"),
                        "A2", List.of("TX5", "TX6", "TX9"),
                        "A3", List.of("TX7")),
                L3AdvancedStreamRevision.successfulTransactionIdsByAccount(TRANSACTIONS));
    }

    @Test
    void successfulTransactionIdsKeepsAccountsWithNoSuccess() {
        assertEquals(
                Map.of("A2", List.of()),
                L3AdvancedStreamRevision.successfulTransactionIdsByAccount(List.of(TX4)));
    }

    @Test
    void topTwoTransactionsByAccount() {
        assertEquals(
                Map.of("A1", List.of(TX2, TX1), "A2", List.of(TX4, TX9), "A3", List.of(TX7, TX8)),
                L3AdvancedStreamRevision.topTwoTransactionsByAccount(TRANSACTIONS));
    }

    @Test
    void summarizeSalariesByDepartment() {
        Map<String, IntSummaryStatistics> stats = L3AdvancedStreamRevision.summarizeSalariesByDepartment(EMPLOYEES);

        IntSummaryStatistics engineering = stats.get("Engineering");
        assertEquals(2, engineering.getCount());
        assertEquals(210000, engineering.getSum());
        assertEquals(90000, engineering.getMin());
        assertEquals(120000, engineering.getMax());
        assertEquals(105000.0, engineering.getAverage(), 1e-9);

        IntSummaryStatistics operations = stats.get("Operations");
        assertEquals(1, operations.getCount());
        assertEquals(110000, operations.getMin());
        assertEquals(110000, operations.getMax());
    }

    @Test
    void totalTransactionAmountUsingReduce() {
        assertEquals(bd("2300"), L3AdvancedStreamRevision.totalTransactionAmountUsingReduce(TRANSACTIONS));
        assertEquals(BigDecimal.ZERO, L3AdvancedStreamRevision.totalTransactionAmountUsingReduce(List.of()));
    }
}
