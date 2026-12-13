package com.saurabhjaju.leetcode.linkedlist;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * LeetCode 146. LRU Cache (Medium) - Linked List
 * Problem: https://leetcode.com/problems/lru-cache/
 *
 * Approach (original explanation):
 * An access-ordered LinkedHashMap is a hash table threaded through a doubly
 * linked list: every get or put moves the entry to the newest end, and the
 * eldest entry is evicted automatically once capacity is exceeded.
 *
 * Time: O(1) per operation
 * Space: O(capacity)
 */
public class P0146LruCache {
    private final LinkedHashMap<Integer, Integer> cache;

    public P0146LruCache(int capacity) {
        this.cache = new LinkedHashMap<>(capacity, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
                return size() > capacity;
            }
        };
    }

    public int get(int key) {
        return cache.getOrDefault(key, -1);
    }

    public void put(int key, int value) {
        cache.put(key, value);
    }
}
