package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class TopKFrequentElementsTest {

    private static int[] sorted(int[] values) {
        int[] copy = values.clone();
        Arrays.sort(copy);
        return copy;
    }

    @Test
    void examples() {
        assertArrayEquals(new int[]{1, 2}, sorted(TopKFrequentElements.topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2)));
        assertArrayEquals(new int[]{1}, sorted(TopKFrequentElements.topKFrequent(new int[]{1}, 1)));
    }

    @Test
    void mostFrequentComesFirst() {
        assertArrayEquals(new int[]{3, 1}, TopKFrequentElements.topKFrequent(new int[]{3, 3, 3, 1, 1, 2}, 2));
    }

    @Test
    void negativeNumbers() {
        assertArrayEquals(new int[]{-1, 4}, sorted(TopKFrequentElements.topKFrequent(new int[]{4, 4, -1, -1, -1, 5}, 2)));
    }
}
