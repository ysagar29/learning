package org.learn.leetcode.answers;

import java.util.*;

/**
 * LeetCode 20. Valid Parentheses (Easy)
 * https://leetcode.com/problems/valid-parentheses/
 * Topics: String, Stack
 */
public class ValidParentheses {

    public static void main(String[] args) {
        System.out.println("1. Valid: " + isValid("()[]{}"));
    }

    // 20. s contains only ( ) [ ] { }. Return true when every bracket is closed by the same type, in the correct order.
    //
    // Input:    "()[]{}"
    // Expected: true
    //
    // Input:    "([)]"
    // Expected: false
    public static boolean isValid(String s) {
        // Concepts: stack of expected closing brackets. Time O(n), Space O(n).
        Deque<Character> expected = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '(' -> expected.push(')');
                case '[' -> expected.push(']');
                case '{' -> expected.push('}');
                default -> {
                    if (expected.isEmpty() || expected.pop() != c) {
                        return false;
                    }
                }
            }
        }
        return expected.isEmpty();
    }
}
