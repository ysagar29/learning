package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class CheapestFlightsWithinKStopsTest {

    private static final int[][] FLIGHTS = {{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}};

    @Test
    void examples() {
        assertEquals(700, CheapestFlightsWithinKStops.findCheapestPrice(4, FLIGHTS, 0, 3, 1));
        assertEquals(200, CheapestFlightsWithinKStops.findCheapestPrice(
                3, new int[][]{{0, 1, 100}, {1, 2, 100}, {0, 2, 500}}, 0, 2, 1));
        assertEquals(500, CheapestFlightsWithinKStops.findCheapestPrice(
                3, new int[][]{{0, 1, 100}, {1, 2, 100}, {0, 2, 500}}, 0, 2, 0));
    }

    @Test
    void moreStopsFindsACheaperRoute() {
        assertEquals(400, CheapestFlightsWithinKStops.findCheapestPrice(4, FLIGHTS, 0, 3, 2));
    }

    @Test
    void unreachableDestination() {
        assertEquals(-1, CheapestFlightsWithinKStops.findCheapestPrice(
                3, new int[][]{{0, 1, 100}}, 0, 2, 5));
    }
}
