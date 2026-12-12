package com.saurabhjaju.leetcode.bitmanipulation;

/**
 * LeetCode 268. Missing Number (Easy) - Bit Manipulation
 * Problem: https://leetcode.com/problems/missing-number/
 *
 * Approach (original explanation):
 * XOR-ing every index from zero to n together with every array value cancels each present
 * number with itself. The single value left unpaired is the missing one.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0268MissingNumber {
    public int missingNumber(int[] nums) {
        int xor = nums.length;
        for (int i = 0; i < nums.length; i++) {
            xor ^= i ^ nums[i];
        }
        return xor;
    }
}
