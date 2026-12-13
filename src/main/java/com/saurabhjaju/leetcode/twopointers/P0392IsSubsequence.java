package com.saurabhjaju.leetcode.twopointers;

/**
 * LeetCode 392. Is Subsequence (Easy) - Two Pointers
 * Problem: https://leetcode.com/problems/is-subsequence/
 *
 * Approach (original explanation):
 * Walk the longer string once, advancing a pointer in the shorter
 * string whenever the current characters match. If that pointer
 * reaches the end, every character was found in order.
 *
 * Time: O(n + m)
 * Space: O(1)
 */
public class P0392IsSubsequence {
    public boolean isSubsequence(String s, String t) {
        int i = 0;
        for (int j = 0; j < t.length() && i < s.length(); j++) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
        }
        return i == s.length();
    }
}
