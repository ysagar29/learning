package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class SubarraySumEqualsKTest {

    @Test
    void examples() {
        assertEquals(2, SubarraySumEqualsK.subarraySum(new int[]{1, 1, 1}, 2));
        assertEquals(2, SubarraySumEqualsK.subarraySum(new int[]{1, 2, 3}, 3));
    }

    @Test
    void negativesAndZeros() {
        assertEquals(3, SubarraySumEqualsK.subarraySum(new int[]{1, -1, 0}, 0));
        assertEquals(6, SubarraySumEqualsK.subarraySum(new int[]{0, 0, 0}, 0));
    }

    @Test
    void noMatch() {
        assertEquals(0, SubarraySumEqualsK.subarraySum(new int[]{1, 2}, 10));
    }
}
