package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class MaximumSubarrayTest {

    @Test
    void examples() {
        assertEquals(6, MaximumSubarray.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        assertEquals(1, MaximumSubarray.maxSubArray(new int[]{1}));
        assertEquals(23, MaximumSubarray.maxSubArray(new int[]{5, 4, -1, 7, 8}));
    }

    @Test
    void allNegativeReturnsLargestElement() {
        assertEquals(-1, MaximumSubarray.maxSubArray(new int[]{-3, -1, -2}));
    }
}
