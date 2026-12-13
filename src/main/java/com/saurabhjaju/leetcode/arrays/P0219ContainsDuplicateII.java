package com.saurabhjaju.leetcode.arrays;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 219. Contains Duplicate II (Easy) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/contains-duplicate-ii/
 *
 * Approach (original explanation):
 * Remember the most recent index of each value. If a value reappears within\n * k positions of its last sighting, the pair qualifies; otherwise refresh\n * the stored index and keep scanning.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0219ContainsDuplicateII {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> lastSeen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer previous = lastSeen.put(nums[i], i);
            if (previous != null && i - previous <= k) {
                return true;
            }
        }
        return false;
    }
}
