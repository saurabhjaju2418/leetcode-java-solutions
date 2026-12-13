package com.saurabhjaju.leetcode.bitmanipulation;

/**
 * LeetCode 201. Bitwise AND of Numbers Range (Medium) - Bit Manipulation
 * Problem: https://leetcode.com/problems/bitwise-and-of-numbers-range/
 *
 * Approach (original explanation):
 * Bits that change anywhere inside the range AND to zero. Shift both ends
 * right until they agree; that common prefix, shifted back, is the answer.
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0201BitwiseAndOfNumbersRange {
    public int rangeBitwiseAnd(int left, int right) {
        int shift = 0;
        while (left < right) {
            left >>= 1;
            right >>= 1;
            shift++;
        }
        return left << shift;
    }
}
