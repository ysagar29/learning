package org.learn.strings;

import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

/** Same problem as {@link MessageFiltering}, using a StringBuilder loop instead of streams. */
public class MessageFilteringStringBuilder {

    private static String filteredMsg(String dict, String msg) {
        Set<String> set = Arrays.stream(dict.split("\\s+"))
                .map(s -> s.toLowerCase(Locale.ROOT))
                .collect(Collectors.toSet());
        String[] msgArr = msg.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < msgArr.length; i++) {
            if (i > 0) {
                sb.append(" ");
            }
            if (set.contains(msgArr[i].toLowerCase(Locale.ROOT))) {
                sb.append(msgArr[i]);
            } else {
                sb.append("###");
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String dict = " Hello Ji, Hi I am  Yash Ji";
        String msg = "hi who is yash";
        System.out.println(filteredMsg(dict, msg));
    }
}
