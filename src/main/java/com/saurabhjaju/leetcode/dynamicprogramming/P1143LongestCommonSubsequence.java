package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 1143. Longest Common Subsequence (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/longest-common-subsequence/
 *
 * Approach (original explanation):
 * Compare prefixes of the two strings: matching end characters extend the best answer for
 * the shorter prefixes by one, while mismatches carry forward the better of dropping a
 * character from either side. Two rows suffice because each cell only needs the row above
 * and the current row.
 *
 * Time: O(n * m)
 * Space: O(m)
 */
public class P1143LongestCommonSubsequence {
    public int longestCommonSubsequence(String text1, String text2) {
        int[] prev = new int[text2.length() + 1];
        int[] current = new int[text2.length() + 1];
        for (int i = 1; i <= text1.length(); i++) {
            for (int j = 1; j <= text2.length(); j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    current[j] = prev[j - 1] + 1;
                } else {
                    current[j] = Math.max(prev[j], current[j - 1]);
                }
            }
            int[] temp = prev;
            prev = current;
            current = temp;
        }
        return prev[text2.length()];
    }
}
