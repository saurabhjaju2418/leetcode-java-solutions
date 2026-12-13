package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 120. Triangle (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/triangle/
 *
 * Approach (original explanation):
 * Work from the bottom row upward, keeping for each position the cheapest
 * total of a path starting there. A position can step to the two entries below
 * it, so its best total is its own value plus the smaller of those two totals,
 * and the apex ends up holding the answer.
 *
 * Time: O(n^2)
 * Space: O(n)
 */
public class P0120Triangle {
    public int minimumTotal(
            java.util.List<java.util.List<Integer>> triangle) {
        int n = triangle.size();
        int[] dp = new int[n + 1];
        for (int row = n - 1; row >= 0; row--) {
            for (int col = 0; col <= row; col++) {
                dp[col] = triangle.get(row).get(col)
                        + Math.min(dp[col], dp[col + 1]);
            }
        }
        return dp[0];
    }
}
