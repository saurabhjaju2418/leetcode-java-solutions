package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 263. Ugly Number (Easy) - Math & Geometry
 * Problem: https://leetcode.com/problems/ugly-number/
 *
 * Approach (original explanation):
 * Divide out every factor of 2, 3, and 5. What remains must be 1 for
 * the number to have no other prime factors; non-positive input is
 * rejected up front.
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0263UglyNumber {
    public boolean isUgly(int n) {
        if (n <= 0) {
            return false;
        }
        for (int p : new int[] {2, 3, 5}) {
            while (n % p == 0) {
                n /= p;
            }
        }
        return n == 1;
    }
}
