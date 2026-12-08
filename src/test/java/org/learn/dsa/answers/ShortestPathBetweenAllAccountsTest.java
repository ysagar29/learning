package org.learn.dsa.answers;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

import org.junit.jupiter.api.Test;

class ShortestPathBetweenAllAccountsTest {

    @Test
    void computesShortestPathsAndKeepsUnreachableAsMinusOne() {
        int[][] matrix = {
                {0, 5, -1, 10},
                {-1, 0, 3, -1},
                {-1, -1, 0, 1},
                {-1, -1, -1, 0}
        };
        int[][] expected = {
                {0, 5, 8, 9},
                {-1, 0, 3, 4},
                {-1, -1, 0, 1},
                {-1, -1, -1, 0}
        };
        assertArrayEquals(expected, ShortestPathBetweenAllAccounts.shortestPaths(matrix));
    }

    @Test
    void prefersIndirectPathWhenShorter() {
        int[][] matrix = {
                {0, 10, 1},
                {-1, 0, -1},
                {-1, 2, 0}
        };
        int[][] expected = {
                {0, 3, 1},
                {-1, 0, -1},
                {-1, 2, 0}
        };
        assertArrayEquals(expected, ShortestPathBetweenAllAccounts.shortestPaths(matrix));
    }

    @Test
    void doesNotMutateInput() {
        int[][] matrix = {
                {0, 5, -1},
                {-1, 0, 3},
                {-1, -1, 0}
        };
        int[][] copy = {
                {0, 5, -1},
                {-1, 0, 3},
                {-1, -1, 0}
        };
        int[][] result = ShortestPathBetweenAllAccounts.shortestPaths(matrix);
        assertArrayEquals(copy, matrix);
        assertNotSame(matrix, result);
    }
}
