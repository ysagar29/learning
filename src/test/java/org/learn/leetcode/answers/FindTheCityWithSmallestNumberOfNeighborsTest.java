package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class FindTheCityWithSmallestNumberOfNeighborsTest {

    @Test
    void examples() {
        assertEquals(3, FindTheCityWithSmallestNumberOfNeighbors.findTheCity(
                4, new int[][]{{0, 1, 3}, {1, 2, 1}, {1, 3, 4}, {2, 3, 1}}, 4));
        assertEquals(0, FindTheCityWithSmallestNumberOfNeighbors.findTheCity(
                5, new int[][]{{0, 1, 2}, {0, 4, 8}, {1, 2, 3}, {1, 4, 2}, {2, 3, 1}, {3, 4, 1}}, 2));
    }

    @Test
    void tieGoesToTheGreatestCityNumber() {
        // Every city has exactly one neighbor within the threshold -> city 3.
        assertEquals(3, FindTheCityWithSmallestNumberOfNeighbors.findTheCity(
                4, new int[][]{{0, 1, 1}, {2, 3, 1}}, 1));
    }

    @Test
    void indirectPathCountsWhenShorterThanDirectEdge() {
        // 0-2 direct costs 10 but 0-1-2 costs 2. Using shortest paths: city 0 reaches {1, 2}, city 3 reaches {1, 2},
        // so cities 0 and 3 tie with 2 neighbors and the greater number wins. Using only direct edges the answer would be 0.
        assertEquals(3, FindTheCityWithSmallestNumberOfNeighbors.findTheCity(
                4, new int[][]{{0, 1, 1}, {1, 2, 1}, {0, 2, 10}, {2, 3, 1}}, 2));
    }
}
