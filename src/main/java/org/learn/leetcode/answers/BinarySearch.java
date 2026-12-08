package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 704. Binary Search (Easy)
 * https://leetcode.com/problems/binary-search/
 * Topics: Array, Binary Search
 */
public class BinarySearch {

    public static void main(String[] args) {
        System.out.println("1. Index: " + search(new int[]{-1, 0, 3, 5, 9, 12}, 9));
    }

    // 704. nums is sorted ascending with distinct values. Return the index of target, or -1 if it is absent.
    //    Must run in O(log n) time.
    //
    // Input:    nums = [-1, 0, 3, 5, 9, 12], target = 9
    // Expected: 4
    //
    // Input:    nums = [-1, 0, 3, 5, 9, 12], target = 2
    // Expected: -1
    public static int search(int[] nums, int target) {
        // Concepts: classic binary search on [low, high]. Time O(log n), Space O(1).
        int low = 0;
        int high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}
