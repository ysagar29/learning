package org.learn.leetcode.questions;

import java.util.*;

/**
 * LeetCode 200. Number of Islands (Medium)
 * https://leetcode.com/problems/number-of-islands/
 * Topics: Array, DFS, BFS, Union-Find, Matrix
 */
public class NumberOfIslands {

    public static void main(String[] args) {
        char[][] grid = {{'1', '1', '0', '0', '0'}, {'1', '1', '0', '0', '0'}, {'0', '0', '1', '0', '0'}, {'0', '0', '0', '1', '1'}};
        System.out.println("1. Islands: " + numIslands(grid));
    }

    // 200. grid is made of '1' (land) and '0' (water). Count the islands, where an island is land connected horizontally or vertically.
    //    Do not modify the input.
    //
    // Input:    11000
    //           11000
    //           00100
    //           00011
    // Expected: 3
    public static int numIslands(char[][] grid) {
        return 0;
    }
}
