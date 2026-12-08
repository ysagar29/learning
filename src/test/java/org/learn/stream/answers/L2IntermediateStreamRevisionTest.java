package org.learn.stream.answers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.learn.stream.answers.L2IntermediateStreamRevision.*;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.learn.stream.StreamItem;
import org.learn.stream.StreamItem.Gender;
import org.learn.stream.StreamItem.Status;

class L2IntermediateStreamRevisionTest {

    private static final List<String> WORDS =
            List.of("apple", "banana", "avocado", "kiwi", "apple", "orange", "mango", "banana");

    private static final StreamItem YASH = StreamItem.employee("Yash", "Engineering", 90000);
    private static final StreamItem MIRA_ENG = StreamItem.employee("Mira", "Engineering", 120000);
    private static final StreamItem NOAH = StreamItem.employee("Noah", "Sales", 75000);
    private static final StreamItem AVA = StreamItem.employee("Ava", "Sales", 95000);
    private static final StreamItem MIRA_OPS = StreamItem.employee("Mira", "Operations", 110000);
    private static final List<StreamItem> EMPLOYEES = List.of(YASH, MIRA_ENG, NOAH, AVA, MIRA_OPS);

    private static BigDecimal bd(String value) {
        return new BigDecimal(value);
    }

    @Test
    void sortWordsByLengthThenAlphabetically() {
        assertEquals(
                List.of("kiwi", "apple", "apple", "mango", "banana", "banana", "orange", "avocado"),
                L2IntermediateStreamRevision.sortWordsByLengthThenAlphabetically(WORDS));
    }

    @Test
    void countWordOccurrencesKeepsEncounterOrder() {
        Map<String, Long> expected = new LinkedHashMap<>();
        expected.put("apple", 2L);
        expected.put("banana", 2L);
        expected.put("avocado", 1L);
        expected.put("kiwi", 1L);
        expected.put("orange", 1L);
        expected.put("mango", 1L);
        Map<String, Long> actual = countWordOccurrences(WORDS);
        assertEquals(expected, actual);
        assertEquals(List.copyOf(expected.keySet()), List.copyOf(actual.keySet()));
    }

    @Test
    void findDuplicateWords() {
        assertEquals(List.of("apple", "banana"), L2IntermediateStreamRevision.findDuplicateWords(WORDS));
        assertEquals(List.of(), L2IntermediateStreamRevision.findDuplicateWords(List.of("a", "b")));
    }

    @Test
    void groupWordsByLength() {
        Map<Integer, List<String>> expected = new LinkedHashMap<>();
        expected.put(5, List.of("apple", "apple", "mango"));
        expected.put(6, List.of("banana", "orange", "banana"));
        expected.put(7, List.of("avocado"));
        expected.put(4, List.of("kiwi"));
        assertEquals(expected, L2IntermediateStreamRevision.groupWordsByLength(WORDS));
    }

    @Test
    void countWordsByLength() {
        assertEquals(Map.of(5, 3L, 6, 3L, 7, 1L, 4, 1L), L2IntermediateStreamRevision.countWordsByLength(WORDS));
    }

    @Test
    void findCharacterFrequency() {
        assertEquals(
                Map.of('a', 4L, 'p', 2L, 'l', 1L, 'e', 1L, 'b', 1L, 'n', 2L),
                L2IntermediateStreamRevision.findCharacterFrequency(List.of("apple", "banana")));
    }

    @Test
    void flattenNestedLists() {
        assertEquals(
                List.of(1, 2, 3, 4, 5, 6, 7, 8),
                L2IntermediateStreamRevision.flattenNestedLists(
                        List.of(List.of(1, 2, 3), List.of(4, 5), List.of(6, 7, 8))));
    }

    @Test
    void findEmployeesWithSalaryAboveIsStrict() {
        assertEquals(List.of(MIRA_ENG, AVA, MIRA_OPS), findEmployeesWithSalaryAbove(EMPLOYEES, 90000));
    }

