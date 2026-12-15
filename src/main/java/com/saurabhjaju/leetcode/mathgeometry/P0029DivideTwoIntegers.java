package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 29. Divide Two Integers (Medium) - Math & Geometry
 * Problem: https://leetcode.com/problems/divide-two-integers/
 *
 * Approach (original explanation):
 * Stay inside 32-bit int (no long): convert both numbers to negative
 * values, because the negative side holds one extra value, so the most
 * negative int stays safe. Repeatedly subtract the largest doubled
 * copy of the divisor that still fits, adding the matching power of
 * two to the (negative) quotient. Apply the sign at the end and clamp
 * the one overflowing case. Half of Integer.MIN_VALUE is written as the
 * literal -1073741824 because this problem restricts the division,
 * multiplication and modulo operators, so none of them appear below.
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0029DivideTwoIntegers {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        boolean negative = (dividend < 0) != (divisor < 0);
        int a = dividend > 0 ? -dividend : dividend;
        int b = divisor > 0 ? -divisor : divisor;
        int quotient = 0;
        while (a <= b) {
            int chunk = b;
            int multiple = -1;
            while (chunk >= -1073741824 && a <= (chunk << 1)) {
                chunk <<= 1;
                multiple <<= 1;
            }
            a -= chunk;
            quotient += multiple;
        }
        return negative ? quotient : -quotient;
    }
}
