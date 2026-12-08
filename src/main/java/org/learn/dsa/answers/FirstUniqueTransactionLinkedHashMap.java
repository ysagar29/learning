package org.learn.dsa.answers;

import java.util.LinkedHashMap;
import java.util.Map;

/** First unique transaction using a LinkedHashMap of counts. */
public class FirstUniqueTransactionLinkedHashMap {

    public static String firstUniqueTransaction(String[] transactions) {
        Map<String, Integer> map = new LinkedHashMap<>();
        for (String transaction : transactions) {
            map.put(transaction, map.getOrDefault(transaction, 0) + 1);
        }

        for (var entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        return null;
    }

    public static void main(String[] args) {
        String[] transactions = {"1", "2", "2", "4", "1", "4", "8", "1", "2"};
        System.out.println(firstUniqueTransaction(transactions));
    }
}
