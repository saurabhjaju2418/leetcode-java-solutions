package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 6. Zigzag Conversion (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/zigzag-conversion/
 *
 * Approach (original explanation):
 * Bounce a row pointer down and up between the top and bottom rows,
 * dropping each character into its row bucket, then read the buckets in
 * order.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0006ZigzagConversion {
    public String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }
        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }
        int row = 0;
        int step = 1;
        for (int i = 0; i < s.length(); i++) {
            rows[row].append(s.charAt(i));
            if (row == 0) {
                step = 1;
            } else if (row == numRows - 1) {
                step = -1;
            }
            row += step;
        }
        StringBuilder out = new StringBuilder(s.length());
        for (StringBuilder r : rows) {
            out.append(r);
        }
        return out.toString();
    }
}
