package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 14. Longest Common Prefix (Easy) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/longest-common-prefix/
 *
 * Approach (original explanation):
 * Grow the answer one character at a time using the first word as the
 * template, stopping as soon as any other word runs out or disagrees.
 *
 * Time: O(n * m)
 * Space: O(1)
 */
public class P0014LongestCommonPrefix {
    public String longestCommonPrefix(String[] strs) {
        if (strs.length == 0) {
            return "";
        }
        for (int i = 0; i < strs[0].length(); i++) {
            char c = strs[0].charAt(i);
            for (int j = 1; j < strs.length; j++) {
                if (i >= strs[j].length() || strs[j].charAt(i) != c) {
                    return strs[0].substring(0, i);
                }
            }
        }
        return strs[0];
    }
}
