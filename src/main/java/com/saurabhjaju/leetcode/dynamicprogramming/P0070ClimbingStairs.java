package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 70. Climbing Stairs (Easy) - Dynamic Programming
 * Problem: https://leetcode.com/problems/climbing-stairs/
 *
 * Approach (original explanation):
 * The ways to reach a step equal the ways to reach the step before it plus the ways to
 * reach two steps before, mirroring the one-step and two-step moves. Only the last two
 * values are needed, so the table collapses to two variables.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0070ClimbingStairs {
    public int climbStairs(int n) {
        int oneStepBack = 1;
        int twoStepsBack = 1;
        for (int i = 2; i <= n; i++) {
            int current = oneStepBack + twoStepsBack;
            twoStepsBack = oneStepBack;
            oneStepBack = current;
        }
        return oneStepBack;
    }
}
