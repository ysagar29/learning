package org.learn.leetcode.answers;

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
        // Concepts: sort by start, then extend the last merged interval. Time O(n log n).
        int[][] sorted = intervals.clone();
        Arrays.sort(sorted, Comparator.comparingInt(interval -> interval[0]));
        List<int[]> merged = new ArrayList<>();
        for (int[] current : sorted) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < current[0]) {
                merged.add(new int[]{current[0], current[1]});
            } else {
                int[] last = merged.get(merged.size() - 1);
                last[1] = Math.max(last[1], current[1]);
            }
        }
        return merged.toArray(new int[0][]);
    }
}
