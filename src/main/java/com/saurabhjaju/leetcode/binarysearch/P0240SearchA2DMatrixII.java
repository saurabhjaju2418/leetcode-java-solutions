package com.saurabhjaju.leetcode.binarysearch;

/**
 * LeetCode 240. Search a 2D Matrix II (Medium) - Binary Search
 * Problem: https://leetcode.com/problems/search-a-2d-matrix-ii/
 *
 * Approach (original explanation):
 * Start at the top-right corner, where moving left shrinks values and
 * moving down grows them. Each comparison discards a whole row or a
 * whole column, so the walk crosses the grid at most once per side.
 *
 * Time: O(m + n)
 * Space: O(1)
 */
public class P0240SearchA2DMatrixII {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = 0;
        int col = matrix[0].length - 1;
        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == target) {
                return true;
            }
            if (matrix[row][col] > target) {
                col--;
            } else {
                row++;
            }
        }
        return false;
    }
}
