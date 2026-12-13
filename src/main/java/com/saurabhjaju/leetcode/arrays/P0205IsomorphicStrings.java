package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 205. Isomorphic Strings (Easy) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/isomorphic-strings/
 *
 * Approach (original explanation):
 * Record, for each character in both strings, the position where it
 * was last seen. The strings match in structure exactly when those
 * last-seen positions agree at every index.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0205IsomorphicStrings {
    public boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] seenS = new int[256];
        int[] seenT = new int[256];
        for (int i = 0; i < s.length(); i++) {
            if (seenS[s.charAt(i)] != seenT[t.charAt(i)]) {
                return false;
            }
            seenS[s.charAt(i)] = i + 1;
            seenT[t.charAt(i)] = i + 1;
        }
        return true;
    }
}
