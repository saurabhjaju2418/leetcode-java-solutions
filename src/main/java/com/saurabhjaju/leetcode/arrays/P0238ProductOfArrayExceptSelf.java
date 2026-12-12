package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 238. Product of Array Except Self (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/product-of-array-except-self/
 *
 * Approach (original explanation):
 * The answer at each position is the product of everything to its left times everything to
 * its right. Fill the output with left products in one pass, then sweep from the right
 * carrying a running right product and multiply it in, avoiding division entirely.
 *
 * Time: O(n)
 * Space: O(1) extra
 */
public class P0238ProductOfArrayExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int prefix = 1;
        for (int i = 0; i < n; i++) {
            result[i] = prefix;
            prefix *= nums[i];
        }
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= suffix;
            suffix *= nums[i];
        }
        return result;
    }
}
