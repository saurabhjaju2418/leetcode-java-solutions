package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 329. Longest Increasing Path in a Matrix (Hard) - Dynamic Programming
 * Problem: https://leetcode.com/problems/longest-increasing-path-in-a-matrix/
 *
 * Approach (original explanation):
 * From any cell the best increasing walk only moves to strictly larger
 * neighbours, so it can never cycle. A depth-first search with memoisation
 * computes each cell's longest onward path once and reuses it everywhere.
 *
 * Time: O(m * n)
 * Space: O(m * n)
 */
public class P0329LongestIncreasingPathInAMatrix {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int longestIncreasingPath(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] memo = new int[rows][cols];
        int best = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                best = Math.max(best, dfs(matrix, r, c, memo));
            }
        }
        return best;
    }

    private int dfs(int[][] matrix, int r, int c, int[][] memo) {
        if (memo[r][c] != 0) {
            return memo[r][c];
        }
        int best = 1;
        for (int[] d : DIRS) {
            int nr = r + d[0];
            int nc = c + d[1];
            if (nr >= 0 && nr < matrix.length && nc >= 0 && nc < matrix[0].length
                    && matrix[nr][nc] > matrix[r][c]) {
                best = Math.max(best, 1 + dfs(matrix, nr, nc, memo));
            }
        }
        memo[r][c] = best;
        return best;
    }
}
