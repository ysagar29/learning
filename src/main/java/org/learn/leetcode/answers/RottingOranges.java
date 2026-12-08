package org.learn.leetcode.answers;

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
        // Concepts: multi-source BFS, one queue level per minute. Time O(rows * cols).
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] state = new int[rows][];
        Deque<int[]> queue = new ArrayDeque<>();
        int fresh = 0;
        for (int r = 0; r < rows; r++) {
            state[r] = grid[r].clone();
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    queue.offer(new int[]{r, c});
                } else if (grid[r][c] == 1) {
                    fresh++;
                }
            }
        }

        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int minutes = 0;
        while (!queue.isEmpty() && fresh > 0) {
            minutes++;
            for (int size = queue.size(); size > 0; size--) {
                int[] cell = queue.poll();
                for (int[] d : directions) {
                    int nr = cell[0] + d[0];
                    int nc = cell[1] + d[1];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && state[nr][nc] == 1) {
                        state[nr][nc] = 2;
                        fresh--;
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }
        }
        return fresh == 0 ? minutes : -1;
    }
}
