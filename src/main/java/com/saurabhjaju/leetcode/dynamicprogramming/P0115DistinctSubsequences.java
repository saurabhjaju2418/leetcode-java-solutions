package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 115. Distinct Subsequences (Hard) - Dynamic Programming
 * Problem: https://leetcode.com/problems/distinct-subsequences/
 *
 * Approach (original explanation):
 * Scan the source string once while a table counts, for each prefix of the
 * target, how many ways it has been formed so far. When the current source
 * character matches a target character, that prefix gains the count of the
 * prefix before it; scanning the table backwards avoids reusing one source
 * character twice.
 *
 * Time: O(n * m)
 * Space: O(m)
 */
public class P0115DistinctSubsequences {
    public int numDistinct(String s, String t) {
        int m = t.length();
        long[] dp = new long[m + 1];
        dp[0] = 1;
        for (int i = 0; i < s.length(); i++) {
            for (int j = m; j >= 1; j--) {
                if (s.charAt(i) == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                }
            }
        }
        return (int) dp[m];
    }
}
