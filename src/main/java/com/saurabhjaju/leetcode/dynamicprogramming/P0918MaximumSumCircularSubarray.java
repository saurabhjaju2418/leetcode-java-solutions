package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 918. Maximum Sum Circular Subarray (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/maximum-sum-circular-subarray/
 *
 * Approach (original explanation):
 * The best wrapping subarray is the whole array minus the worst
 * non-wrapping subarray, so track both the maximum and minimum
 * Kadane running sums in one pass. If every value is negative the
 * wrapping candidate would be empty, so the plain maximum wins.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0918MaximumSumCircularSubarray {
    public int maxSubarraySumCircular(int[] nums) {
        int total = 0;
        int best = nums[0];
        int worst = nums[0];
        int maxEnding = 0;
        int minEnding = 0;
        for (int value : nums) {
            total += value;
            maxEnding = Math.max(maxEnding + value, value);
            best = Math.max(best, maxEnding);
            minEnding = Math.min(minEnding + value, value);
            worst = Math.min(worst, minEnding);
        }
        return best > 0 ? Math.max(best, total - worst) : best;
    }
}
