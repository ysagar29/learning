package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 787. Cheapest Flights Within K Stops (Medium)
 * https://leetcode.com/problems/cheapest-flights-within-k-stops/
 * Topics: Dynamic Programming, DFS, BFS, Graph, Heap, Shortest Path
 */
public class CheapestFlightsWithinKStops {

    public static void main(String[] args) {
        int[][] flights = {{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}};
        System.out.println("1. Cheapest price: " + findCheapestPrice(4, flights, 0, 3, 1));
    }

    // 787. There are n cities and flights[i] = [from, to, price]. Return the cheapest price from src to dst using at most k stops
    //    (so at most k + 1 flights), or -1 if no such route exists.
    //
    // Input:    n = 4, flights = [[0,1,100],[1,2,100],[2,0,100],[1,3,600],[2,3,200]], src = 0, dst = 3, k = 1
    // Expected: 700
    //
    // Input:    n = 3, flights = [[0,1,100],[1,2,100],[0,2,500]], src = 0, dst = 2, k = 0
    // Expected: 500
    public static int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        // Concepts: Bellman-Ford limited to k + 1 rounds, using last round's distances only. Time O(k * E), Space O(n).
        int[] cost = new int[n];
        Arrays.fill(cost, Integer.MAX_VALUE);
        cost[src] = 0;
        for (int round = 0; round <= k; round++) {
            int[] next = cost.clone();
            for (int[] flight : flights) {
                int from = flight[0];
                int to = flight[1];
                int price = flight[2];
                if (cost[from] != Integer.MAX_VALUE && cost[from] + price < next[to]) {
                    next[to] = cost[from] + price;
                }
            }
            cost = next;
        }
        return cost[dst] == Integer.MAX_VALUE ? -1 : cost[dst];
    }
}
