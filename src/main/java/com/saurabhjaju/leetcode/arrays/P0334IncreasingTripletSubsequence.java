package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 334. Increasing Triplet Subsequence (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/increasing-triplet-subsequence/
 *
 * Approach (original explanation):
 * Remember the smallest value seen and the smallest possible middle
 * value of an increasing pair. Any later value bigger than that
 * middle completes a triplet; otherwise it improves one of the two
 * remembered values.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0334IncreasingTripletSubsequence {

    public boolean increasingTriplet(int[] nums) {
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        for (int num : nums) {
            if (num <= first) {
                first = num;
            } else if (num <= second) {
                second = num;
            } else {
                return true;
            }
        }
        return false;
    }
}
