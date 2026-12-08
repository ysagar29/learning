package org.learn.collections.answers;

import java.util.HashMap;
import java.util.Map;

/** equals/hashCode contract with HashMap, then a key mutated after put. */
public class MutableKeyPutAndGet {

    public static void main(String[] args) {
        Map<Emp, Integer> map = new HashMap<>();

        Emp e1 = new Emp(1, "A");
        Emp e2 = new Emp(1, "A");
        System.out.println(e1.hashCode() == e2.hashCode());
        System.out.println(e1.equals(e2));

        map.put(e1, 10);
        map.put(e2, 20);
        System.out.println(map.size());
        System.out.println(map.get(e2));

        map.put(e1, 30);
        e1.setId(11);                          // hashCode changes
        System.out.println(map.get(e1));       // null, entry is stuck in the old bucket
        System.out.println(map.size());
    }
}
