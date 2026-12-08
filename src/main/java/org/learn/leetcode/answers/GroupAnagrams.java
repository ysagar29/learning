package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 49. Group Anagrams (Medium)
 * https://leetcode.com/problems/group-anagrams/
 * Topics: Array, Hash Table, String, Sorting
 */
public class GroupAnagrams {

    public static void main(String[] args) {
        System.out.println("1. Groups: " + groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));
    }

    // 49. Group the strings that are anagrams of each other. Groups and their members keep first-appearance order.
    //
    // Input:    ["eat", "tea", "tan", "ate", "nat", "bat"]
    // Expected: [[eat, tea, ate], [tan, nat], [bat]]
    public static List<List<String>> groupAnagrams(String[] strs) {
        // Concepts: sorted characters as the grouping key + LinkedHashMap. Time O(n * k log k).
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            groups.computeIfAbsent(new String(chars), key -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(groups.values());
    }
}
