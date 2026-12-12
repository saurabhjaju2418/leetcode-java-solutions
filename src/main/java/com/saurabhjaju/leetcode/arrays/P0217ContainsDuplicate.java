package com.saurabhjaju.leetcode.arrays;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 217. Contains Duplicate (Easy) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/contains-duplicate/
 *
 * Approach (original explanation):
 * Walk the array once and insert each value into a hash set. If insertion reports the
 * value was already present, a duplicate exists; otherwise the whole scan finishes with
 * all values distinct.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0217ContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int n : nums) {
            if (!seen.add(n)) {
                return true;
            }
        }
        return false;
    }
}
