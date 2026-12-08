package org.learn.leetcode.questions;

import java.util.*;

/**
 * LeetCode 56. Merge Intervals (Medium)
 * https://leetcode.com/problems/merge-intervals/
 * Topics: Array, Sorting
 */
public class MergeIntervals {

    public static void main(String[] args) {
        System.out.println("1. Merged: " + Arrays.deepToString(merge(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}})));
    }

    // 56. Merge all overlapping intervals (touching endpoints count as overlapping) and return the result sorted by start.
    //    Do not modify the input.
    //
    // Input:    [[1,3], [2,6], [8,10], [15,18]]
    // Expected: [[1,6], [8,10], [15,18]]
    //
    // Input:    [[1,4], [4,5]]
    // Expected: [[1,5]]
    public static int[][] merge(int[][] intervals) {
        return null;
    }
}
