package org.learn.stream.answers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.learn.stream.answers.L1BasicStreamRevision.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class L1BasicStreamRevisionTest {

    private static final List<Integer> NUMBERS = List.of(5, 2, 8, 1, 10, 3, 8, 4);
    private static final List<String> WORDS = List.of("apple", "banana", "avocado", "kiwi", "mango");

    @Test
    void findEvenNumbers() {
        assertEquals(List.of(2, 8, 10, 8, 4), L1BasicStreamRevision.findEvenNumbers(NUMBERS));
    }

    @Test
    void multiplyByTwo() {
        assertEquals(List.of(10, 4, 16, 2, 20, 6, 16, 8), L1BasicStreamRevision.multiplyByTwo(NUMBERS));
    }

    @Test
    void sortAscending() {
        assertEquals(List.of(1, 2, 3, 4, 5, 8, 8, 10), L1BasicStreamRevision.sortAscending(NUMBERS));
    }

    @Test
    void sortDescending() {
        assertEquals(List.of(10, 8, 8, 5, 4, 3, 2, 1), L1BasicStreamRevision.sortDescending(NUMBERS));
    }

    @Test
    void removeDuplicatesKeepsFirstOccurrenceOrder() {
        assertEquals(List.of(5, 2, 8, 1, 10, 3, 4), L1BasicStreamRevision.removeDuplicates(NUMBERS));
    }

    @Test
    void maximumAndMinimum() {
        assertEquals(10, findMaximum(NUMBERS));
        assertEquals(1, findMinimum(NUMBERS));
    }

    @Test
    void maximumAndMinimumOfEmptyInputAreZero() {
        assertEquals(0, findMaximum(List.of()));
        assertEquals(0, findMinimum(List.of()));
    }

    @Test
    void sumAndAverage() {
        assertEquals(41, calculateSum(NUMBERS));
        assertEquals(5.125, calculateAverage(NUMBERS), 1e-9);
    }

    @Test
    void sumAndAverageOfEmptyInput() {
        assertEquals(0, calculateSum(List.of()));
        assertEquals(0.0, calculateAverage(List.of()), 1e-9);
    }

    @Test
    void countAndFindGreaterThan() {
        assertEquals(3, countNumbersGreaterThan(NUMBERS, 5));
        assertEquals(8, findFirstNumberGreaterThan(NUMBERS, 5));
    }

    @Test
    void thresholdIsStrict() {
        assertEquals(0, countNumbersGreaterThan(NUMBERS, 10));
        assertEquals(0, findFirstNumberGreaterThan(NUMBERS, 10));
    }

    @Test
    void wordChecks() {
        assertTrue(containsWordWithText(WORDS, "man"));
        assertFalse(containsWordWithText(WORDS, "xyz"));
        assertTrue(areAllWordsLongerThan(WORDS, 3));
        assertFalse(areAllWordsLongerThan(WORDS, 4));
    }

    @Test
    void joinWords() {
        assertEquals("apple, banana, avocado, kiwi, mango", L1BasicStreamRevision.joinWords(WORDS, ", "));
        assertEquals("", L1BasicStreamRevision.joinWords(List.of(), ", "));
    }
}
