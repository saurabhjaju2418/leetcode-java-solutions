package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 72. Edit Distance (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/edit-distance/
 *
 * Approach (original explanation):
 * The cost of converting one prefix into another either matches the last
 * characters for free or pays one for an insert, delete, or replace, each
 * building on a smaller prefix pair. Keeping a single row plus the diagonal
 * value from the previous row is enough.
 *
 * Time: O(n * m)
 * Space: O(m)
 */
public class P0072EditDistance {
    public int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        int[] dp = new int[m + 1];
        for (int j = 0; j <= m; j++) {
            dp[j] = j;
        }
        for (int i = 1; i <= n; i++) {
            int prevDiag = dp[0];
            dp[0] = i;
            for (int j = 1; j <= m; j++) {
                int saved = dp[j];
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[j] = prevDiag;
                } else {
                    dp[j] = 1 + Math.min(prevDiag, Math.min(dp[j], dp[j - 1]));
                }
                prevDiag = saved;
            }
        }
        return dp[m];
    }
}
