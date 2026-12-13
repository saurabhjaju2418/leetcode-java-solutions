package com.saurabhjaju.leetcode.intervals;

/**
 * LeetCode 228. Summary Ranges (Easy) - Intervals
 * Problem: https://leetcode.com/problems/summary-ranges/
 *
 * Approach (original explanation):
 * Scan once, extending the current run while each value is exactly
 * one more than its predecessor. When the run breaks, emit either
 * a single number or a start-to-end range.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0228SummaryRanges {
    public java.util.List<String> summaryRanges(int[] nums) {
        java.util.List<String> answer = new java.util.ArrayList<>();
        int i = 0;
        while (i < nums.length) {
            int start = nums[i];
            while (i + 1 < nums.length && nums[i + 1] == nums[i] + 1) {
                i++;
            }
            answer.add(start == nums[i] ? String.valueOf(start) : start + "->" + nums[i]);
            i++;
        }
        return answer;
    }
}
