package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 198. House Robber (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/house-robber/
 *
 * Approach (original explanation):
 * For each house, the best total either skips it and keeps the previous best, or takes it
 * and adds its value to the best total from two houses back. Rolling two variables forward
 * captures that choice in one pass.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0198HouseRobber {
    public int rob(int[] nums) {
        int prevBest = 0;
        int bestBeforePrev = 0;
        for (int amount : nums) {
            int current = Math.max(prevBest, bestBeforePrev + amount);
            bestBeforePrev = prevBest;
            prevBest = current;
        }
        return prevBest;
    }
}
