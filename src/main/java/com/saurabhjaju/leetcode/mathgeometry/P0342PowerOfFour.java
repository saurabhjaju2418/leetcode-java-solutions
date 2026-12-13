package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 342. Power of Four (Easy) - Math & Geometry
 * Problem: https://leetcode.com/problems/power-of-four/
 *
 * Approach (original explanation):
 * A power of four is first a power of two, so exactly one bit is set.
 * That single bit must sit on an even position (0, 2, 4, ...), which
 * the mask 0x55555555 captures in one test.
 *
 * Time: O(1)
 * Space: O(1)
 */
public class P0342PowerOfFour {
    public boolean isPowerOfFour(int n) {
        return n > 0 && (n & (n - 1)) == 0 && (n & 0x55555555) != 0;
    }
}
