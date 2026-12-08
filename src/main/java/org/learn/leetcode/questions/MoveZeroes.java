package org.learn.leetcode.questions;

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
    }
}
