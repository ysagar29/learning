package org.learn.strings.answers;

public class StringTest {
    public static void main(String[] args) {
        // tested 3x on Java 21
        String a = "java";
        String b = "java";
        String c = new String("java");
        String d = c.intern();
        System.out.println(a == b);        // true
        System.out.println(a == c);        // false
        System.out.println(a.equals(c));   // true
        System.out.println(a == d);        // true
        System.out.println(c == d);        // false

        String e = "ja" + "va";   // a == e -> true  (compile-time constant)
        System.out.println(a == e);
        String p = "ja";
        String f = p + "va";      // a == f -> false (built at runtime)
        System.out.println(a == f);
        System.out.println(a == f.intern());          // true
    }
}
