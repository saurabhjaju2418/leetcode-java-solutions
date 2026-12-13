package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 343. Integer Break (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/integer-break/
 *
 * Approach (original explanation):
 * Breaking a part into 3s grows the product fastest, 2s are the next
 * best filler, and a leftover 1 should merge with a 3 to make 2+2.
 * So peel off 3s while the remainder stays above 4, then multiply
 * by the remainder itself.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0343IntegerBreak {
    public int integerBreak(int n) {
        if (n <= 3) {
            return n - 1;
        }
        int product = 1;
        while (n > 4) {
            product *= 3;
            n -= 3;
        }
        return product * n;
    }
}
