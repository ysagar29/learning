package org.learn.dsa.questions;

public class ShortestPathBetweenAllAccounts {

    public static void main(String[] args) {
        int[][] matrix = {
                {0, 5, -1, 10},
                {-1, 0, 3, -1},
                {-1, -1, 0, 1},
                {-1, -1, -1, 0}
        };
        int[][] dist = shortestPaths(matrix);
        System.out.println("1. Shortest paths:");
        if (dist != null) {
            for (int[] row : dist) {
                System.out.println(java.util.Arrays.toString(row));
            }
        }
    }

    // 1. matrix[i][j] is the direct cost from account i to account j, or -1 when there is no direct link.
    //    Return a new matrix with the cheapest cost between every pair; keep -1 when unreachable.
    //    Do not modify the input.
    //
    // Input:    [[ 0,  5, -1, 10],
    //            [-1,  0,  3, -1],
    //            [-1, -1,  0,  1],
    //            [-1, -1, -1,  0]]
    // Expected: [[ 0,  5,  8,  9],
    //            [-1,  0,  3,  4],
    //            [-1, -1,  0,  1],
    //            [-1, -1, -1,  0]]
    public static int[][] shortestPaths(int[][] matrix) {
        return null;
    }
}
