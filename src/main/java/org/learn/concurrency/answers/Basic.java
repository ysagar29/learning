package org.learn.concurrency.answers;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Basic {

    public static void main(String[] args) {
        Map<String, Integer> map = new ConcurrentHashMap<>();
        map.put("A", 1);
        map.put("A", map.get("A") + 1);
        System.out.println(map);
    }
}
