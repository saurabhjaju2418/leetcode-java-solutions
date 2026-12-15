package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 50. Pow(x, n) (Medium) - Math & Geometry
 * Problem: https://leetcode.com/problems/powx-n/
 *
 * Approach (original explanation):
 * Binary exponentiation: square the base each step and multiply it into
 * the result whenever the current exponent bit is set, halving the
 * exponent as we go. For a negative exponent, compute with the absolute
 * exponent (widened to a long so the most negative int is safe) and invert
 * the final result only. Inverting the base first loses precision when
 * |x| is very close to 1 and |n| is huge: 1/x rounds once, then that error
 * is raised to the |n| power (LeetCode case x=-0.9999999968539456,
 * n=-1669585506 gave 191.06373 instead of 191.06370).
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0050PowXN {
    public double myPow(double x, int n) {
        long exp = Math.abs((long) n);
        double result = 1.0;
        double base = x;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                result *= base;
            }
            base *= base;
            exp >>= 1;
        }
        return n < 0 ? 1.0 / result : result;
    }
}
