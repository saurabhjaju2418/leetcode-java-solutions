package com.saurabhjaju.leetcode.arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 350. Intersection of Two Arrays II (Easy) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/intersection-of-two-arrays-ii/
 *
 * Approach (original explanation):
 * Count how often each value occurs in the first array. Scanning the
 * second array, take a value only while its remaining count is
 * positive, decrementing as we go, so multiplicities are respected.
 *
 * Time: O(n + m)
 * Space: O(n)
 */
public class P0350IntersectionOfTwoArraysII {
    public int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int x : nums1) {
            counts.merge(x, 1, Integer::sum);
        }
        List<Integer> common = new ArrayList<>();
        for (int x : nums2) {
            int left = counts.getOrDefault(x, 0);
            if (left > 0) {
                common.add(x);
                counts.put(x, left - 1);
            }
        }
        int[] result = new int[common.size()];
        for (int i = 0; i < result.length; i++) {
            result[i] = common.get(i);
        }
        return result;
    }
}
