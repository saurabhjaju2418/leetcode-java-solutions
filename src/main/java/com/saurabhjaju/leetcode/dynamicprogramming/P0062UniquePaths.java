package com.saurabhjaju.leetcode.dynamicprogramming;

import java.util.Arrays;

/**
 * LeetCode 62. Unique Paths (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/unique-paths/
 *
 * Approach (original explanation):
 * Every cell is entered only from above or from the left, so its path count is the sum of
 * those two neighbours. One rolling row is enough because each row only needs the row
 * before it.
 *
 * Time: O(m * n)
 * Space: O(n)
 */
public class P0062UniquePaths {
    public int uniquePaths(int m, int n) {
        int[] row = new int[n];
        Arrays.fill(row, 1);
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                row[j] += row[j - 1];
            }
        }
        return row[n - 1];
    }
}
