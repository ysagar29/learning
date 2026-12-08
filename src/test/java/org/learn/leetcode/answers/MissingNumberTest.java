package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class MissingNumberTest {

    @Test
    void examples() {
        assertEquals(2, MissingNumber.missingNumber(new int[]{3, 0, 1}));
        assertEquals(2, MissingNumber.missingNumber(new int[]{0, 1}));
        assertEquals(8, MissingNumber.missingNumber(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1}));
    }

    @Test
    void edgeCases() {
        assertEquals(0, MissingNumber.missingNumber(new int[]{1}));
        assertEquals(1, MissingNumber.missingNumber(new int[]{0}));
    }
}
