package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 128. Longest Consecutive Sequence (Medium)
 * https://leetcode.com/problems/longest-consecutive-sequence/
 * Topics: Array, Hash Table, Union-Find
 */
public class LongestConsecutiveSequence {

    public static void main(String[] args) {
        System.out.println("1. Longest run: " + longestConsecutive(new int[]{100, 4, 200, 1, 3, 2}));
    }

    // 128. Return the length of the longest run of consecutive integers (in any order in the array).
    //    Must run in O(n) time.
    //
    // Input:    [100, 4, 200, 1, 3, 2]
    // Expected: 4   (1, 2, 3, 4)
    public static int longestConsecutive(int[] nums) {
        // Concepts: HashSet, only start counting from the first number of a run. Time O(n), Space O(n).
        Set<Integer> numbers = new HashSet<>();
        for (int num : nums) {
            numbers.add(num);
        }
        int best = 0;
        for (int num : numbers) {
            if (numbers.contains(num - 1)) {
                continue;
            }
            int length = 1;
            while (numbers.contains(num + length)) {
                length++;
            }
            best = Math.max(best, length);
        }
        return best;
    }
}
