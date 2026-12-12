package com.saurabhjaju.leetcode.intervals;

import java.util.Arrays;

/**
 * LeetCode 435. Non-overlapping Intervals (Medium) - Intervals
 * Problem: https://leetcode.com/problems/non-overlapping-intervals/
 *
 * Approach (original explanation):
 * Keeping the interval that ends earliest always leaves the most room, so sort by end time
 * and greedily keep every interval that starts at or after the last kept end. The rest
 * must be removed.
 *
 * Time: O(n log n)
 * Space: O(1)
 */
public class P0435NonOverlappingIntervals {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int kept = 0;
        int lastEnd = Integer.MIN_VALUE;
        for (int[] interval : intervals) {
            if (interval[0] >= lastEnd) {
                kept++;
                lastEnd = interval[1];
            }
        }
        return intervals.length - kept;
    }
}
