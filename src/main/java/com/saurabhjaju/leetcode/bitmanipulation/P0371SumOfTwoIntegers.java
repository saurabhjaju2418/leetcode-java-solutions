package com.saurabhjaju.leetcode.bitmanipulation;

/**
 * LeetCode 371. Sum of Two Integers (Medium) - Bit Manipulation
 * Problem: https://leetcode.com/problems/sum-of-two-integers/
 *
 * Approach (original explanation):
 * XOR adds bits without carries and AND shifted left gives exactly the carries. Repeating
 * until no carry remains performs full addition using only bit operations; two's
 * complement makes negatives work unchanged.
 *
 * Time: O(1)
 * Space: O(1)
 */
public class P0371SumOfTwoIntegers {
    public int getSum(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1;
            a = a ^ b;
            b = carry;
        }
        return a;
    }
}
