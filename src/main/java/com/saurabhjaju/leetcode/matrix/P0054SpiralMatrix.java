package com.saurabhjaju.leetcode.matrix;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 54. Spiral Matrix (Medium) - Matrix
 * Problem: https://leetcode.com/problems/spiral-matrix/
 *
 * Approach (original explanation):
 * Keep four boundaries for the unvisited rectangle and walk its top, right, bottom, and
 * left edges in turn. Shrinking the matching boundary after each edge peels the matrix
 * layer by layer.
 *
 * Time: O(m * n)
 * Space: O(1) extra
 */
public class P0054SpiralMatrix {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) {
                result.add(matrix[top][c]);
            }
            top++;
            for (int r = top; r <= bottom; r++) {
                result.add(matrix[r][right]);
            }
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--) {
                    result.add(matrix[bottom][c]);
                }
                bottom--;
            }
            if (left <= right) {
                for (int r = bottom; r >= top; r--) {
                    result.add(matrix[r][left]);
                }
                left++;
            }
        }
        return result;
    }
}
