package org.learn.leetcode.answers;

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
        // Concepts: iterative DFS with a visited matrix (no recursion depth issues). Time O(rows * cols).
        if (grid == null || grid.length == 0) {
            return 0;
        }
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int islands = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] != '1' || visited[r][c]) {
                    continue;
                }
                islands++;
                Deque<int[]> stack = new ArrayDeque<>();
                stack.push(new int[]{r, c});
                visited[r][c] = true;
                while (!stack.isEmpty()) {
                    int[] cell = stack.pop();
                    for (int[] d : directions) {
                        int nr = cell[0] + d[0];
                        int nc = cell[1] + d[1];
                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                                && grid[nr][nc] == '1' && !visited[nr][nc]) {
                            visited[nr][nc] = true;
                            stack.push(new int[]{nr, nc});
                        }
                    }
                }
            }
        }
        return islands;
    }
}
