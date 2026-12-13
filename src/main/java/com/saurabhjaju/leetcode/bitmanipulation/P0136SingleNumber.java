package com.saurabhjaju.leetcode.bitmanipulation;

/**
 * LeetCode 136. Single Number (Easy) - Bit Manipulation
 * Problem: https://leetcode.com/problems/single-number/
 *
 * Approach (original explanation):
 * XOR cancels any value that appears twice, so after folding the whole
 * array only the unpaired value remains.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0136SingleNumber {
    public int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num;
        }
        return result;
    }
}
