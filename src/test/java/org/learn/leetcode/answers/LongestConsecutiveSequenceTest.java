package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class LongestConsecutiveSequenceTest {

    @Test
    void examples() {
        assertEquals(4, LongestConsecutiveSequence.longestConsecutive(new int[]{100, 4, 200, 1, 3, 2}));
        assertEquals(9, LongestConsecutiveSequence.longestConsecutive(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}));
    }

    @Test
    void edgeCases() {
        assertEquals(0, LongestConsecutiveSequence.longestConsecutive(new int[0]));
        assertEquals(3, LongestConsecutiveSequence.longestConsecutive(new int[]{1, 2, 0, 1}));
        assertEquals(1, LongestConsecutiveSequence.longestConsecutive(new int[]{7}));
    }
}
