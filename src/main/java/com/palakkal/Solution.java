package com.palakkal;

import java.util.HashMap;

public class Solution {

    static class Node {
        int key, value;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final HashMap<Integer, Node> map;
    private final Node head, tail;

    public Solution(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();

        // Dummy nodes for easy handling
        head = new Node(0, 0);
        tail = new Node(0, 0);

        head.next = tail;
        tail.prev = head;
    }

    // Remove node from list
    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // Insert node right after head (MRU position)
    private void insert(Node node) {
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }

    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        // Move to head (mark as recently used)
        remove(node);
        insert(node);

        return node.value;
    }

    public void set(int key, int value) {
        if (map.containsKey(key)) {
            // Update value and move to head
            Node node = map.get(key);
            node.value = value;

            remove(node);
            insert(node);
        } else {
            if (map.size() == capacity) {
                // Remove LRU node (tail.prev)
                Node lru = tail.prev;
                remove(lru);
                map.remove(lru.key);
            }

            Node newNode = new Node(key, value);
            insert(newNode);
            map.put(key, newNode);
        }
    }
}