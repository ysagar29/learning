package org.learn.collections.answers;

import java.util.HashMap;
import java.util.Map;

/** Mutating a key's hashCode after insertion leaves the entry stuck in the old bucket. */
public class MutableKeyInHashMap {

    public static void main(String[] args) {
        Map<Emp, Integer> map = new HashMap<>();

        Emp e1 = new Emp(1, "A");
        Emp e2 = new Emp(1, "A");
        map.put(e1, 10);
        map.put(e2, 20);
        System.out.println(map.size());                  // 1  (e2 replaced e1's value)
        e1.setId(11);                                    // hashCode changes
        System.out.println(map.get(e1));                 // null (looks in the new bucket)
        System.out.println(map.get(new Emp(1, "A")));    // null (equals fails against mutated key)
        map.remove(e1);
        System.out.println(map.size());                  // still 1 -> entry is stuck (leak)
    }
}
