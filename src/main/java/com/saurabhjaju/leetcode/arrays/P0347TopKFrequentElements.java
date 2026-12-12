package com.saurabhjaju.leetcode.arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 347. Top K Frequent Elements (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/top-k-frequent-elements/
 *
 * Approach (original explanation):
 * First count how often each value appears. Then place values into buckets indexed by
 * their frequency, because no frequency can exceed the array length, and read buckets from
 * high to low until k values are collected.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0347TopKFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) {
            freq.merge(n, 1, Integer::sum);
        }
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i <= nums.length; i++) {
            buckets.add(new ArrayList<>());
        }
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            buckets.get(e.getValue()).add(e.getKey());
        }
        int[] result = new int[k];
        int idx = 0;
        for (int f = buckets.size() - 1; f >= 0 && idx < k; f--) {
            for (int value : buckets.get(f)) {
                if (idx < k) {
                    result[idx++] = value;
                }
            }
        }
        return result;
    }
}
