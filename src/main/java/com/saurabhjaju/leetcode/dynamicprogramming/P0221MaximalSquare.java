package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 221. Maximal Square (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/maximal-square/
 *
 * Approach (original explanation):
 * The largest all-ones square ending at a cell is one plus the smallest of\n * the squares ending above, left, and diagonally above-left, because all\n * three neighbours must support the extra row and column. One rolling row\n * plus the saved diagonal is enough state.
 *
 * Time: O(m * n)
 * Space: O(n)
 */
public class P0221MaximalSquare {
    public int maximalSquare(char[][] matrix) {
        int cols = matrix[0].length;
        int[] dp = new int[cols + 1];
        int best = 0;
        for (char[] row : matrix) {
            int diagonal = 0;
            for (int j = 1; j <= cols; j++) {
                int above = dp[j];
                if (row[j - 1] == '1') {
                    dp[j] = 1 + Math.min(diagonal, Math.min(dp[j], dp[j - 1]));
                    best = Math.max(best, dp[j]);
                } else {
                    dp[j] = 0;
                }
                diagonal = above;
            }
        }
        return best * best;
    }
}
