package org.learn.leetcode.questions;

import java.util.*;

/**
 * LeetCode 994. Rotting Oranges (Medium)
 * https://leetcode.com/problems/rotting-oranges/
 * Topics: Array, BFS, Matrix
 */
public class RottingOranges {

    public static void main(String[] args) {
        System.out.println("1. Minutes: " + orangesRotting(new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}));
    }

    // 994. Cells: 0 = empty, 1 = fresh orange, 2 = rotten orange. Each minute every fresh orange next to a rotten one
    //    (up, down, left, right) becomes rotten. Return the minutes until no fresh orange is left, or -1 if that is impossible.
    //
    // Input:    [[2,1,1],[1,1,0],[0,1,1]]
    // Expected: 4
    //
    // Input:    [[2,1,1],[0,1,1],[1,0,1]]
    // Expected: -1
    //
    // Input:    [[0,2]]
    // Expected: 0
    public static int orangesRotting(int[][] grid) {
        return -1;
    }
}
