package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 283. Move Zeroes (Easy)
 * https://leetcode.com/problems/move-zeroes/
 * Topics: Array, Two Pointers
 */
public class MoveZeroes {

    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};
        moveZeroes(nums);
        System.out.println("1. Result: " + Arrays.toString(nums));
    }

    // 283. Move every 0 to the end of nums in place while keeping the order of the non-zero elements.
    //
    // Input:    [0, 1, 0, 3, 12]
    // Expected: [1, 3, 12, 0, 0]
    public static void moveZeroes(int[] nums) {
        // Concepts: two pointers, swap each non-zero into the next write slot. Time O(n), Space O(1).
        int write = 0;
        for (int read = 0; read < nums.length; read++) {
            if (nums[read] != 0) {
                int tmp = nums[write];
                nums[write] = nums[read];
                nums[read] = tmp;
                write++;
            }
        }
    }
}
