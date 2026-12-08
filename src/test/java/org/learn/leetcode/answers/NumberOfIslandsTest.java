package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class NumberOfIslandsTest {

    private static char[][] grid(String... rows) {
        return Arrays.stream(rows).map(String::toCharArray).toArray(char[][]::new);
    }

    @Test
    void examples() {
        assertEquals(1, NumberOfIslands.numIslands(grid("11110", "11010", "11000", "00000")));
        assertEquals(3, NumberOfIslands.numIslands(grid("11000", "11000", "00100", "00011")));
    }

    @Test
    void edgeCases() {
        assertEquals(0, NumberOfIslands.numIslands(new char[0][0]));
        assertEquals(0, NumberOfIslands.numIslands(grid("000", "000")));
        assertEquals(5, NumberOfIslands.numIslands(grid("101", "010", "101")));
    }

    @Test
    void doesNotModifyInput() {
        char[][] g = grid("11", "00");
        NumberOfIslands.numIslands(g);
        assertArrayEquals(grid("11", "00"), g);
    }
}
