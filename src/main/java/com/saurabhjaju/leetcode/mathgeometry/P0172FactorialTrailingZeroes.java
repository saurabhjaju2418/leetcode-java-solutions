package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 172. Factorial Trailing Zeroes (Medium) - Math & Geometry
 * Problem: https://leetcode.com/problems/factorial-trailing-zeroes/
 *
 * Approach (original explanation):
 * A trailing zero needs a factor 2 times a factor 5, and factors of 2
 * are plentiful, so count the factors of 5: every multiple of 5 adds
 * one, every multiple of 25 adds another, and so on.
 *
 * Time: O(log_5 n)
 * Space: O(1)
 */
public class P0172FactorialTrailingZeroes {
    public int trailingZeroes(int n) {
        int count = 0;
        while (n > 0) {
            n /= 5;
            count += n;
        }
        return count;
    }
}
