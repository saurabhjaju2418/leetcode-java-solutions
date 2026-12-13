package com.saurabhjaju.leetcode.arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * LeetCode 380. Insert Delete GetRandom O(1) (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/insert-delete-getrandom-o1/
 *
 * Approach (original explanation):
 * Keep values in a list for uniform random picks and a map from value to
 * its list slot. Deleting swaps the last value into the freed slot, so every
 * operation touches only a constant number of entries.
 *
 * Time: O(1) average per operation
 * Space: O(n)
 */
public class P0380InsertDeleteGetRandomO1 {
    private final List<Integer> values = new ArrayList<>();
    private final Map<Integer, Integer> indexOf = new HashMap<>();
    private final Random random = new Random();

    public boolean insert(int val) {
        if (indexOf.containsKey(val)) {
            return false;
        }
        indexOf.put(val, values.size());
        values.add(val);
        return true;
    }

    public boolean remove(int val) {
        Integer idx = indexOf.remove(val);
        if (idx == null) {
            return false;
        }
        int last = values.remove(values.size() - 1);
        if (idx < values.size()) {
            values.set(idx, last);
            indexOf.put(last, idx);
        }
        return true;
    }

    public int getRandom() {
        return values.get(random.nextInt(values.size()));
    }
}
