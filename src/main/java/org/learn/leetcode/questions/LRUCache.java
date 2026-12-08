package org.learn.leetcode.questions;

/**
 * LeetCode 146. LRU Cache (Medium)
 * https://leetcode.com/problems/lru-cache/
 * Topics: Hash Table, Linked List, Design, Doubly-Linked List
 */
public class LRUCache {

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println("1. get(1): " + cache.get(1));
        cache.put(3, 3);
        System.out.println("2. get(2): " + cache.get(2));
    }

    // 1. Design a cache with a fixed capacity that evicts the least recently used key when it is full.
    //    Both get and put must run in O(1) average time.
    //
    //    LRUCache(capacity)   create the cache
    //    get(key)             return the value, or -1 if the key is absent; counts as a use
    //    put(key, value)      insert or overwrite; counts as a use; evict the least recently used key if over capacity
    //
    // Input:    put(1,1) put(2,2) get(1) put(3,3) get(2) put(4,4) get(1) get(3) get(4)
    // Expected: get(1)=1, get(2)=-1 (evicted), get(1)=-1 (evicted), get(3)=3, get(4)=4
    public LRUCache(int capacity) {
    }

    public int get(int key) {
        return -1;
    }

    public void put(int key, int value) {
    }
}
