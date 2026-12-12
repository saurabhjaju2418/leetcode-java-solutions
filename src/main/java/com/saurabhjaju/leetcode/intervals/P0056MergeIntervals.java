package com.saurabhjaju.leetcode.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 56. Merge Intervals (Medium) - Intervals
 * Problem: https://leetcode.com/problems/merge-intervals/
 *
 * Approach (original explanation):
 * Sorting by start time means any overlap must be with the interval most recently kept.
 * Extend that interval's end when the next one starts inside it, otherwise start a new
 * kept interval.
 *
 * Time: O(n log n)
 * Space: O(n)
 */
public class P0056MergeIntervals {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> result = new ArrayList<>();
        for (int[] interval : intervals) {
            if (!result.isEmpty() && interval[0] <= result.get(result.size() - 1)[1]) {
                int[] last = result.get(result.size() - 1);
                last[1] = Math.max(last[1], interval[1]);
            } else {
                result.add(new int[] {interval[0], interval[1]});
            }
        }
        return result.toArray(new int[0][]);
    }
}
