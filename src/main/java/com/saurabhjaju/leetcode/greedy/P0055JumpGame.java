package com.saurabhjaju.leetcode.greedy;

/**
 * LeetCode 55. Jump Game (Medium) - Greedy
 * Problem: https://leetcode.com/problems/jump-game/
 *
 * Approach (original explanation):
 * Track the farthest index reachable so far. If the scan ever steps past that reach the
 * end is unreachable; otherwise each position can only extend the reach, never shrink the
 * set of options.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0055JumpGame {
    public boolean canJump(int[] nums) {
        int reach = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > reach) {
                return false;
            }
            reach = Math.max(reach, i + nums[i]);
        }
        return true;
    }
}
