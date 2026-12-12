package com.saurabhjaju.leetcode.matrix;

/**
 * LeetCode 48. Rotate Image (Medium) - Matrix
 * Problem: https://leetcode.com/problems/rotate-image/
 *
 * Approach (original explanation):
 * Transposing across the main diagonal and then reversing each row composes into a quarter
 * turn clockwise. Both steps swap in place, so no second matrix is needed.
 *
 * Time: O(n^2)
 * Space: O(1)
 */
public class P0048RotateImage {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for (int r = 0; r < n; r++) {
            for (int c = r + 1; c < n; c++) {
                int tmp = matrix[r][c];
                matrix[r][c] = matrix[c][r];
                matrix[c][r] = tmp;
            }
        }
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n / 2; c++) {
                int tmp = matrix[r][c];
                matrix[r][c] = matrix[r][n - 1 - c];
                matrix[r][n - 1 - c] = tmp;
            }
        }
    }
}
