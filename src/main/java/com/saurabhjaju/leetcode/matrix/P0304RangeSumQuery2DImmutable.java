package com.saurabhjaju.leetcode.matrix;

/**
 * LeetCode 304. Range Sum Query 2D - Immutable (Medium) - Matrix
 * Problem: https://leetcode.com/problems/range-sum-query-2d-immutable/
 *
 * Approach (original explanation):
 * Build a 2-D prefix table where each cell holds the sum of the
 * rectangle from the origin to that cell. A query rectangle is then
 * answered by inclusion-exclusion over four prefix values.
 *
 * Time: O(1) per query
 * Space: O(m * n)
 */
public class P0304RangeSumQuery2DImmutable {

    private final int[][] prefix;

    public P0304RangeSumQuery2DImmutable(int[][] matrix) {
        int m = matrix.length;
        int n = m == 0 ? 0 : matrix[0].length;
        prefix = new int[m + 1][n + 1];
        for (int i = 0; i < m; i++) {
            int rowSum = 0;
            for (int j = 0; j < n; j++) {
                rowSum += matrix[i][j];
                prefix[i + 1][j + 1] = prefix[i][j + 1] + rowSum;
            }
        }
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        return prefix[row2 + 1][col2 + 1] - prefix[row1][col2 + 1]
                - prefix[row2 + 1][col1] + prefix[row1][col1];
    }
}
