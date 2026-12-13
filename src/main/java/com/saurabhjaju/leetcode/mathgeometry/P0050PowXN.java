package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 50. Pow(x, n) (Medium) - Math & Geometry
 * Problem: https://leetcode.com/problems/powx-n/
 *
 * Approach (original explanation):
 * Binary exponentiation: square the base each step and multiply it into
 * the result whenever the current exponent bit is set, halving the
 * exponent as we go. A negative exponent is handled by inverting the base
 * first, widening the exponent to a long so the most negative int is safe.
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0050PowXN {
    public double myPow(double x, int n) {
        long exp = n;
        if (exp < 0) {
            x = 1.0 / x;
            exp = -exp;
        }
        double result = 1.0;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                result *= x;
            }
            x *= x;
            exp >>= 1;
        }
        return result;
    }
}