    @Test
    void getEmployeeNames() {
        assertEquals(
                List.of("Yash", "Mira", "Noah", "Ava", "Mira"),
                L2IntermediateStreamRevision.getEmployeeNames(EMPLOYEES));
    }

    @Test
    void findHighestPaidEmployee() {
        assertEquals(MIRA_ENG, L2IntermediateStreamRevision.findHighestPaidEmployee(EMPLOYEES));
        assertNull(L2IntermediateStreamRevision.findHighestPaidEmployee(List.of()));
    }

    @Test
    void groupEmployeesByDepartment() {
        Map<String, List<StreamItem>> expected = new LinkedHashMap<>();
        expected.put("Engineering", List.of(YASH, MIRA_ENG));
        expected.put("Sales", List.of(NOAH, AVA));
        expected.put("Operations", List.of(MIRA_OPS));
        Map<String, List<StreamItem>> actual = L2IntermediateStreamRevision.groupEmployeesByDepartment(EMPLOYEES);
        assertEquals(expected, actual);
        assertEquals(List.of("Engineering", "Sales", "Operations"), List.copyOf(actual.keySet()));
    }

    @Test
    void averageSalaryByDepartment() {
        assertEquals(
                Map.of("Engineering", 105000.0, "Sales", 85000.0, "Operations", 110000.0),
                L2IntermediateStreamRevision.averageSalaryByDepartment(EMPLOYEES));
    }

    @Test
    void sortEmployeesBySalaryDescending() {
        assertEquals(
                List.of(MIRA_ENG, MIRA_OPS, AVA, YASH, NOAH),
                L2IntermediateStreamRevision.sortEmployeesBySalaryDescending(EMPLOYEES));
    }

    @Test
    void employeeMapByNameKeepsHighestSalaryForDuplicateNames() {
        Map<String, StreamItem> map = employeeMapByNameKeepingHighestSalary(EMPLOYEES);
        assertEquals(4, map.size());
        assertEquals(MIRA_ENG, map.get("Mira"));
        assertEquals(YASH, map.get("Yash"));
    }

    @Test
    void studentNamesByDepartment() {
        List<StreamItem> students = List.of(
                StreamItem.student("Yash", "Engineering", Gender.MALE),
                StreamItem.student("Mira", "Engineering", Gender.FEMALE),
                StreamItem.student("Noah", "Sales", Gender.MALE));
        assertEquals(
                Map.of("Engineering", List.of("Yash", "Mira"), "Sales", List.of("Noah")),
                L2IntermediateStreamRevision.studentNamesByDepartment(students));
    }

    private static List<StreamItem> transactions() {
        return List.of(
                StreamItem.transaction("TX1", "A1", bd("100"), Status.SUCCESS),
                StreamItem.transaction("TX2", "A1", bd("200"), Status.FAILED),
                StreamItem.transaction("TX3", "A2", bd("200"), Status.SUCCESS),
                StreamItem.transaction("TX4", "A2", bd("200"), Status.SUCCESS),
                StreamItem.transaction("TX5", "A3", bd("400"), Status.FAILED));
    }

    @Test
    void uniqueTransactionAmountsByAccount() {
        Map<String, Set<BigDecimal>> expected = Map.of(
                "A1", new LinkedHashSet<>(List.of(bd("100"), bd("200"))),
                "A2", Set.of(bd("200")),
                "A3", Set.of(bd("400")));
        assertEquals(expected, L2IntermediateStreamRevision.uniqueTransactionAmountsByAccount(transactions()));
    }

    @Test
    void countTransactionsBySuccessStatus() {
        assertEquals(Map.of(false, 2L, true, 3L), L2IntermediateStreamRevision.countTransactionsBySuccessStatus(transactions()));
    }

    @Test
    void countTransactionsBySuccessStatusHasBothKeysForEmptyInput() {
        assertEquals(Map.of(false, 0L, true, 0L), L2IntermediateStreamRevision.countTransactionsBySuccessStatus(List.of()));
    }
}
