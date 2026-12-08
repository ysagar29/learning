package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class MergeIntervalsTest {

    @Test
    void examples() {
        assertArrayEquals(
                new int[][]{{1, 6}, {8, 10}, {15, 18}},
                MergeIntervals.merge(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}}));
        assertArrayEquals(new int[][]{{1, 5}}, MergeIntervals.merge(new int[][]{{1, 4}, {4, 5}}));
    }

    @Test
    void unsortedAndContainedIntervals() {
        assertArrayEquals(
                new int[][]{{1, 10}},
                MergeIntervals.merge(new int[][]{{2, 3}, {1, 10}, {4, 5}}));
    }

    @Test
    void doesNotModifyInput() {
        int[][] input = {{8, 10}, {1, 3}, {2, 6}};
        MergeIntervals.merge(input);
        assertArrayEquals(new int[][]{{8, 10}, {1, 3}, {2, 6}}, input);
    }
}
