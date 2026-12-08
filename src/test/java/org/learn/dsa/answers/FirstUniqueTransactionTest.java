package org.learn.dsa.answers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class FirstUniqueTransactionTest {

    private static final String[] SAMPLE = {"1", "2", "2", "4", "1", "4", "8", "1", "2"};

    @Test
    void findsFirstUniqueWithSets() {
        assertEquals("8", FirstUniqueTransaction.firstUniqueTransaction(SAMPLE));
    }

    @Test
    void findsFirstUniqueWithLinkedHashMap() {
        assertEquals("8", FirstUniqueTransactionLinkedHashMap.firstUniqueTransaction(SAMPLE));
    }

    @Test
    void firstElementIsReturnedWhenItIsUnique() {
        String[] input = {"a", "b", "b"};
        assertEquals("a", FirstUniqueTransaction.firstUniqueTransaction(input));
        assertEquals("a", FirstUniqueTransactionLinkedHashMap.firstUniqueTransaction(input));
    }

    @Test
    void returnsNullWhenEverythingRepeats() {
        String[] input = {"x", "y", "x", "y"};
        assertNull(FirstUniqueTransaction.firstUniqueTransaction(input));
        assertNull(FirstUniqueTransactionLinkedHashMap.firstUniqueTransaction(input));
    }

    @Test
    void returnsNullForEmptyInput() {
        assertNull(FirstUniqueTransaction.firstUniqueTransaction(new String[0]));
        assertNull(FirstUniqueTransactionLinkedHashMap.firstUniqueTransaction(new String[0]));
    }
}
