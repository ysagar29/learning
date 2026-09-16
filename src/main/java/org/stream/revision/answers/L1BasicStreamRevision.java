package org.stream.revision.answers;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class L1BasicStreamRevision {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(5, 2, 8, 1, 10, 3, 8, 4);
        List<String> words = List.of("apple", "banana", "avocado", "kiwi", "mango");

        System.out.println("1. Even numbers: " + findEvenNumbers(numbers));
        System.out.println("2. Doubled numbers: " + multiplyByTwo(numbers));
        System.out.println("3. Sort ascending: " + sortAscending(numbers));
        System.out.println("4. Sort descending: " + sortDescending(numbers));
        System.out.println("5. Distinct numbers: " + removeDuplicates(numbers));
        System.out.println("6. Maximum: " + findMaximum(numbers));
        System.out.println("7. Minimum: " + findMinimum(numbers));
        System.out.println("8. Sum: " + calculateSum(numbers));
        System.out.println("9. Average: " + calculateAverage(numbers));
        System.out.println("10. Count above 5: " + countNumbersGreaterThan(numbers, 5));
        System.out.println("11. First above 5: " + findFirstNumberGreaterThan(numbers, 5));
        System.out.println("12. Any word contains 'man': " + containsWordWithText(words, "man"));
        System.out.println("13. All words longer than 3: " + areAllWordsLongerThan(words, 3));
        System.out.println("14. Joined words: " + joinWords(words, ", "));
    }

    // 1. Return all even numbers while preserving encounter order.
    //
    // Input:    [5, 2, 8, 1, 10, 3, 8, 4]
    // Expected: [2, 8, 10, 8, 4]
    public static List<Integer> findEvenNumbers(List<Integer> numbers) {
        // Concepts: filter() + toList()
        return numbers.stream()
                .filter(number -> number % 2 == 0)
                .toList();
    }

    // 2. Multiply every number by two.
    //
    // Input:    [5, 2, 8, 1, 10, 3, 8, 4]
    // Expected: [10, 4, 16, 2, 20, 6, 16, 8]
    public static List<Integer> multiplyByTwo(List<Integer> numbers) {
        // Concepts: map() + toList()
        return numbers.stream()
                .map(number -> number * 2)
                .toList();
    }

    // 3. Sort the numbers in ascending order.
    //
    // Input:    [5, 2, 8, 1, 10, 3, 8, 4]
    // Expected: [1, 2, 3, 4, 5, 8, 8, 10]
    public static List<Integer> sortAscending(List<Integer> numbers) {
        // Concepts: sorted() + toList()
        return numbers.stream()
                .sorted()
                .toList();
    }

    // 4. Sort the numbers in descending order.
    //
    // Input:    [5, 2, 8, 1, 10, 3, 8, 4]
    // Expected: [10, 8, 8, 5, 4, 3, 2, 1]
    public static List<Integer> sortDescending(List<Integer> numbers) {
        // Concepts: sorted() + Comparator.reverseOrder() + toList()
        return numbers.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
    }

    // 5. Remove duplicate numbers while retaining first-occurrence order.
    //
    // Input:    [5, 2, 8, 1, 10, 3, 8, 4]
    // Expected: [5, 2, 8, 1, 10, 3, 4]
    public static List<Integer> removeDuplicates(List<Integer> numbers) {
        // Concepts: distinct() + toList()
        return numbers.stream()
                .distinct()
                .toList();
    }

    // 6. Find the largest number. Return 0 for an empty input.
    //
    // Input:    [5, 2, 8, 1, 10, 3, 8, 4]
    // Expected: 10
    public static int findMaximum(List<Integer> numbers) {
        // Concepts: mapToInt() + max() + orElse()
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElse(0);
    }

    // 7. Find the smallest number. Return 0 for an empty input.
    //
    // Input:    [5, 2, 8, 1, 10, 3, 8, 4]
    // Expected: 1
    public static int findMinimum(List<Integer> numbers) {
        // Concepts: mapToInt() + min() + orElse()
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .min()
                .orElse(0);
    }

    // 8. Calculate the sum of all numbers.
    //
    // Input:    [5, 2, 8, 1, 10, 3, 8, 4]
    // Expected: 41
    public static int calculateSum(List<Integer> numbers) {
        // Concepts: mapToInt() + sum()
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    // 9. Calculate the average of all numbers. Return 0.0 for an empty input.
    //
    // Input:    [5, 2, 8, 1, 10, 3, 8, 4]
    // Expected: 5.125
    public static double calculateAverage(List<Integer> numbers) {
        // Concepts: mapToInt() + average() + orElse()
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }

    // 10. Count the numbers strictly greater than the supplied threshold.
    //
    // Input:    numbers = [5, 2, 8, 1, 10, 3, 8, 4], threshold = 5
    // Expected: 3
    public static long countNumbersGreaterThan(List<Integer> numbers, int threshold) {
        // Concepts: filter() + count()
        return numbers.stream()
                .filter(number -> number > threshold)
                .count();
    }

    // 11. Find the first number strictly greater than the supplied threshold.
    // Return 0 when no such number exists.
    //
    // Input:    numbers = [5, 2, 8, 1, 10, 3, 8, 4], threshold = 5
    // Expected: 8
    public static int findFirstNumberGreaterThan(List<Integer> numbers, int threshold) {
        // Concepts: filter() + findFirst() + orElse()
        return numbers.stream()
                .filter(number -> number > threshold)
                .findFirst()
                .orElse(0);
    }

    // 12. Check whether any word contains the supplied text.
    //
    // Input:    words = [apple, banana, avocado, kiwi, mango], text = "man"
    // Expected: true
    public static boolean containsWordWithText(List<String> words, String text) {
        // Concepts: anyMatch()
        return words.stream()
                .anyMatch(word -> word.contains(text));
    }

    // 13. Check whether every word is longer than the supplied length.
    //
    // Input:    words = [apple, banana, avocado, kiwi, mango], length = 3
    // Expected: true
    public static boolean areAllWordsLongerThan(List<String> words, int length) {
        // Concepts: allMatch()
        return words.stream()
                .allMatch(word -> word.length() > length);
    }

    // 14. Join the words with the supplied delimiter.
    //
    // Input:    words = [apple, banana, avocado, kiwi, mango], delimiter = ", "
    // Expected: "apple, banana, avocado, kiwi, mango"
    public static String joinWords(List<String> words, String delimiter) {
        // Concepts: Collectors.joining()
        return words.stream()
                .collect(Collectors.joining(delimiter));
    }
}
