package com.saurabhjaju.leetcode.arrays;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 349. Intersection of Two Arrays (Easy) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/intersection-of-two-arrays/
 *
 * Approach (original explanation):
 * Put the first array in a set, then collect values of the second
 * array that appear in it, removing each hit so duplicates in the
 * second array cannot repeat in the answer.
 *
 * Time: O(n + m)
 * Space: O(n)
 */
public class P0349IntersectionOfTwoArrays {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums1) {
            seen.add(x);
        }
        Set<Integer> common = new HashSet<>();
        for (int x : nums2) {
            if (seen.contains(x)) {
                common.add(x);
            }
        }
        int[] result = new int[common.size()];
        int i = 0;
        for (int x : common) {
            result[i++] = x;
        }
        return result;
    }
}
