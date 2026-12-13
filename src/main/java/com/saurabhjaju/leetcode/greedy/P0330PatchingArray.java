package com.saurabhjaju.leetcode.greedy;

/**
 * LeetCode 330. Patching Array (Hard) - Greedy
 * Problem: https://leetcode.com/problems/patching-array/
 *
 * Approach (original explanation):
 * Track the smallest sum not yet formable, miss. Every value below
 * miss is reachable. If the next given number is at most miss it
 * extends the reachable range; otherwise patch in miss itself, which
 * doubles the range, and count the patch.
 *
 * Time: O(n + log target)
 * Space: O(1)
 */
public class P0330PatchingArray {

    public int minPatches(int[] nums, int target) {
        long miss = 1;
        int patches = 0;
        int i = 0;
        while (miss <= target) {
            if (i < nums.length && nums[i] <= miss) {
                miss += nums[i++];
            } else {
                miss += miss;
                patches++;
            }
        }
        return patches;
    }
}
