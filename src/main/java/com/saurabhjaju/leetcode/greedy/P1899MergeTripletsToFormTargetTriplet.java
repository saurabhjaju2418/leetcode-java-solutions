package com.saurabhjaju.leetcode.greedy;

/**
 * LeetCode 1899. Merge Triplets to Form Target Triplet (Medium) - Greedy
 * Problem: https://leetcode.com/problems/merge-triplets-to-form-target-triplet/
 *
 * Approach (original explanation):
 * Merging takes the maximum per position, so any triplet exceeding the
 * target in some position can never be used. Among the usable triplets we
 * only need each target value to appear in its own position at least once,
 * because merging all usable triplets then yields exactly the target.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P1899MergeTripletsToFormTargetTriplet {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean[] found = new boolean[3];
        for (int[] t : triplets) {
            if (t[0] <= target[0] && t[1] <= target[1] && t[2] <= target[2]) {
                for (int i = 0; i < 3; i++) {
                    if (t[i] == target[i]) {
                        found[i] = true;
                    }
                }
            }
        }
        return found[0] && found[1] && found[2];
    }
}
