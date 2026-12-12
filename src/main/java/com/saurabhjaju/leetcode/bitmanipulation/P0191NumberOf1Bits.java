package com.saurabhjaju.leetcode.bitmanipulation;

/**
 * LeetCode 191. Number of 1 Bits (Easy) - Bit Manipulation
 * Problem: https://leetcode.com/problems/number-of-1-bits/
 *
 * Approach (original explanation):
 * Clearing the lowest set bit with n and n minus one removes exactly one 1-bit per step.
 * Counting the steps therefore counts set bits, and the loop runs only as many times as
 * there are ones.
 *
 * Time: O(k) for k set bits
 * Space: O(1)
 */
public class P0191NumberOf1Bits {
    public int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n &= n - 1;
            count++;
        }
        return count;
    }
}
