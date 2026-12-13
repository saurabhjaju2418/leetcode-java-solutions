package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 312. Burst Balloons (Hard) - Dynamic Programming
 * Problem: https://leetcode.com/problems/burst-balloons/
 *
 * Approach (original explanation):
 * Think in reverse: instead of which balloon bursts first, choose which one
 * bursts last inside an interval. The last balloon's neighbours are then the
 * interval boundaries, which splits the problem into independent left and
 * right intervals. Padding both ends with ones handles the edges.
 *
 * Time: O(n^3)
 * Space: O(n^2)
 */
public class P0312BurstBalloons {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] a = new int[n + 2];
        a[0] = 1;
        a[n + 1] = 1;
        System.arraycopy(nums, 0, a, 1, n);
        int[][] dp = new int[n + 2][n + 2];
        for (int len = 1; len <= n; len++) {
            for (int left = 1; left + len - 1 <= n; left++) {
                int right = left + len - 1;
                for (int last = left; last <= right; last++) {
                    int gain = a[left - 1] * a[last] * a[right + 1]
                            + dp[left][last - 1] + dp[last + 1][right];
                    dp[left][right] = Math.max(dp[left][right], gain);
                }
            }
        }
        return dp[1][n];
    }
}
