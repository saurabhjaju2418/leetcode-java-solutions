package com.saurabhjaju.leetcode.arrays;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1. Two Sum (Easy) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/two-sum/
 *
 * Approach (original explanation):
 * Scan once while remembering each value and its index in a hash map. For the current
 * value, the needed partner is the target minus that value, so a map hit immediately gives
 * both indices.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0001TwoSum {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            Integer j = seen.get(need);
            if (j != null) {
                return new int[] {j, i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }
}
