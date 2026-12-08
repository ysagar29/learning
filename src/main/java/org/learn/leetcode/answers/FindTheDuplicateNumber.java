package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 287. Find the Duplicate Number (Medium)
 * https://leetcode.com/problems/find-the-duplicate-number/
 * Topics: Array, Two Pointers, Binary Search, Floyd's Cycle Finding
 */
public class FindTheDuplicateNumber {

    public static void main(String[] args) {
        System.out.println("1. Duplicate: " + findDuplicate(new int[]{1, 3, 4, 2, 2}));
    }

    // 287. nums has n + 1 integers, each in [1, n], and exactly one value is repeated (possibly many times). Return it.
    //    Do not modify the array and use only constant extra space.
    //
    // Input:    [1, 3, 4, 2, 2]
    // Expected: 2
    //
    // Input:    [3, 1, 3, 4, 2]
    // Expected: 3
    public static int findDuplicate(int[] nums) {
        // Concepts: treat index -> nums[index] as a linked list and find the cycle entrance
        // with Floyd's tortoise and hare. Time O(n), Space O(1).
        int slow = nums[0];
        int fast = nums[0];
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }
}
