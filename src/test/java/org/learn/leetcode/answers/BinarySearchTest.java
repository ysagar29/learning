package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class BinarySearchTest {

    @Test
    void examples() {
        assertEquals(4, BinarySearch.search(new int[]{-1, 0, 3, 5, 9, 12}, 9));
        assertEquals(-1, BinarySearch.search(new int[]{-1, 0, 3, 5, 9, 12}, 2));
    }

    @Test
    void firstAndLastElements() {
        int[] nums = {-1, 0, 3, 5, 9, 12};
        assertEquals(0, BinarySearch.search(nums, -1));
        assertEquals(5, BinarySearch.search(nums, 12));
    }

    @Test
    void edgeCases() {
        assertEquals(0, BinarySearch.search(new int[]{5}, 5));
        assertEquals(-1, BinarySearch.search(new int[]{5}, 4));
        assertEquals(-1, BinarySearch.search(new int[0], 4));
    }
}
