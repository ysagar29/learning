package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class MajorityElementTest {

    @Test
    void examples() {
        assertEquals(3, MajorityElement.majorityElement(new int[]{3, 2, 3}));
        assertEquals(2, MajorityElement.majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2}));
    }

    @Test
    void singleElementAndNegatives() {
        assertEquals(5, MajorityElement.majorityElement(new int[]{5}));
        assertEquals(-1, MajorityElement.majorityElement(new int[]{-1, -1, 2}));
    }
}
