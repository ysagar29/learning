package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 1. Two Sum (Easy)
 * https://leetcode.com/problems/two-sum/
 * Topics: Array, Hash Table
 */
public class TwoSum {

    public static void main(String[] args) {
        System.out.println("1. Indices: " + Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));
    }

    // 1. Return the indices of the two numbers that add up to target.
    //    Exactly one pair exists and the same element cannot be used twice.
    //
    // Input:    nums = [2, 7, 11, 15], target = 9
    // Expected: [0, 1]
    //
    // Input:    nums = [3, 2, 4], target = 6
    // Expected: [1, 2]
    public static int[] twoSum(int[] nums, int target) {
        // Concepts: HashMap of value -> index, single pass. Time O(n), Space O(n).
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer j = seen.get(target - nums[i]);
            if (j != null) {
                return new int[]{j, i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }
}
