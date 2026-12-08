package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class KthLargestElementInArrayTest {

    @Test
    void examples() {
        assertEquals(5, KthLargestElementInArray.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));
        assertEquals(4, KthLargestElementInArray.findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4));
    }

    @Test
    void edgeCases() {
        assertEquals(1, KthLargestElementInArray.findKthLargest(new int[]{1}, 1));
        assertEquals(1, KthLargestElementInArray.findKthLargest(new int[]{3, 2, 1}, 3));
        assertEquals(-5, KthLargestElementInArray.findKthLargest(new int[]{-1, -5, -3}, 3));
    }
}
