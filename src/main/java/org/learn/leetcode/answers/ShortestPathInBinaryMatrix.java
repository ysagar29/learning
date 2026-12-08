package org.learn.leetcode.answers;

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
        // Concepts: BFS over 8 directions, counting cells on the path. Time O(n^2), Space O(n^2).
        int n = grid.length;
        if (grid[0][0] == 1 || grid[n - 1][n - 1] == 1) {
            return -1;
        }
        boolean[][] visited = new boolean[n][n];
        Deque<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{0, 0, 1});
        visited[0][0] = true;
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            if (cell[0] == n - 1 && cell[1] == n - 1) {
                return cell[2];
            }
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    int nr = cell[0] + dr;
                    int nc = cell[1] + dc;
                    if (nr >= 0 && nr < n && nc >= 0 && nc < n && grid[nr][nc] == 0 && !visited[nr][nc]) {
                        visited[nr][nc] = true;
                        queue.offer(new int[]{nr, nc, cell[2] + 1});
                    }
                }
            }
        }
        return -1;
    }
}
