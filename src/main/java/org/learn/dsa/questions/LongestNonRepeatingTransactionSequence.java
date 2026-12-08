package org.learn.dsa.questions;

public class LongestNonRepeatingTransactionSequence {

    public static void main(String[] args) {
        String[] transactions = {"A", "B", "C", "B", "D", "E"};
        System.out.println("1. Longest non-repeating sequence: " + longestNonRepeatingTransactionSequence(transactions));
    }

    // 1. Return the length of the longest run of consecutive transactions with no repeated id.
    //    Return 0 for null or empty input.
    //
    // Input:    ["A", "B", "C", "B", "D", "E"]
    // Expected: 4   (C, B, D, E)
    //
    // Input:    ["A", "A", "B", "C", "B"]
    // Expected: 3   (A, B, C)
    public static int longestNonRepeatingTransactionSequence(String[] input) {
        return 0;
    }
}
