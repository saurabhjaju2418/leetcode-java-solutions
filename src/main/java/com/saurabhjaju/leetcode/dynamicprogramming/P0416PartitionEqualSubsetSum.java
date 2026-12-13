package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 416. Partition Equal Subset Sum (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/partition-equal-subset-sum/
 *
 * Approach (original explanation):
 * Splitting into two equal halves means some subset must add up to exactly
 * half of the total, so an odd total fails immediately. A one-dimensional
 * boolean table tracks which sums are reachable; scanning it backwards for
 * each number prevents reusing the same element twice in one round.
 *
 * Time: O(n * sum)
 * Space: O(sum)
 */
public class P0416PartitionEqualSubsetSum {
    public boolean canPartition(int[] nums) {
        int total = 0;
        for (int n : nums) {
            total += n;
        }
        if (total % 2 != 0) {
            return false;
        }
        int target = total / 2;
        boolean[] reachable = new boolean[target + 1];
        reachable[0] = true;
        for (int n : nums) {
            for (int s = target; s >= n; s--) {
                reachable[s] = reachable[s] || reachable[s - n];
            }
        }
        return reachable[target];
    }
}
