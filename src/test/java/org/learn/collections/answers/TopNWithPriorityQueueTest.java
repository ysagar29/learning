package org.learn.collections.answers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class TopNWithPriorityQueueTest {

    @Test
    void returnsSmallestNInAscendingOrder() {
        int[] nums = new int[100];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = i;
        }
        assertEquals(List.of(0, 1, 2, 3, 4), TopNWithPriorityQueue.smallestN(nums, 5));
    }

    @Test
    void worksOnUnsortedInputWithDuplicates() {
        int[] nums = {9, 3, 7, 3, 1, 8, 1};
        assertEquals(List.of(1, 1, 3), TopNWithPriorityQueue.smallestN(nums, 3));
    }

    @Test
    void returnsEverythingWhenNIsLargerThanInput() {
        assertEquals(List.of(1, 2, 3), TopNWithPriorityQueue.smallestN(new int[]{3, 1, 2}, 10));
    }

    @Test
    void returnsEmptyForZero() {
        assertEquals(List.of(), TopNWithPriorityQueue.smallestN(new int[]{3, 1, 2}, 0));
    }
}
