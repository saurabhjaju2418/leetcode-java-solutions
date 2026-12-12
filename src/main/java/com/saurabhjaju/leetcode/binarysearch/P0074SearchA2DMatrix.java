package com.saurabhjaju.leetcode.binarysearch;

/**
 * LeetCode 74. Search a 2D Matrix (Medium) - Binary Search
 * Problem: https://leetcode.com/problems/search-a-2d-matrix/
 *
 * Approach (original explanation):
 * The row and column ordering means the whole matrix behaves like one sorted array when
 * read row by row. Binary search over a virtual flat index and convert each midpoint back
 * to row and column with division and remainder.
 *
 * Time: O(log(m * n))
 * Space: O(1)
 */
public class P0074SearchA2DMatrix {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int left = 0;
        int right = rows * cols - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int value = matrix[mid / cols][mid % cols];
            if (value == target) {
                return true;
            } else if (value < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }
}
