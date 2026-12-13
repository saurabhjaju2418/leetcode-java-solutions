package com.saurabhjaju.leetcode.bitmanipulation;

/**
 * LeetCode 137. Single Number II (Medium) - Bit Manipulation
 * Problem: https://leetcode.com/problems/single-number-ii/
 *
 * Approach (original explanation):
 * Count how many times each bit position is set across all numbers; bits
 * belonging to values that appear three times give counts divisible by three.
 * The leftover remainder in each position rebuilds the one value that appears
 * only once.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0137SingleNumberII {
    public int singleNumber(int[] nums) {
        int result = 0;
        for (int bit = 0; bit < 32; bit++) {
            int count = 0;
            for (int num : nums) {
                count += (num >> bit) & 1;
            }
            if (count % 3 != 0) {
                result |= (1 << bit);
            }
        }
        return result;
    }
}
