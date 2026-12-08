package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 238. Product of Array Except Self (Medium)
 * https://leetcode.com/problems/product-of-array-except-self/
 * Topics: Array, Prefix Sum
 */
public class ProductOfArrayExceptSelf {

    public static void main(String[] args) {
        System.out.println("1. Products: " + Arrays.toString(productExceptSelf(new int[]{1, 2, 3, 4})));
    }

    // 238. Return an array where answer[i] is the product of every element except nums[i].
    //    Do not use division and run in O(n) time.
    //
    // Input:    [1, 2, 3, 4]
    // Expected: [24, 12, 8, 6]
    public static int[] productExceptSelf(int[] nums) {
        // Concepts: prefix products, then a running suffix product. Time O(n), extra Space O(1).
        int n = nums.length;
        int[] answer = new int[n];
        answer[0] = 1;
        for (int i = 1; i < n; i++) {
            answer[i] = answer[i - 1] * nums[i - 1];
        }
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] *= suffix;
            suffix *= nums[i];
        }
        return answer;
    }
}
