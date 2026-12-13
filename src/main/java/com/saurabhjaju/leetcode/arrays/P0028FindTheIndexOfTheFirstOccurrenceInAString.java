package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 28. Find the Index of the First Occurrence in a String (Easy) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/
 *
 * Approach (original explanation):
 * Precompute for the needle how much of a partial match survives a
 * mismatch (the KMP prefix function), so the text pointer never moves
 * backwards and the scan stays linear.
 *
 * Time: O(n + m)
 * Space: O(m)
 */
public class P0028FindTheIndexOfTheFirstOccurrenceInAString {
    public int strStr(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();
        if (m == 0) {
            return 0;
        }
        int[] lps = new int[m];
        for (int i = 1, len = 0; i < m;) {
            if (needle.charAt(i) == needle.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                i++;
            }
        }
        for (int i = 0, j = 0; i < n;) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
                if (j == m) {
                    return i - m;
                }
            } else if (j > 0) {
                j = lps[j - 1];
            } else {
                i++;
            }
        }
        return -1;
    }
}
