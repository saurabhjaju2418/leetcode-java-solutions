package com.saurabhjaju.leetcode.matrix;

/**
 * LeetCode 59. Spiral Matrix II (Medium) - Matrix
 * Problem: https://leetcode.com/problems/spiral-matrix-ii/
 *
 * Approach (original explanation):
 * Walk the four shrinking boundaries (top, bottom, left, right), writing the next
 * number into each cell along the top row, right column, bottom row, then left
 * column, and pull each boundary inward after its side is filled.
 *
 * Time: O(n^2)
 * Space: O(1) extra
 */
public class P0059SpiralMatrixII {
    public int[][] generateMatrix(int n) {
        int[][] matrix = new int[n][n];
        int value = 1;
        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = n - 1;
        while (value <= n * n) {
            for (int col = left; col <= right; col++) {
                matrix[top][col] = value++;
            }
            top++;
            for (int row = top; row <= bottom; row++) {
                matrix[row][right] = value++;
            }
            right--;
            for (int col = right; col >= left; col--) {
                matrix[bottom][col] = value++;
            }
            bottom--;
            for (int row = bottom; row >= top; row--) {
                matrix[row][left] = value++;
            }
            left++;
        }
        return matrix;
    }
}
