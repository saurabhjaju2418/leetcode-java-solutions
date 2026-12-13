package com.saurabhjaju.leetcode.greedy;

/**
 * LeetCode 45. Jump Game II (Medium) - Greedy
 * Problem: https://leetcode.com/problems/jump-game-ii/
 *
 * Approach (original explanation):
 * Think in layers: every index reachable with the current number of jumps
 * forms a window, and the farthest reach from inside that window is where
 * the next jump can land. When the scan reaches the window's edge, take
 * one more jump and extend the window to that farthest reach.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0045JumpGameII {
    public int jump(int[] nums) {
        int jumps = 0;
        int windowEnd = 0;
        int farthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == windowEnd) {
                jumps++;
                windowEnd = farthest;
            }
        }
        return jumps;
    }
}
