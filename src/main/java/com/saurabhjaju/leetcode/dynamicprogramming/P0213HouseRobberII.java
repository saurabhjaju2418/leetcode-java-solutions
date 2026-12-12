package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 213. House Robber II (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/house-robber-ii/
 *
 * Approach (original explanation):
 * The circle only adds one conflict: the first and last houses cannot both be taken.
 * Solving the straight-line version twice, once without the first house and once without
 * the last, covers every legal choice.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0213HouseRobberII {
    public int rob(int[] nums) {
        if (nums.length == 1) {
            return nums[0];
        }
        return Math.max(robRange(nums, 0, nums.length - 2),
                robRange(nums, 1, nums.length - 1));
    }

    private int robRange(int[] nums, int lo, int hi) {
        int prev2 = 0;
        int prev1 = 0;
        for (int i = lo; i <= hi; i++) {
            int current = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }
}
