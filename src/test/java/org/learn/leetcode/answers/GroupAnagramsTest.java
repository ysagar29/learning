package org.learn.leetcode.answers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class GroupAnagramsTest {

    @Test
    void example() {
        assertEquals(
                List.of(List.of("eat", "tea", "ate"), List.of("tan", "nat"), List.of("bat")),
                GroupAnagrams.groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));
    }

    @Test
    void emptyStringAndSingleLetter() {
        assertEquals(List.of(List.of("")), GroupAnagrams.groupAnagrams(new String[]{""}));
        assertEquals(List.of(List.of("a")), GroupAnagrams.groupAnagrams(new String[]{"a"}));
    }

    @Test
    void noAnagrams() {
        assertEquals(
                List.of(List.of("ab"), List.of("cd")),
                GroupAnagrams.groupAnagrams(new String[]{"ab", "cd"}));
    }
}
