package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 3. Longest Substring Without Repeating Characters (Medium)
 * https://leetcode.com/problems/longest-substring-without-repeating-characters/
 * Topics: Hash Table, String, Sliding Window
 */
public class LongestSubstringWithoutRepeatingCharacters {

    public static void main(String[] args) {
        System.out.println("1. Longest length: " + lengthOfLongestSubstring("abcabcbb"));
    }

    // 3. Return the length of the longest substring of s that has no repeated character.
    //
    // Input:    "abcabcbb"
    // Expected: 3   ("abc")
    //
    // Input:    "pwwkew"
    // Expected: 3   ("wke")
    public static int lengthOfLongestSubstring(String s) {
        // Concepts: sliding window + last-seen index map. Time O(n), Space O(min(n, alphabet)).
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0;
        int best = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            Integer previous = lastSeen.get(c);
            if (previous != null && previous >= left) {
                left = previous + 1;
            }
            lastSeen.put(c, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
