package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 347. Top K Frequent Elements (Medium)
 * https://leetcode.com/problems/top-k-frequent-elements/
 * Topics: Array, Hash Table, Heap, Bucket Sort, Counting, Quickselect
 */
public class TopKFrequentElements {

    public static void main(String[] args) {
        System.out.println("1. Top 2: " + Arrays.toString(topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2)));
    }

    // 347. Return the k most frequent elements (any order). The answer is guaranteed to be unique.
    //    Aim for better than O(n log n).
    //
    // Input:    nums = [1, 1, 1, 2, 2, 3], k = 2
    // Expected: [1, 2]
    @SuppressWarnings("unchecked")
    public static int[] topKFrequent(int[] nums, int k) {
        // Concepts: frequency map + bucket sort by count. Time O(n), Space O(n).
        Map<Integer, Integer> counts = new HashMap<>();
        for (int num : nums) {
            counts.merge(num, 1, Integer::sum);
        }

        List<Integer>[] buckets = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            int frequency = entry.getValue();
            if (buckets[frequency] == null) {
                buckets[frequency] = new ArrayList<>();
            }
            buckets[frequency].add(entry.getKey());
        }

        int[] result = new int[k];
        int index = 0;
        for (int frequency = buckets.length - 1; frequency > 0 && index < k; frequency--) {
            if (buckets[frequency] == null) {
                continue;
            }
            for (int value : buckets[frequency]) {
                if (index == k) {
                    break;
                }
                result[index++] = value;
            }
        }
        return result;
    }
}
