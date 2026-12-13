package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 746. Min Cost Climbing Stairs (Easy) - Dynamic Programming
 * Problem: https://leetcode.com/problems/min-cost-climbing-stairs/
 *
 * Approach (original explanation):
 * The cheapest way to stand on a step is its own cost plus the cheaper of
 * the two steps you could have jumped from. Only the last two values are
 * needed, and the top is one step past the end, reachable from either of
 * the final two steps.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0746MinCostClimbingStairs {
    public int minCostClimbingStairs(int[] cost) {
        int prev2 = cost[0];
        int prev1 = cost[1];
        for (int i = 2; i < cost.length; i++) {
            int cur = cost[i] + Math.min(prev1, prev2);
            prev2 = prev1;
            prev1 = cur;
        }
        return Math.min(prev1, prev2);
    }
}
