package com.saurabhjaju.leetcode.intervals;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 57. Insert Interval (Medium) - Intervals
 * Problem: https://leetcode.com/problems/insert-interval/
 *
 * Approach (original explanation):
 * Intervals ending before the new one starts pass through untouched, and so do intervals
 * starting after it ends. Everything overlapping in between collapses into a single span
 * from the earliest start to the latest end.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0057InsertInterval {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int i = 0;
        while (i < intervals.length && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i++]);
        }
        int start = newInterval[0];
        int end = newInterval[1];
        while (i < intervals.length && intervals[i][0] <= end) {
            start = Math.min(start, intervals[i][0]);
            end = Math.max(end, intervals[i][1]);
            i++;
        }
        result.add(new int[] {start, end});
        while (i < intervals.length) {
            result.add(intervals[i++]);
        }
        return result.toArray(new int[0][]);
    }
}
