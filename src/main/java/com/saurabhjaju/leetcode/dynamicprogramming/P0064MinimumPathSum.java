package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 64. Minimum Path Sum (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/minimum-path-sum/
 *
 * Approach (original explanation):
 * Keep one row holding the cheapest cost to reach each column. Every
 * cell adds its own value to the cheaper of coming from above (the
 * stored value) or from the left (the freshly updated neighbour).
 *
 * Time: O(m * n)
 * Space: O(n)
 */
public class P0064MinimumPathSum {
    public int minPathSum(int[][] grid) {
        int cols = grid[0].length;
        int[] dp = new int[cols];
        dp[0] = grid[0][0];
        for (int c = 1; c < cols; c++) {
            dp[c] = dp[c - 1] + grid[0][c];
        }
        for (int r = 1; r < grid.length; r++) {
            dp[0] += grid[r][0];
            for (int c = 1; c < cols; c++) {
                dp[c] = Math.min(dp[c], dp[c - 1]) + grid[r][c];
            }
        }
        return dp[cols - 1];
    }
}
