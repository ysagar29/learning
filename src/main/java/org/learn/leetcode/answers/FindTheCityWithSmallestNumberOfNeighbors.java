package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 1334. Find the City With the Smallest Number of Neighbors at a Threshold Distance (Medium)
 * https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/
 * Topics: Dynamic Programming, Graph, Shortest Path, Dijkstra, Bellman-Ford, Floyd-Warshall
 */
public class FindTheCityWithSmallestNumberOfNeighbors {

    public static void main(String[] args) {
        int[][] edges = {{0, 1, 3}, {1, 2, 1}, {1, 3, 4}, {2, 3, 1}};
        System.out.println("1. City: " + findTheCity(4, edges, 4));
    }

    // 1334. n cities are connected by weighted undirected edges [from, to, weight]. For each city count the cities reachable within distanceThreshold
    //    (by the shortest path). Return the city with the fewest such neighbors; if there is a tie, return the city with the greatest number.
    //
    // Input:    n = 4, edges = [[0,1,3],[1,2,1],[1,3,4],[2,3,1]], distanceThreshold = 4
    // Expected: 3
    //
    // Input:    n = 5, edges = [[0,1,2],[0,4,8],[1,2,3],[1,4,2],[2,3,1],[3,4,1]], distanceThreshold = 2
    // Expected: 0
    public static int findTheCity(int n, int[][] edges, int distanceThreshold) {
        // Concepts: Floyd-Warshall all-pairs shortest paths, then count neighbors per city. Time O(n^3), Space O(n^2).
        final int inf = 1_000_000_000;
        int[][] dist = new int[n][n];
        for (int[] row : dist) {
            Arrays.fill(row, inf);
        }
        for (int i = 0; i < n; i++) {
            dist[i][i] = 0;
        }
        for (int[] edge : edges) {
            dist[edge[0]][edge[1]] = Math.min(dist[edge[0]][edge[1]], edge[2]);
            dist[edge[1]][edge[0]] = Math.min(dist[edge[1]][edge[0]], edge[2]);
        }
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        int bestCity = -1;
        int fewestNeighbors = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int neighbors = 0;
            for (int j = 0; j < n; j++) {
                if (i != j && dist[i][j] <= distanceThreshold) {
                    neighbors++;
                }
            }
            if (neighbors <= fewestNeighbors) {
                fewestNeighbors = neighbors;
                bestCity = i;
            }
        }
        return bestCity;
    }
}
