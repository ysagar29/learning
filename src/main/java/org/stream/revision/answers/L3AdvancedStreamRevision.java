package org.stream.revision.answers;

import org.stream.revision.StreamItem;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class L3AdvancedStreamRevision {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(10, 5, 20, 8, 20, 15);
        List<String> anagramWords = List.of("eat", "tea", "tan", "ate", "nat", "bat");
        List<StreamItem> employees = List.of(
                StreamItem.employee("Yash", "Engineering", 90000),
                StreamItem.employee("Mira", "Engineering", 120000),
                StreamItem.employee("Noah", "Sales", 75000),
                StreamItem.employee("Ava", "Sales", 95000),
                StreamItem.employee("Lina", "Operations", 110000));
        List<StreamItem> students = List.of(
                StreamItem.student("Yash", "Engineering", StreamItem.Gender.MALE),
                StreamItem.student("Mira", "Engineering", StreamItem.Gender.FEMALE),
                StreamItem.student("Noah", "Sales", StreamItem.Gender.MALE),
                StreamItem.student("Ava", "Sales", StreamItem.Gender.FEMALE));
        List<StreamItem> transactions = List.of(
                StreamItem.transaction("TX1", "A1", new BigDecimal("100"), StreamItem.Status.SUCCESS),
                StreamItem.transaction("TX2", "A1", new BigDecimal("200"), StreamItem.Status.SUCCESS),
                StreamItem.transaction("TX3", "A1", new BigDecimal("50"), StreamItem.Status.FAILED),
                StreamItem.transaction("TX4", "A2", new BigDecimal("500"), StreamItem.Status.FAILED),
                StreamItem.transaction("TX5", "A2", new BigDecimal("300"), StreamItem.Status.SUCCESS),
                StreamItem.transaction("TX6", "A2", new BigDecimal("150"), StreamItem.Status.SUCCESS),
                StreamItem.transaction("TX9", "A2", new BigDecimal("350"), StreamItem.Status.SUCCESS),
                StreamItem.transaction("TX7", "A3", new BigDecimal("400"), StreamItem.Status.SUCCESS),
                StreamItem.transaction("TX8", "A3", new BigDecimal("250"), StreamItem.Status.FAILED));

        System.out.println("1. Is palindrome: " + isPalindrome("madam"));
        System.out.println("2. Is prime: " + isPrime(10));
        System.out.println("3. First non-repeating character: " + findFirstNonRepeatingCharacter("swiss"));
        System.out.println("4. Second highest distinct number: " + findSecondHighestDistinct(numbers));
        System.out.println("5. Grouped anagrams: " + groupAnagrams(anagramWords));
        System.out.println("6. Highest-paid by department: " + highestPaidEmployeeByDepartment(employees));
        System.out.println("7. Student counts by department and gender: " + countStudentsByDepartmentAndGender(students));
        System.out.println("8. Successful total by account: " + totalSuccessfulAmountByAccount(transactions));
        System.out.println("9. Highest transaction by account: " + highestTransactionByAccount(transactions));
        System.out.println("10. Account with most successful transactions: " + accountWithMostSuccessfulTransactions(transactions));
        System.out.println("11. Account with highest successful total: " + accountWithHighestSuccessfulTotal(transactions));
        System.out.println("12. Average amount by account: " + averageTransactionAmountByAccount(transactions));
        System.out.println("13. Transaction counts by account and status: " + transactionCountByAccountAndStatus(transactions));
        System.out.println("14. Highest transaction without Optional: " + highestTransactionByAccountWithoutOptional(transactions));
        System.out.println("15. Successful IDs by account: " + successfulTransactionIdsByAccount(transactions));
        System.out.println("16. Top two transactions by account: " + topTwoTransactionsByAccount(transactions));
        System.out.println("17. Salary summaries by department: " + summarizeSalariesByDepartment(employees));
        System.out.println("18. Total transaction amount: " + totalTransactionAmountUsingReduce(transactions));
    }

    // 1. Check whether a word reads the same forwards and backwards.
    //
    // Input:    "madam"
    // Expected: true
    public static boolean isPalindrome(String word) {
        // Concepts: IntStream.range() + allMatch()
        return IntStream.range(0, word.length() / 2)
                .allMatch(index -> word.charAt(index) == word.charAt(word.length() - index - 1));
    }

    // 2. Check whether a number is prime. Values less than 2 are not prime.
    //
    // Input:    10
    // Expected: false
    public static boolean isPrime(int number) {
        // Concepts: IntStream.rangeClosed() + noneMatch()
        return number > 1
                && IntStream.rangeClosed(2, (int) Math.sqrt(number))
                .noneMatch(divisor -> number % divisor == 0);
    }

    // 3. Find the first character whose total frequency is one.
    // Return null when no such character exists.
    //
    // Input:    "swiss"
    // Expected: 'w'
    //
    // Hint 1: Count the characters before choosing one.
    // Hint 2: The map used for counting must remember encounter order.
    public static Character findFirstNonRepeatingCharacter(String text) {
        // Concepts: chars() + mapToObj() + groupingBy() + counting() + LinkedHashMap + findFirst()
        return text.chars()
                .mapToObj(character -> (char) character)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }

    // 4. Find the second-highest distinct number. Return null if fewer than two distinct values exist.
    //
    // Input:    [10, 5, 20, 8, 20, 15]
    // Expected: 15
    //
    // Hint 1: Sorting all distinct values works, but consider whether full sorting is necessary.
    // Hint 2: Keep only the best two distinct values seen so far.
    // Time: O(n) after distinctness; Space: O(n) because distinct() tracks seen values.
    public static Integer findSecondHighestDistinct(List<Integer> numbers) {
        PriorityQueue<Integer> twoLargestNumbers = new PriorityQueue<Integer>();

        numbers.stream()
                .distinct()
                .forEach(number -> {
                    twoLargestNumbers.offer(number);
                    if (twoLargestNumbers.size() > 2) {
                        twoLargestNumbers.poll();
                    }
                });

        // Concepts: distinct() + forEach() + bounded PriorityQueue
        return twoLargestNumbers.size() == 2 ? twoLargestNumbers.peek() : null;
    }

    // 5. Group words that are anagrams of one another.
    //
    // Input:    [eat, tea, tan, ate, nat, bat]
    // Expected: [[eat, tea, ate], [tan, nat], [bat]]
    //
    // Hint 1: Anagrams need the same stable grouping key.
    // Hint 2: Derive that key from the characters of each word, not from the original word itself.
    public static List<List<String>> groupAnagrams(List<String> words) {
        // Concepts: groupingBy() + canonical sorted-character key + values() + toList()
        return words.stream()
                .collect(Collectors.groupingBy(
                        word -> {
                            char[] characters = word.toCharArray();
                            Arrays.sort(characters);
                            return new String(characters);
                        },
                        LinkedHashMap::new,
                        Collectors.toList()))
                .values().stream()
                .toList();
    }

    // 6. Find the highest-paid employee in every department.
    //
    // Input:    employees shown in main
    // Expected: Engineering=Mira, Sales=Ava, Operations=Lina
    //
    // Hint: A map collector must decide how to resolve multiple employees with the same department key.
    public static Map<String, StreamItem> highestPaidEmployeeByDepartment(List<StreamItem> employees) {
        // Concepts: toMap() + identity() + BinaryOperator.maxBy() + LinkedHashMap supplier
        return employees.stream()
                .collect(Collectors.toMap(
                        StreamItem::department,
                        Function.identity(),
                        BinaryOperator.maxBy(Comparator.comparingInt(StreamItem::salary)),
                        LinkedHashMap::new));
    }

    // 7. Count students by department, then by gender.
    //
    // Input:    students shown in main
    // Expected: {Engineering={MALE=1, FEMALE=1}, Sales={MALE=1, FEMALE=1}}
    //
    // Hint 1: The required result is a map inside another map.
    // Hint 2: Decide the outer classification before the inner classification.
    public static Map<String, Map<StreamItem.Gender, Long>> countStudentsByDepartmentAndGender(List<StreamItem> students) {
        // Concepts: nested groupingBy() + counting() + LinkedHashMap suppliers
        return students.stream()
                .collect(Collectors.groupingBy(
                        StreamItem::department,
                        LinkedHashMap::new,
                        Collectors.groupingBy(
                                StreamItem::gender,
                                LinkedHashMap::new,
                                Collectors.counting())));
    }

    // 8. Sum only successful transaction amounts for each account.
    //
    // Input:    transactions shown in main
    // Expected: {A1=300, A2=800, A3=400}
    //
    // Hint 1: Exclude failed transactions before building the result map.
    // Hint 2: Repeated account keys require a monetary merge rule.
    public static Map<String, BigDecimal> totalSuccessfulAmountByAccount(List<StreamItem> transactions) {
        // Concepts: filter() + toMap() + BigDecimal::add + LinkedHashMap supplier
        return transactions.stream()
                .filter(transaction -> transaction.status() == StreamItem.Status.SUCCESS)
                .collect(Collectors.toMap(
                        StreamItem::department,
                        StreamItem::amount,
                        BigDecimal::add,
                        LinkedHashMap::new));
    }

    // 9. Find the highest-value transaction for each account.
    //
    // Input:    transactions shown in main
    // Expected: A1=TX2, A2=TX4, A3=TX7
    //
    // Hint: Repeated account keys must retain the transaction with the larger amount.
    public static Map<String, StreamItem> highestTransactionByAccount(List<StreamItem> transactions) {
        // Concepts: toMap() + BinaryOperator.maxBy() + Comparator.comparing()
        return transactions.stream()
                .collect(Collectors.toMap(
                        StreamItem::department,
                        Function.identity(),
                        BinaryOperator.maxBy(Comparator.comparing(StreamItem::amount)),
                        LinkedHashMap::new));
    }

    // 10. Find the account with the largest number of successful transactions.
    // Return null for an input with no successful transactions.
    //
    // Input:    transactions shown in main
    // Expected: "A2"
    //
    // Hint 1: Produce one count per account first.
    // Hint 2: Then stream the map entries to select the winning key.
    public static String accountWithMostSuccessfulTransactions(List<StreamItem> transactions) {
        // Concepts: filter() + groupingBy() + counting() + entrySet().stream() + max()
        return transactions.stream()
                .filter(transaction -> transaction.status() == StreamItem.Status.SUCCESS)
                .collect(Collectors.groupingBy(
                        StreamItem::department,
                        LinkedHashMap::new,
                        Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    // 11. Find the account with the greatest total of successful transaction amounts.
    // Return null for an input with no successful transactions.
    //
    // Input:    transactions shown in main
    // Expected: "A2"
    //
    // Hint 1: Aggregate successful amounts by account.
    // Hint 2: The required answer is the key belonging to the largest aggregate.
    public static String accountWithHighestSuccessfulTotal(List<StreamItem> transactions) {
        // Concepts: toMap() aggregation + entrySet().stream() + max()
        return totalSuccessfulAmountByAccount(transactions).entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    // 12. Calculate the exact, two-decimal average transaction amount per account.
    //
    // Input:    transactions shown in main
    // Expected: {A1=116.67, A2=325.00, A3=325.00}
    //
    // Hint 1: Every group needs both a total and a count.
    // Hint 2: Choose a collector that can combine the total and count of a group.
    public static Map<String, BigDecimal> averageTransactionAmountByAccount(List<StreamItem> transactions) {
        // Concepts: groupingBy() + teeing() + mapping() + reducing() + counting()
        return transactions.stream()
                .collect(Collectors.groupingBy(
                        StreamItem::department,
                        LinkedHashMap::new,
                        Collectors.teeing(
                                Collectors.mapping(
                                        StreamItem::amount,
                                        Collectors.reducing(BigDecimal.ZERO, BigDecimal::add)),
                                Collectors.counting(),
                                (total, count) -> total.divide(
                                        BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP))));
    }

    // 13. Count transactions by account and then by status.
    //
    // Input:    transactions shown in main
    // Expected: A1={SUCCESS=2, FAILED=1}, A2={FAILED=1, SUCCESS=3}, A3={SUCCESS=1, FAILED=1}
    //
    // Hint: The result shape tells you that two classifications are needed before the terminal count.
    public static Map<String, Map<StreamItem.Status, Long>> transactionCountByAccountAndStatus(
            List<StreamItem> transactions) {
        // Concepts: nested groupingBy() + counting() + LinkedHashMap suppliers
        return transactions.stream()
                .collect(Collectors.groupingBy(
                        StreamItem::department,
                        LinkedHashMap::new,
                        Collectors.groupingBy(
                                StreamItem::status,
                                LinkedHashMap::new,
                                Collectors.counting())));
    }

    // 14. Find the highest transaction for each account without leaving Optional values in the result map.
    //
    // Input:    transactions shown in main
    // Expected: A1=TX2, A2=TX4, A3=TX7
    //
    // Hint 1: A group-level maximum naturally produces an Optional.
    // Hint 2: Adapt that downstream result immediately after collection.
    public static Map<String, StreamItem> highestTransactionByAccountWithoutOptional(
            List<StreamItem> transactions) {
        // Concepts: groupingBy() + maxBy() + collectingAndThen()
        return transactions.stream()
                .collect(Collectors.groupingBy(
                        StreamItem::department,
                        LinkedHashMap::new,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparing(StreamItem::amount)),
                                optionalTransaction -> optionalTransaction.orElse(null))));
    }

    // 15. Group successful transaction IDs by account, retaining accounts with an empty ID list when applicable.
    //
    // Input:    transactions shown in main
    // Expected: {A1=[TX1, TX2], A2=[TX5, TX6, TX9], A3=[TX7]}
    //
    // Hint 1: The account groups must remain present even if a group has no successful transaction.
    // Hint 2: Filter the values inside each group, not the account keys.
    public static Map<String, List<String>> successfulTransactionIdsByAccount(List<StreamItem> transactions) {
        // Concepts: groupingBy() + filtering() + mapping() + toList()
        return transactions.stream()
                .collect(Collectors.groupingBy(
                        StreamItem::department,
                        LinkedHashMap::new,
                        Collectors.filtering(
                                transaction -> transaction.status() == StreamItem.Status.SUCCESS,
                                Collectors.mapping(StreamItem::id, Collectors.toList()))));
    }

    // 16. Return the two highest-value transactions for every account.
    //
    // Input:    transactions shown in main
    // Expected: A1=[TX2, TX1], A2=[TX4, TX9], A3=[TX7, TX8]
    //
    // Hint 1: The limit applies independently to each account, not to the entire input.
    // Hint 2: Form the account groups before sorting and limiting each group's transactions.
    // Time: O(n log n) in the worst case; Space: O(n).
    public static Map<String, List<StreamItem>> topTwoTransactionsByAccount(List<StreamItem> transactions) {
        Map<String, List<StreamItem>> transactionsByAccount = transactions.stream()
                .collect(Collectors.groupingBy(
                        StreamItem::department,
                        LinkedHashMap::new,
                        Collectors.toList()));

        // Concepts: groupingBy() + sorted() + limit() + toMap()
        return transactionsByAccount.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().stream()
                                .sorted(Comparator.comparing(StreamItem::amount).reversed())
                                .limit(2)
                                .toList(),
                        (first, second) -> first,
                        LinkedHashMap::new));
    }

    // 17. Produce count, sum, minimum, maximum, and average salary for every department.
    //
    // Input:    employees shown in main
    // Expected: Engineering=count 2/sum 210000/min 90000/max 120000/average 105000.0
    //
    // Hint: Use the collector that returns an IntSummaryStatistics object.
    public static Map<String, IntSummaryStatistics> summarizeSalariesByDepartment(List<StreamItem> employees) {
        // Concepts: groupingBy() + summarizingInt()
        return employees.stream()
                .collect(Collectors.groupingBy(
                        StreamItem::department,
                        LinkedHashMap::new,
                        Collectors.summarizingInt(StreamItem::salary)));
    }

    // 18. Calculate the total transaction amount with the Stream reduce terminal operation.
    // Return BigDecimal.ZERO for an empty input.
    //
    // Input:    transactions shown in main
    // Expected: 2300
    //
    // Hint 1: Convert each transaction to its amount.
    // Hint 2: Choose an identity that makes an empty stream safe.
    public static BigDecimal totalTransactionAmountUsingReduce(List<StreamItem> transactions) {
        // Concepts: map() + reduce()
        return transactions.stream()
                .map(StreamItem::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

}
