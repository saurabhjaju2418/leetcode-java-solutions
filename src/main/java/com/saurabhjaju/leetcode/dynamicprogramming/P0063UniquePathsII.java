package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 63. Unique Paths II (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/unique-paths-ii/
 *
 * Approach (original explanation):
 * Keep one row of path counts. A blocked cell resets its count to zero;
 * otherwise a cell inherits the paths from above (already in the row)
 * plus the paths from the left (just updated).
 *
 * Time: O(m * n)
 * Space: O(n)
 */
public class P0063UniquePathsII {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int cols = obstacleGrid[0].length;
        int[] dp = new int[cols];
        dp[0] = obstacleGrid[0][0] == 0 ? 1 : 0;
        for (int[] row : obstacleGrid) {
            for (int c = 0; c < cols; c++) {
                if (row[c] == 1) {
                    dp[c] = 0;
                } else if (c > 0) {
                    dp[c] += dp[c - 1];
                }
            }
        }
        return dp[cols - 1];
    }
}
