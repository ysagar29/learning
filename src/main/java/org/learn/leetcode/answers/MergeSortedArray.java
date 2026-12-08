package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 88. Merge Sorted Array (Easy)
 * https://leetcode.com/problems/merge-sorted-array/
 * Topics: Array, Two Pointers, Sorting
 */
public class MergeSortedArray {

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        merge(nums1, 3, new int[]{2, 5, 6}, 3);
        System.out.println("1. Merged: " + Arrays.toString(nums1));
    }

    // 88. nums1 holds m sorted values followed by n spare zeros; nums2 holds n sorted values.
    //    Merge nums2 into nums1 in place so nums1 ends up fully sorted.
    //
    // Input:    nums1 = [1, 2, 3, 0, 0, 0], m = 3, nums2 = [2, 5, 6], n = 3
    // Expected: nums1 = [1, 2, 2, 3, 5, 6]
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        // Concepts: three pointers filling from the back. Time O(m + n), Space O(1).
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;
        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }
    }
}
