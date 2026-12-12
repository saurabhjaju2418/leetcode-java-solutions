package com.saurabhjaju.leetcode.dynamicprogramming;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 300. Longest Increasing Subsequence (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/longest-increasing-subsequence/
 *
 * Approach (original explanation):
 * Maintain the smallest possible tail value for an increasing subsequence of each length.
 * Each new number extends the structure if it beats every tail, or replaces the first tail
 * that is at least as large, which keeps future extensions as easy as possible.
 *
 * Time: O(n log n)
 * Space: O(n)
 */
public class P0300LongestIncreasingSubsequence {
    public int lengthOfLIS(int[] nums) {
        List<Integer> tails = new ArrayList<>();
        for (int n : nums) {
            int left = 0;
            int right = tails.size();
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails.get(mid) < n) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            if (left == tails.size()) {
                tails.add(n);
            } else {
                tails.set(left, n);
            }
        }
        return tails.size();
    }
}
