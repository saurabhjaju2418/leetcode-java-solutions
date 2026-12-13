package com.saurabhjaju.leetcode.slidingwindow;

/**
 * LeetCode 209. Minimum Size Subarray Sum (Medium) - Sliding Window
 * Problem: https://leetcode.com/problems/minimum-size-subarray-sum/
 *
 * Approach (original explanation):
 * Grow a window on the right and, while its sum reaches the target,
 * record its length and shrink it from the left. Each index enters
 * and leaves the window at most once.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0209MinimumSizeSubarraySum {
    public int minSubArrayLen(int target, int[] nums) {
        int best = Integer.MAX_VALUE;
        int sum = 0;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                best = Math.min(best, right - left + 1);
                sum -= nums[left++];
            }
        }
        return best == Integer.MAX_VALUE ? 0 : best;
    }
}
