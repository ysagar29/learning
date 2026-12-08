package org.learn.leetcode.questions;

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
        return -1;
    }
}
