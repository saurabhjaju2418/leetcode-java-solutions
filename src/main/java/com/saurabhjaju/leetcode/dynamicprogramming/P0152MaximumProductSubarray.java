package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 152. Maximum Product Subarray (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/maximum-product-subarray/
 *
 * Approach (original explanation):
 * A negative value flips the largest product into the smallest, so carry both extremes of
 * the subarray ending at each position. Each step extends or restarts both, and the answer
 * is the best maximum seen.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0152MaximumProductSubarray {
    public int maxProduct(int[] nums) {
        int best = nums[0];
        int maxEnding = nums[0];
        int minEnding = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int v = nums[i];
            int newMax = Math.max(v, Math.max(maxEnding * v, minEnding * v));
            int newMin = Math.min(v, Math.min(maxEnding * v, minEnding * v));
            maxEnding = newMax;
            minEnding = newMin;
            best = Math.max(best, maxEnding);
        }
        return best;
    }
}
