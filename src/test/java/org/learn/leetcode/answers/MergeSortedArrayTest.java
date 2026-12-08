package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class MergeSortedArrayTest {

    @Test
    void example() {
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        MergeSortedArray.merge(nums1, 3, new int[]{2, 5, 6}, 3);
        assertArrayEquals(new int[]{1, 2, 2, 3, 5, 6}, nums1);
    }

    @Test
    void firstArrayEmpty() {
        int[] nums1 = {0};
        MergeSortedArray.merge(nums1, 0, new int[]{1}, 1);
        assertArrayEquals(new int[]{1}, nums1);
    }

    @Test
    void secondArrayEmpty() {
        int[] nums1 = {1};
        MergeSortedArray.merge(nums1, 1, new int[0], 0);
        assertArrayEquals(new int[]{1}, nums1);
    }

    @Test
    void secondArrayAllSmaller() {
        int[] nums1 = {4, 5, 6, 0, 0, 0};
        MergeSortedArray.merge(nums1, 3, new int[]{1, 2, 3}, 3);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6}, nums1);
    }
}
