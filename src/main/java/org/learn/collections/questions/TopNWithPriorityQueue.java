package org.learn.collections.questions;

import java.util.List;

public class TopNWithPriorityQueue {

    public static void main(String[] args) {
        int[] nums = new int[100];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = i;
        }
        System.out.println("1. Smallest 5: " + smallestN(nums, 5));
    }

    // 1. Return the n smallest numbers in ascending order, using a PriorityQueue capped at size n.
    //
    // Input:    nums = [0, 1, 2, ..., 99], n = 5
    // Expected: [0, 1, 2, 3, 4]
    public static List<Integer> smallestN(int[] nums, int n) {
        return null;
    }
}
