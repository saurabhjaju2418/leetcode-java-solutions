package com.saurabhjaju.leetcode.bitmanipulation;

/**
 * LeetCode 260. Single Number III (Medium) - Bit Manipulation
 * Problem: https://leetcode.com/problems/single-number-iii/
 *
 * Approach (original explanation):
 * XOR of everything leaves the XOR of the two singletons, since
 * paired values cancel. Its lowest set bit is a position where the two
 * answers differ, so splitting the array on that bit separates them and
 * XOR within each half recovers each one.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0260SingleNumberIII {
    public int[] singleNumber(int[] nums) {
        int xor = 0;
        for (int n : nums) {
            xor ^= n;
        }
        int bit = xor & -xor;
        int a = 0;
        int b = 0;
        for (int n : nums) {
            if ((n & bit) == 0) {
                a ^= n;
            } else {
                b ^= n;
            }
        }
        return new int[] {a, b};
    }
}
