package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class FindTheDuplicateNumberTest {

    @Test
    void examples() {
        assertEquals(2, FindTheDuplicateNumber.findDuplicate(new int[]{1, 3, 4, 2, 2}));
        assertEquals(3, FindTheDuplicateNumber.findDuplicate(new int[]{3, 1, 3, 4, 2}));
        assertEquals(3, FindTheDuplicateNumber.findDuplicate(new int[]{3, 3, 3, 3, 3}));
    }

    @Test
    void smallestCase() {
        assertEquals(1, FindTheDuplicateNumber.findDuplicate(new int[]{1, 1}));
    }

    @Test
    void doesNotModifyInput() {
        int[] nums = {1, 3, 4, 2, 2};
        FindTheDuplicateNumber.findDuplicate(nums);
        assertArrayEquals(new int[]{1, 3, 4, 2, 2}, nums);
    }
}
