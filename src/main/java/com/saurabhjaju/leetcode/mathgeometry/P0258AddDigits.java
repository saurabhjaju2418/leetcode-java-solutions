package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 258. Add Digits (Easy) - Math & Geometry
 * Problem: https://leetcode.com/problems/add-digits/
 *
 * Approach (original explanation):
 * Repeated digit sums preserve the value modulo 9, so the final
 * single digit is 1 + (num - 1) % 9 for positive input, with zero
 * mapping to itself. No loop over digits is needed.
 *
 * Time: O(1)
 * Space: O(1)
 */
public class P0258AddDigits {
    public int addDigits(int num) {
        return num == 0 ? 0 : 1 + (num - 1) % 9;
    }
}
