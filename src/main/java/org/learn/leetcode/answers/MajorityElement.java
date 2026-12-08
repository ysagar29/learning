package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 169. Majority Element (Easy)
 * https://leetcode.com/problems/majority-element/
 * Topics: Array, Hash Table, Divide and Conquer, Sorting, Counting
 */
public class MajorityElement {

    public static void main(String[] args) {
        System.out.println("1. Majority: " + majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2}));
    }

    // 169. Return the element that appears more than n / 2 times. It is guaranteed to exist.
    //    Try to do it in O(n) time and O(1) space.
    //
    // Input:    [2, 2, 1, 1, 1, 2, 2]
    // Expected: 2
    public static int majorityElement(int[] nums) {
        // Concepts: Boyer-Moore majority vote. Time O(n), Space O(1).
        int candidate = nums[0];
        int count = 0;
        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }
        return candidate;
    }
}
