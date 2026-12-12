package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 377. Combination Sum IV (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/combination-sum-iv/
 *
 * Approach (original explanation):
 * Order matters here, so build by total: the number of sequences reaching a sum is the sum
 * over each last choice of the ways to reach the remainder. Filling totals upward reuses
 * every smaller answer.
 *
 * Time: O(target * n)
 * Space: O(target)
 */
public class P0377CombinationSumIV {
    public int combinationSum4(int[] nums, int target) {
        int[] ways = new int[target + 1];
        ways[0] = 1;
        for (int sum = 1; sum <= target; sum++) {
            for (int v : nums) {
                if (v <= sum) {
                    ways[sum] += ways[sum - v];
                }
            }
        }
        return ways[target];
    }
}
