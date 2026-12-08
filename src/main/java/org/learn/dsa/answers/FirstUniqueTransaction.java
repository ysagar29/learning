package org.learn.dsa.answers;

import java.util.*;

/** First unique transaction using a LinkedHashSet + a set of duplicates. */
public class FirstUniqueTransaction {

    public static String firstUniqueTransaction(String[] input) {
        Set<String> uniques = new LinkedHashSet<>();
        Set<String> duplicates = new HashSet<>();
        for (String str : input) {
            if (duplicates.contains(str)) {
                continue;
            }

            if (uniques.contains(str)) {
                uniques.remove(str);
                duplicates.add(str);
            } else {
                uniques.add(str);
            }
        }

        return uniques.isEmpty() ? null : uniques.iterator().next();
    }

    public static void main(String[] args) {
        String[] transactions = {"1", "2", "2", "4", "1", "4", "8", "1", "2"};
        System.out.println(firstUniqueTransaction(transactions));
    }
}
