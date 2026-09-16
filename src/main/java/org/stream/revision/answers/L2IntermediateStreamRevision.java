package org.stream.revision.answers;

import org.stream.revision.StreamItem;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

public class L2IntermediateStreamRevision {

    public static void main(String[] args) {
        List<String> words = List.of("apple", "banana", "avocado", "kiwi", "apple", "orange", "mango", "banana");
        List<String> characterWords = List.of("apple", "banana");
        List<List<Integer>> nestedNumbers = List.of(
                List.of(1, 2, 3), List.of(4, 5), List.of(6, 7, 8));
        List<StreamItem> employees = List.of(
                StreamItem.employee("Yash", "Engineering", 90000),
                StreamItem.employee("Mira", "Engineering", 120000),
                StreamItem.employee("Noah", "Sales", 75000),
                StreamItem.employee("Ava", "Sales", 95000),
                StreamItem.employee("Mira", "Operations", 110000));
        List<StreamItem> students = List.of(
                StreamItem.student("Yash", "Engineering", StreamItem.Gender.MALE),
                StreamItem.student("Mira", "Engineering", StreamItem.Gender.FEMALE),
                StreamItem.student("Noah", "Sales", StreamItem.Gender.MALE));
        List<StreamItem> transactions = List.of(
                StreamItem.transaction("TX1", "A1", new BigDecimal("100"), StreamItem.Status.SUCCESS),
                StreamItem.transaction("TX2", "A1", new BigDecimal("200"), StreamItem.Status.FAILED),
                StreamItem.transaction("TX3", "A2", new BigDecimal("200"), StreamItem.Status.SUCCESS),
                StreamItem.transaction("TX4", "A2", new BigDecimal("200"), StreamItem.Status.SUCCESS),
                StreamItem.transaction("TX5", "A3", new BigDecimal("400"), StreamItem.Status.FAILED));

        System.out.println("1. Sorted words: " + sortWordsByLengthThenAlphabetically(words));
        System.out.println("2. Word occurrences: " + countWordOccurrences(words));
        System.out.println("3. Duplicate words: " + findDuplicateWords(words));
        System.out.println("4. Words by length: " + groupWordsByLength(words));
        System.out.println("5. Word count by length: " + countWordsByLength(words));
        System.out.println("6. Character frequency: " + findCharacterFrequency(characterWords));
        System.out.println("7. Flattened numbers: " + flattenNestedLists(nestedNumbers));
        System.out.println("8. Employees above 90000: " + findEmployeesWithSalaryAbove(employees, 90000));
        System.out.println("9. Employee names: " + getEmployeeNames(employees));
        System.out.println("10. Highest-paid employee: " + findHighestPaidEmployee(employees));
        System.out.println("11. Employees by department: " + groupEmployeesByDepartment(employees));
        System.out.println("12. Average salary by department: " + averageSalaryByDepartment(employees));
        System.out.println("13. Employees by salary: " + sortEmployeesBySalaryDescending(employees));
        System.out.println("14. Employee map by name: " + employeeMapByNameKeepingHighestSalary(employees));
        System.out.println("15. Student names by department: " + studentNamesByDepartment(students));
        System.out.println("16. Unique amounts by account: " + uniqueTransactionAmountsByAccount(transactions));
        System.out.println("17. Success/failure count: " + countTransactionsBySuccessStatus(transactions));
    }

