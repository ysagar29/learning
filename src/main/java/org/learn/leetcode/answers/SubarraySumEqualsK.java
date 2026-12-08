package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 560. Subarray Sum Equals K (Medium)
 * https://leetcode.com/problems/subarray-sum-equals-k/
 * Topics: Array, Hash Table, Prefix Sum
 */
public class SubarraySumEqualsK {

    public static void main(String[] args) {
        System.out.println("1. Subarrays: " + subarraySum(new int[]{1, 1, 1}, 2));
    }

    // 560. Return the number of contiguous subarrays whose sum equals k. Values may be negative.
    //
    // Input:    nums = [1, 1, 1], k = 2
    // Expected: 2
    //
    // Input:    nums = [1, -1, 0], k = 0
    // Expected: 3
    public static int subarraySum(int[] nums, int k) {
        // Concepts: prefix sums + HashMap of how often each prefix has been seen. Time O(n), Space O(n).
        Map<Integer, Integer> prefixCounts = new HashMap<>();
        prefixCounts.put(0, 1);
        int prefix = 0;
        int count = 0;
        for (int num : nums) {
            prefix += num;
            count += prefixCounts.getOrDefault(prefix - k, 0);
            prefixCounts.merge(prefix, 1, Integer::sum);
        }
        return count;
    }
}
