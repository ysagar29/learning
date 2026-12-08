package org.learn.collections;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

/** Keep the n smallest numbers using a max-heap capped at size n. */
public class TopNWithPriorityQueue {

    public static void main(String[] args) {
        int[] nums = new int[100];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = i;
        }
        int n = 5;
        System.out.println(Arrays.toString(nums));
        PriorityQueue<Integer> queue = new PriorityQueue<>(Collections.reverseOrder());
        for (int num : nums) {
            queue.offer(num);
            if (queue.size() > n) {
                queue.poll();
            }
        }
        System.out.println(queue);
        System.out.println(queue.peek());
    }
}
