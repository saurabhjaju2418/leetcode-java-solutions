package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 10. Regular Expression Matching (Hard) - Dynamic Programming
 * Problem: https://leetcode.com/problems/regular-expression-matching/
 *
 * Approach (original explanation):
 * A table over text and pattern prefixes records which pairs match. A plain
 * character or dot consumes one of each; a star either skips its preceding
 * element entirely or, when that element matches the current text
 * character, consumes one more text character while staying on the star.
 *
 * Time: O(n * m)
 * Space: O(n * m)
 */
public class P0010RegularExpressionMatching {
    public boolean isMatch(String s, String p) {
        int n = s.length();
        int m = p.length();
        boolean[][] dp = new boolean[n + 1][m + 1];
        dp[0][0] = true;
        for (int j = 2; j <= m; j++) {
            if (p.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 2];
            }
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                char pc = p.charAt(j - 1);
                if (pc == '*') {
                    dp[i][j] = dp[i][j - 2];
                    char prev = p.charAt(j - 2);
                    if (prev == '.' || prev == s.charAt(i - 1)) {
                        dp[i][j] = dp[i][j] || dp[i - 1][j];
                    }
                } else if (pc == '.' || pc == s.charAt(i - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                }
            }
        }
        return dp[n][m];
    }
}
