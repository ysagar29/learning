package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class RottingOrangesTest {

    @Test
    void examples() {
        assertEquals(4, RottingOranges.orangesRotting(new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}));
        assertEquals(-1, RottingOranges.orangesRotting(new int[][]{{2, 1, 1}, {0, 1, 1}, {1, 0, 1}}));
        assertEquals(0, RottingOranges.orangesRotting(new int[][]{{0, 2}}));
    }

    @Test
    void noOrangesAtAll() {
        assertEquals(0, RottingOranges.orangesRotting(new int[][]{{0}}));
    }

    @Test
    void freshOrangeWithNoRottenOneIsImpossible() {
        assertEquals(-1, RottingOranges.orangesRotting(new int[][]{{1}}));
    }

    @Test
    void doesNotModifyInput() {
        int[][] grid = {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};
        RottingOranges.orangesRotting(grid);
        assertArrayEquals(new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}, grid);
    }
}
