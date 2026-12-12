package com.saurabhjaju.leetcode.arrays;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 128. Longest Consecutive Sequence (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/longest-consecutive-sequence/
 *
 * Approach (original explanation):
 * Put all values in a hash set for constant-time membership checks. Only start counting a
 * run at a value whose predecessor is absent, then walk upward; each value is visited as
 * part of one run, keeping the total linear.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0128LongestConsecutiveSequence {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int n : nums) {
            set.add(n);
        }
        int best = 0;
        for (int n : set) {
            if (!set.contains(n - 1)) {
                int length = 1;
                while (set.contains(n + length)) {
                    length++;
                }
                best = Math.max(best, length);
            }
        }
        return best;
    }
}
