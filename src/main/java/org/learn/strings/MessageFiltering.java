package org.learn.strings;

import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

// Given a dictionary of valid words and a message: * comparison is case-insensitive, *
// if a message word exists in the dictionary, keep it, * otherwise replace it with "###".
public class MessageFiltering {

    private static String filteredMsg(String dict, String msg) {
        Set<String> set = Arrays.stream(dict.split("\\s+"))
                // Use Locale.ROOT for consistent, locale-independent case conversion.
                .map(s -> s.toLowerCase(Locale.ROOT))
                .collect(Collectors.toSet());
        return Arrays.stream(msg.split("\\s+")).map(s -> set.contains(s.toLowerCase(Locale.ROOT)) ? s : "###")
                .collect(Collectors.joining(" "));
    }

    public static void main(String[] args) {
        String dict = " Hello Ji, Hi I am  Yash Ji";
        String msg = "hi who is yash";
        System.out.println(filteredMsg(dict, msg));
    }
}
