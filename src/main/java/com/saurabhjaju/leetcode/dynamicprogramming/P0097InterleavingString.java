package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 97. Interleaving String (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/interleaving-string/
 *
 * Approach (original explanation):
 * A grid cell (i, j) records whether the first i characters of one string
 * and first j of the other can form the matching prefix of the third. Each
 * cell extends from the left or above when the next character lines up.
 * Only one row of the grid is kept.
 *
 * Time: O(n * m)
 * Space: O(m)
 */
public class P0097InterleavingString {
    public boolean isInterleave(String s1, String s2, String s3) {
        int n = s1.length();
        int m = s2.length();
        if (n + m != s3.length()) {
            return false;
        }
        boolean[] dp = new boolean[m + 1];
        dp[0] = true;
        for (int j = 1; j <= m; j++) {
            dp[j] = dp[j - 1] && s2.charAt(j - 1) == s3.charAt(j - 1);
        }
        for (int i = 1; i <= n; i++) {
            dp[0] = dp[0] && s1.charAt(i - 1) == s3.charAt(i - 1);
            for (int j = 1; j <= m; j++) {
                char next = s3.charAt(i + j - 1);
                dp[j] = (dp[j] && s1.charAt(i - 1) == next)
                        || (dp[j - 1] && s2.charAt(j - 1) == next);
            }
        }
        return dp[m];
    }
}
