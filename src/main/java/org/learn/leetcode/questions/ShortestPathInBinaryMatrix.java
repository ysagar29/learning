package org.learn.leetcode.questions;

import java.util.*;

/**
 * LeetCode 1091. Shortest Path in Binary Matrix (Medium)
 * https://leetcode.com/problems/shortest-path-in-binary-matrix/
 * Topics: Array, BFS, Matrix
 */
public class ShortestPathInBinaryMatrix {

    public static void main(String[] args) {
        System.out.println("1. Path length: " + shortestPathBinaryMatrix(new int[][]{{0, 0, 0}, {1, 1, 0}, {1, 1, 0}}));
    }

    // 1091. In an n x n grid of 0 (open) and 1 (blocked), find the shortest path from the top-left to the bottom-right cell,
    //    moving through open cells in any of the 8 directions. Return the number of cells on that path, or -1 if none exists.
    //
    // Input:    [[0,1],[1,0]]
    // Expected: 2
    //
    // Input:    [[0,0,0],[1,1,0],[1,1,0]]
    // Expected: 4
    //
    // Input:    [[1,0,0],[1,1,0],[1,1,0]]
    // Expected: -1
    public static int shortestPathBinaryMatrix(int[][] grid) {
        return -1;
    }
}
