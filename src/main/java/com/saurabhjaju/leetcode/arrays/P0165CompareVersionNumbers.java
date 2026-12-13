package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 165. Compare Version Numbers (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/compare-version-numbers/
 *
 * Approach (original explanation):
 * Split both versions on dots and compare revision by revision as numbers,
 * which makes leading zeros irrelevant. A missing trailing revision counts
 * as zero, so versions differing only by trailing zeros are equal.
 *
 * Time: O(n + m)
 * Space: O(n + m)
 */
public class P0165CompareVersionNumbers {
    public int compareVersion(String version1, String version2) {
        String[] a = version1.split("\\.");
        String[] b = version2.split("\\.");
        int len = Math.max(a.length, b.length);
        for (int i = 0; i < len; i++) {
            int x = i < a.length ? Integer.parseInt(a[i]) : 0;
            int y = i < b.length ? Integer.parseInt(b[i]) : 0;
            if (x != y) {
                return x < y ? -1 : 1;
            }
        }
        return 0;
    }
}
