package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 268. Missing Number (Easy)
 * https://leetcode.com/problems/missing-number/
 * Topics: Array, Hash Table, Math, Binary Search, Bit Manipulation, Sorting
 */
public class MissingNumber {

    public static void main(String[] args) {
        System.out.println("1. Missing: " + missingNumber(new int[]{3, 0, 1}));
    }

    // 268. nums holds n distinct numbers taken from the range [0, n]. Return the one number in the range that is missing.
    //
    // Input:    [3, 0, 1]
    // Expected: 2
    //
    // Input:    [0, 1]
    // Expected: 2
    public static int missingNumber(int[] nums) {
        // Concepts: XOR of all indices and values cancels everything except the missing number. Time O(n), Space O(1).
        int result = nums.length;
        for (int i = 0; i < nums.length; i++) {
            result ^= i ^ nums[i];
        }
        return result;
    }
}
