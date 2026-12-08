package org.learn.strings.questions;

// Given a dictionary of valid words and a message: comparison is case-insensitive,
// if a message word exists in the dictionary, keep it, otherwise replace it with "###".
public class MessageFiltering {

    public static void main(String[] args) {
        String dict = " Hello Ji, Hi I am  Yash Ji";
        String msg = "hi who is yash";
        System.out.println("1. Filtered message: " + filteredMsg(dict, msg));
    }

    // 1. Words are separated by one or more whitespace characters. Kept words keep their original casing.
    //
    // Input:    dict = " Hello Ji, Hi I am  Yash Ji", msg = "hi who is yash"
    // Expected: "hi ### ### yash"
    public static String filteredMsg(String dict, String msg) {
        return null;
    }
}
