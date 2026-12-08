package org.learn.dsa.answers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LongestNonRepeatingTransactionSequenceTest {

    private static int longest(String... input) {
        return LongestNonRepeatingTransactionSequence.longestNonRepeatingTransactionSequence(input);
    }

    @Test
    void repeatedBlock() {
        assertEquals(4, longest("A", "B", "C", "A", "B", "C", "D"));
    }

    @Test
    void duplicateInTheMiddle() {
        assertEquals(4, longest("A", "B", "C", "B", "D", "E"));
    }

    @Test
    void leadingDuplicate() {
        assertEquals(3, longest("A", "A", "B", "C", "B"));
    }

    @Test
    void allSame() {
        assertEquals(1, longest("A", "A", "A"));
    }

    @Test
    void allDistinct() {
        assertEquals(3, longest("A", "B", "C"));
    }

    @Test
    void emptyAndNullInputGiveZero() {
        assertEquals(0, longest());
        assertEquals(0, LongestNonRepeatingTransactionSequence.longestNonRepeatingTransactionSequence(null));
    }
}
