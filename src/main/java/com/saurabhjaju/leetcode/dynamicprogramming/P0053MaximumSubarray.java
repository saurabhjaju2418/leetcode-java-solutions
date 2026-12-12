package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 53. Maximum Subarray (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/maximum-subarray/
 *
 * Approach (original explanation):
 * A running sum only helps while it stays positive, so restart it at the current value
 * whenever it would drag the total down. Track the best running sum seen; that is the
 * largest contiguous block.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0053MaximumSubarray {
    public int maxSubArray(int[] nums) {
        int best = nums[0];
        int running = nums[0];
        for (int i = 1; i < nums.length; i++) {
            running = Math.max(nums[i], running + nums[i]);
            best = Math.max(best, running);
        }
        return best;
    }
}
