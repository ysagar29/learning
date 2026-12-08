package org.learn.leetcode.answers;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 146. LRU Cache (Medium)
 * https://leetcode.com/problems/lru-cache/
 * Topics: Hash Table, Linked List, Design, Doubly-Linked List
 */
public class LRUCache {

    // Concepts: HashMap for O(1) lookup + doubly linked list (sentinel head/tail) ordered by recency.
    private static final class Node {
        final int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> nodes = new HashMap<>();
    private final Node head = new Node(0, 0); // most recently used side
    private final Node tail = new Node(0, 0); // least recently used side

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node node = nodes.get(key);
        if (node == null) {
            return -1;
        }
        moveToFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node node = nodes.get(key);
        if (node != null) {
            node.value = value;
            moveToFront(node);
            return;
        }
        if (nodes.size() == capacity) {
            Node eldest = tail.prev;
            unlink(eldest);
            nodes.remove(eldest.key);
        }
        Node fresh = new Node(key, value);
        nodes.put(key, fresh);
        linkAfterHead(fresh);
    }

    private void moveToFront(Node node) {
        unlink(node);
        linkAfterHead(node);
    }

    private void unlink(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void linkAfterHead(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println("1. get(1): " + cache.get(1));
        cache.put(3, 3);
        System.out.println("2. get(2): " + cache.get(2));
    }
}
