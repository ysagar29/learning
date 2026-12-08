package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 215. Kth Largest Element in an Array (Medium)
 * https://leetcode.com/problems/kth-largest-element-in-an-array/
 * Topics: Array, Divide and Conquer, Sorting, Heap, Quickselect
 */
public class KthLargestElementInArray {

    public static void main(String[] args) {
        System.out.println("1. Kth largest: " + findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));
    }

    // 215. Return the kth largest element in sorted order (duplicates count separately), not the kth distinct one.
    //
    // Input:    nums = [3, 2, 1, 5, 6, 4], k = 2
    // Expected: 5
    //
    // Input:    nums = [3, 2, 3, 1, 2, 4, 5, 5, 6], k = 4
    // Expected: 4
    public static int findKthLargest(int[] nums, int k) {
        // Concepts: min-heap capped at size k. Time O(n log k), Space O(k).
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int num : nums) {
            heap.offer(num);
            if (heap.size() > k) {
                heap.poll();
            }
        }
        return heap.peek();
    }
}
