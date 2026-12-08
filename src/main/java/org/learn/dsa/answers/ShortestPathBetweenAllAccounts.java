package org.learn.dsa.answers;

public class ShortestPathBetweenAllAccounts {

    // Using floyd marshall algorithm
    public static int[][] shortestPaths(int[][] matrix) {
        int row = matrix.length;
        int col = matrix[0].length;
        int[][] dist = new int[row][col];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                dist[i][j] = matrix[i][j];
            }
        }

        for (int k = 0; k < row; k++) {
            for (int i = 0; i < row; i++) {
                for (int j = 0; j < col; j++) {
                    if (dist[i][k] == -1 || dist[k][j] == -1) {
                        continue;
                    }
                    int newDistance = dist[i][k] + dist[k][j];
                    if (dist[i][j] == -1 || newDistance < dist[i][j]) {
                        dist[i][j] = newDistance;
                    }
                }
            }
        }

        return dist;
    }

    public static void main(String[] args) {

        int[][] matrix = {
                {0, 5, -1, 10},
                {-1, 0, 3, -1},
                {-1, -1, 0, 1},
                {-1, -1, -1, 0}
        };
        int[][] dist = shortestPaths(matrix);
        for (int i = 0; i < dist.length; i++) {
            for (int j = 0; j < dist[i].length; j++) {
                System.out.print(dist[i][j] + " ");
            }
            System.out.println();
        }

    }
}
