package org.learn.dsa.answers;

import java.util.HashSet;
import java.util.Set;

public class LongestNonRepeatingTransactionSequence {

    public static int longestNonRepeatingTransactionSequence(String[] input) {
        if (input == null || input.length == 0) {
            return 0;
        }
        int left = 0;
        int maxLength = 0;
        Set<String> seen = new HashSet<>();
        for(int right = 0; right < input.length; right++){
            while(seen.contains(input[right])){
                seen.remove(input[left++]);
            }
            seen.add(input[right]);
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        String[][] cases = {
                {"A", "B", "C", "A", "B", "C", "D"},
                {"A", "B", "C", "B", "D", "E"},
                {"A", "A", "B", "C", "B"}
        };
        for (String[] transactions : cases) {
            System.out.println(longestNonRepeatingTransactionSequence(transactions));
        }
    }
}