    // 1. Sort words by length, then alphabetically when lengths are equal.
    //
    // Input:    [apple, banana, avocado, kiwi, apple, orange, mango, banana]
    // Expected: [kiwi, apple, apple, mango, banana, banana, orange, avocado]
    public static List<String> sortWordsByLengthThenAlphabetically(List<String> words) {
        // Concepts: sorted() + Comparator.comparingInt() + thenComparing() + toList()
        return words.stream()
                .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))
                .toList();
    }

    // 2. Count occurrences of every word, preserving first-key encounter order.
    //
    // Input:    [apple, banana, avocado, kiwi, apple, orange, mango, banana]
    // Expected: {apple=2, banana=2, avocado=1, kiwi=1, orange=1, mango=1}
    public static Map<String, Long> countWordOccurrences(List<String> words) {
        // Concepts: groupingBy() + counting() + LinkedHashMap supplier
        return words.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()));
    }

    // 3. Return words that occur more than once.
    //
    // Input:    [apple, banana, avocado, kiwi, apple, orange, mango, banana]
    // Expected: [apple, banana]
    //
    // Hint: First create one count per word, then inspect those counts.
    public static List<String> findDuplicateWords(List<String> words) {
        // Concepts: frequency map + entrySet().stream() + filter() + map() + toList()
        return countWordOccurrences(words).entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .toList();
    }

    // 4. Group words by their length.
    //
    // Input:    [apple, banana, avocado, kiwi, apple, orange, mango, banana]
    // Expected: {5=[apple, apple, mango], 6=[banana, orange, banana], 7=[avocado], 4=[kiwi]}
    public static Map<Integer, List<String>> groupWordsByLength(List<String> words) {
        // Concepts: groupingBy() + toList() + LinkedHashMap supplier
        return words.stream()
                .collect(Collectors.groupingBy(
                        String::length,
                        LinkedHashMap::new,
                        Collectors.toList()));
    }

    // 5. Count words by their length.
    //
    // Input:    [apple, banana, avocado, kiwi, apple, orange, mango, banana]
    // Expected: {5=3, 6=3, 7=1, 4=1}
    public static Map<Integer, Long> countWordsByLength(List<String> words) {
        // Concepts: groupingBy() + counting() + LinkedHashMap supplier
        return words.stream()
                .collect(Collectors.groupingBy(
                        String::length,
                        LinkedHashMap::new,
                        Collectors.counting()));
    }

    // 6. Count every character across every word.
    //
    // Input:    [apple, banana]
    // Expected: {a=4, p=2, l=1, e=1, b=1, n=2}
    //
    // Hint: Each word must become a stream of characters before counting can begin.
    public static Map<Character, Long> findCharacterFrequency(List<String> words) {
        // Concepts: flatMap() + chars() + mapToObj() + groupingBy() + counting()
        return words.stream()
                .flatMap(word -> word.chars().mapToObj(character -> (char) character))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()));
    }

    // 7. Flatten nested number lists into one encounter-ordered list.
    //
    // Input:    [[1, 2, 3], [4, 5], [6, 7, 8]]
    // Expected: [1, 2, 3, 4, 5, 6, 7, 8]
    public static List<Integer> flattenNestedLists(List<List<Integer>> nestedNumbers) {
        // Concepts: flatMap() + toList()
        return nestedNumbers.stream()
                .flatMap(List::stream)
                .toList();
    }

    // 8. Return employees whose salary is strictly above the threshold.
    //
    // Input:    employees shown in main, threshold = 90000
    // Expected: [Mira/Engineering, Ava/Sales, Mira/Operations]
    public static List<StreamItem> findEmployeesWithSalaryAbove(List<StreamItem> employees, int threshold) {
        // Concepts: filter() + toList()
        return employees.stream()
                .filter(employee -> employee.salary() > threshold)
                .toList();
    }

    // 9. Extract employee names in input order.
    //
    // Input:    employees shown in main
    // Expected: [Yash, Mira, Noah, Ava, Mira]
    public static List<String> getEmployeeNames(List<StreamItem> employees) {
        // Concepts: map() + toList()
        return employees.stream()
                .map(StreamItem::name)
                .toList();
    }

    // 10. Find the highest-paid employee. Return null for an empty input.
    //
    // Input:    employees shown in main
    // Expected: StreamItem{name='Mira', department='Engineering', salary=120000}
    public static StreamItem findHighestPaidEmployee(List<StreamItem> employees) {
        // Concepts: max() + Comparator.comparingInt() + orElse()
        return employees.stream()
                .max(Comparator.comparingInt(StreamItem::salary))
                .orElse(null);
    }

    // 11. Group employees by department.
    //
    // Input:    employees shown in main
    // Expected: Engineering, Sales, and Operations groups in first-key encounter order
    public static Map<String, List<StreamItem>> groupEmployeesByDepartment(List<StreamItem> employees) {
        // Concepts: groupingBy() + toList() + LinkedHashMap supplier
        return employees.stream()
                .collect(Collectors.groupingBy(
                        StreamItem::department,
                        LinkedHashMap::new,
                        Collectors.toList()));
    }

    // 12. Calculate average salary for each department.
    //
    // Input:    employees shown in main
    // Expected: {Engineering=105000.0, Sales=85000.0, Operations=110000.0}
    public static Map<String, Double> averageSalaryByDepartment(List<StreamItem> employees) {
        // Concepts: groupingBy() + averagingInt() + LinkedHashMap supplier
        return employees.stream()
                .collect(Collectors.groupingBy(
                        StreamItem::department,
                        LinkedHashMap::new,
                        Collectors.averagingInt(StreamItem::salary)));
    }

    // 13. Sort employees by salary from highest to lowest.
    //
    // Input:    employees shown in main
    // Expected: Mira/Engineering, Mira/Operations, Ava/Sales, Yash/Engineering, Noah/Sales
    public static List<StreamItem> sortEmployeesBySalaryDescending(List<StreamItem> employees) {
        // Concepts: sorted() + Comparator.comparingInt() + reversed() + toList()
        return employees.stream()
                .sorted(Comparator.comparingInt(StreamItem::salary).reversed())
                .toList();
    }

    // 14. Map name to employee. If a name repeats, retain the higher salary.
    //
    // Input:    employees shown in main
    // Expected: Mira maps to Mira/Engineering with salary 120000
    //
    // Hint: Decide how duplicate map keys should be resolved before collecting.
    public static Map<String, StreamItem> employeeMapByNameKeepingHighestSalary(List<StreamItem> employees) {
        // Concepts: toMap() + identity() + BinaryOperator.maxBy() + LinkedHashMap supplier
        return employees.stream()
                .collect(Collectors.toMap(
                        StreamItem::name,
                        Function.identity(),
                        BinaryOperator.maxBy(Comparator.comparingInt(StreamItem::salary)),
                        LinkedHashMap::new));
    }

    // 15. Group only student names by department.
    //
    // Input:    students shown in main
    // Expected: {Engineering=[Yash, Mira], Sales=[Noah]}
    public static Map<String, List<String>> studentNamesByDepartment(List<StreamItem> students) {
        // Concepts: groupingBy() + mapping() + toList()
        return students.stream()
                .collect(Collectors.groupingBy(
                        StreamItem::department,
                        LinkedHashMap::new,
                        Collectors.mapping(StreamItem::name, Collectors.toList())));
    }

    // 16. Collect unique transaction amounts for each account.
    //
    // Input:    transactions shown in main
    // Expected: {A1=[100, 200], A2=[200], A3=[400]}
    //
    // Hint: Use a result collection that naturally rejects repeated amounts.
    public static Map<String, Set<BigDecimal>> uniqueTransactionAmountsByAccount(List<StreamItem> transactions) {
        // Concepts: groupingBy() + mapping() + toCollection(LinkedHashSet::new)
        return transactions.stream()
                .collect(Collectors.groupingBy(
                        StreamItem::department,
                        LinkedHashMap::new,
                        Collectors.mapping(
                                StreamItem::amount,
                                Collectors.toCollection(LinkedHashSet::new))));
    }

    // 17. Partition transactions into successful (true) and failed (false), then count each partition.
    //
    // Input:    transactions shown in main
    // Expected: {false=2, true=3}; map iteration order is not significant
    public static Map<Boolean, Long> countTransactionsBySuccessStatus(List<StreamItem> transactions) {
        // Concepts: partitioningBy() + counting()
        return transactions.stream()
                .collect(Collectors.partitioningBy(
                        transaction -> transaction.status() == StreamItem.Status.SUCCESS,
                        Collectors.counting()));
    }
}
