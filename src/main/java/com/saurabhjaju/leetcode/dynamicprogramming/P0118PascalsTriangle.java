package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 118. Pascal's Triangle (Easy) - Dynamic Programming
 * Problem: https://leetcode.com/problems/pascals-triangle/
 *
 * Approach (original explanation):
 * Build row by row: each row starts and ends with 1, and every inner
 * entry is the sum of the two entries above it in the previous row.
 *
 * Time: O(n^2)
 * Space: O(n^2)
 */
public class P0118PascalsTriangle {
    public java.util.List<java.util.List<Integer>> generate(int numRows) {
        java.util.List<java.util.List<Integer>> triangle = new java.util.ArrayList<>();
        for (int r = 0; r < numRows; r++) {
            java.util.List<Integer> row = new java.util.ArrayList<>();
            for (int c = 0; c <= r; c++) {
                if (c == 0 || c == r) {
                    row.add(1);
                } else {
                    java.util.List<Integer> prev = triangle.get(r - 1);
                    row.add(prev.get(c - 1) + prev.get(c));
                }
            }
            triangle.add(row);
        }
        return triangle;
    }
}
