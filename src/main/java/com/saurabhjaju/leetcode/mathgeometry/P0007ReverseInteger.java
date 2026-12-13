package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 7. Reverse Integer (Medium) - Math & Geometry
 * Problem: https://leetcode.com/problems/reverse-integer/
 *
 * Approach (original explanation):
 * Peel digits off the right and append them to a long accumulator, which
 * naturally preserves the sign. If the reversed value falls outside the
 * 32-bit range, return zero.
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0007ReverseInteger {
    public int reverse(int x) {
        long result = 0;
        while (x != 0) {
            result = result * 10 + x % 10;
            x /= 10;
        }
        if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
            return 0;
        }
        return (int) result;
    }
}
