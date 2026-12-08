package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class MoveZeroesTest {

    @Test
    void example() {
        int[] nums = {0, 1, 0, 3, 12};
        MoveZeroes.moveZeroes(nums);
        assertArrayEquals(new int[]{1, 3, 12, 0, 0}, nums);
    }

    @Test
    void edgeCases() {
        int[] single = {0};
        MoveZeroes.moveZeroes(single);
        assertArrayEquals(new int[]{0}, single);

        int[] noZeros = {1, 2, 3};
        MoveZeroes.moveZeroes(noZeros);
        assertArrayEquals(new int[]{1, 2, 3}, noZeros);

        int[] allZeros = {0, 0};
        MoveZeroes.moveZeroes(allZeros);
        assertArrayEquals(new int[]{0, 0}, allZeros);
    }
}
