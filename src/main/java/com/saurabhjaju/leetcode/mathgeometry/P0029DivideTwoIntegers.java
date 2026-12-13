package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 29. Divide Two Integers (Medium) - Math & Geometry
 * Problem: https://leetcode.com/problems/divide-two-integers/
 *
 * Approach (original explanation):
 * Work with absolute values in long so the most negative int is safe.
 * Repeatedly subtract the largest doubled copy of the divisor that
 * still fits, adding the matching power of two to the quotient. Apply
 * the sign at the end and clamp the one overflowing case.
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0029DivideTwoIntegers {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);
        long quotient = 0;
        while (a >= b) {
            long chunk = b;
            long multiple = 1;
            while (a >= (chunk << 1)) {
                chunk <<= 1;
                multiple <<= 1;
            }
            a -= chunk;
            quotient += multiple;
        }
        boolean negative = (dividend < 0) != (divisor < 0);
        return (int) (negative ? -quotient : quotient);
    }
}
