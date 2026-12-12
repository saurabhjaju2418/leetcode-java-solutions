package com.saurabhjaju.leetcode.bitmanipulation;

/**
 * LeetCode 190. Reverse Bits (Easy) - Bit Manipulation
 * Problem: https://leetcode.com/problems/reverse-bits/
 *
 * Approach (original explanation):
 * Peel bits off the right of the input one at a time and append each to the right of the
 * result after shifting the result left. After thirty-two rounds the bit order is fully
 * mirrored.
 *
 * Time: O(1)
 * Space: O(1)
 */
public class P0190ReverseBits {
    public int reverseBits(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            result = (result << 1) | (n & 1);
            n >>>= 1;
        }
        return result;
    }
}
