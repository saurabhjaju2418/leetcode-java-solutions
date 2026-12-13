package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 279. Perfect Squares (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/perfect-squares/
 *
 * Approach (original explanation):
 * Let dp[x] be the fewest perfect squares summing to x. For each x
 * try every square s <= x as the last term: dp[x] = 1 + min(dp[x - s]).
 * Filling dp from 0 upward means every smaller value is already final
 * when it is read.
 *
 * Time: O(n * sqrt(n))
 * Space: O(n)
 */
public class P0279PerfectSquares {

    public int numSquares(int n) {
        int[] dp = new int[n + 1];
        for (int x = 1; x <= n; x++) {
            int best = x;
            for (int s = 1; s * s <= x; s++) {
                best = Math.min(best, dp[x - s * s] + 1);
            }
            dp[x] = best;
        }
        return dp[n];
    }
}
