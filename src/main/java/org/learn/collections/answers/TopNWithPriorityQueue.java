package org.learn.collections.answers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/** Keep the n smallest numbers using a max-heap capped at size n. */
public class TopNWithPriorityQueue {

    // Returns the n smallest numbers in ascending order.
    public static List<Integer> smallestN(int[] nums, int n) {
        PriorityQueue<Integer> queue = new PriorityQueue<>(Collections.reverseOrder());
        for (int num : nums) {
            queue.offer(num);
            if (queue.size() > n) {
                queue.poll();
            }
        }
        List<Integer> result = new ArrayList<>(queue);
        Collections.sort(result);
        return result;
    }

    public static void main(String[] args) {
        int[] nums = new int[100];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = i;
        }
        System.out.println(smallestN(nums, 5));
    }
}
