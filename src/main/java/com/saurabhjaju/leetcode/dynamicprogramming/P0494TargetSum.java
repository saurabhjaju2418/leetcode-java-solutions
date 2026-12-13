package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 494. Target Sum (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/target-sum/
 *
 * Approach (original explanation):
 * Choosing a sign for every number splits them into a positive group and a
 * negative group whose difference is the target, so the positive group must
 * sum to (total + target) / 2. Counting subsets with that sum, scanning the
 * table backwards per number, gives the number of sign assignments.
 *
 * Time: O(n * sum)
 * Space: O(sum)
 */
public class P0494TargetSum {
    public int findTargetSumWays(int[] nums, int target) {
        int total = 0;
        for (int n : nums) {
            total += n;
        }
        if (Math.abs(target) > total || (total + target) % 2 != 0) {
            return 0;
        }
        int need = (total + target) / 2;
        int[] ways = new int[need + 1];
        ways[0] = 1;
        for (int n : nums) {
            for (int s = need; s >= n; s--) {
                ways[s] += ways[s - n];
            }
        }
        return ways[need];
    }
}
