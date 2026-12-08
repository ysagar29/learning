package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 53. Maximum Subarray (Medium)
 * https://leetcode.com/problems/maximum-subarray/
 * Topics: Array, Divide and Conquer, Dynamic Programming
 */
public class MaximumSubarray {

    public static void main(String[] args) {
        System.out.println("1. Max sum: " + maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
    }

    // 53. Return the largest sum of any non-empty contiguous subarray.
    //
    // Input:    [-2, 1, -3, 4, -1, 2, 1, -5, 4]
    // Expected: 6   ([4, -1, 2, 1])
    public static int maxSubArray(int[] nums) {
        // Concepts: Kadane's algorithm. Time O(n), Space O(1).
        int best = nums[0];
        int current = nums[0];
        for (int i = 1; i < nums.length; i++) {
            current = Math.max(nums[i], current + nums[i]);
            best = Math.max(best, current);
        }
        return best;
    }
}
