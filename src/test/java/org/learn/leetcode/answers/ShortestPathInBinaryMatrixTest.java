package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class ShortestPathInBinaryMatrixTest {

    @Test
    void examples() {
        assertEquals(2, ShortestPathInBinaryMatrix.shortestPathBinaryMatrix(new int[][]{{0, 1}, {1, 0}}));
        assertEquals(4, ShortestPathInBinaryMatrix.shortestPathBinaryMatrix(new int[][]{{0, 0, 0}, {1, 1, 0}, {1, 1, 0}}));
        assertEquals(-1, ShortestPathInBinaryMatrix.shortestPathBinaryMatrix(new int[][]{{1, 0, 0}, {1, 1, 0}, {1, 1, 0}}));
    }

    @Test
    void singleCell() {
        assertEquals(1, ShortestPathInBinaryMatrix.shortestPathBinaryMatrix(new int[][]{{0}}));
        assertEquals(-1, ShortestPathInBinaryMatrix.shortestPathBinaryMatrix(new int[][]{{1}}));
    }

    @Test
    void blockedEndCell() {
        assertEquals(-1, ShortestPathInBinaryMatrix.shortestPathBinaryMatrix(new int[][]{{0, 0}, {0, 1}}));
    }
}
