package com.saurabhjaju.leetcode.binarysearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 981. Time Based Key-Value Store (Medium) - Binary Search
 * Problem: https://leetcode.com/problems/time-based-key-value-store/
 *
 * Approach (original explanation):
 * Timestamps for each key arrive in increasing order, so each key keeps an append-only
 * list of timestamp and value pairs. A lookup binary-searches that list for the latest
 * entry at or before the requested time.
 *
 * Time: O(log n) per get
 * Space: O(n)
 */
public class P0981TimeBasedKeyValueStore {
    private final Map<String, List<int[]>> timesByKey = new HashMap<>();
    private final Map<String, List<String>> valuesByKey = new HashMap<>();

    public P0981TimeBasedKeyValueStore() {
    }

    public void set(String key, String value, int timestamp) {
        timesByKey.computeIfAbsent(key, k -> new ArrayList<>())
                .add(new int[] {timestamp});
        valuesByKey.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
    }

    public String get(String key, int timestamp) {
        List<int[]> times = timesByKey.get(key);
        if (times == null) {
            return "";
        }
        int lo = 0;
        int hi = times.size() - 1;
        int best = -1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (times.get(mid)[0] <= timestamp) {
                best = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return best < 0 ? "" : valuesByKey.get(key).get(best);
    }
}
