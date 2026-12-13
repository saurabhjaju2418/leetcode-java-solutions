package com.saurabhjaju.leetcode.intervals;

import java.util.Map;
import java.util.TreeMap;

/**
 * LeetCode 352. Data Stream as Disjoint Intervals (Hard) - Intervals
 * Problem: https://leetcode.com/problems/data-stream-as-disjoint-intervals/
 *
 * Approach (original explanation):
 * Keep merged intervals in a map keyed by start. A new value either
 * extends the interval ending just before it, joins the interval
 * starting just after it, bridges both into one, or starts its own.
 *
 * Time: O(log n) per addNum
 * Space: O(n)
 */
public class P0352DataStreamAsDisjointIntervals {
    private final TreeMap<Integer, Integer> intervals = new TreeMap<>();

    public void addNum(int value) {
        Map.Entry<Integer, Integer> prev = intervals.floorEntry(value);
        if (prev != null && prev.getValue() >= value) {
            return;
        }
        int start = value;
        int end = value;
        if (prev != null && prev.getValue() == value - 1) {
            start = prev.getKey();
            intervals.remove(prev.getKey());
        }
        Integer nextEnd = intervals.remove(value + 1);
        if (nextEnd != null) {
            end = nextEnd;
        }
        intervals.put(start, end);
    }

    public int[][] getIntervals() {
        int[][] result = new int[intervals.size()][2];
        int i = 0;
        for (Map.Entry<Integer, Integer> e : intervals.entrySet()) {
            result[i][0] = e.getKey();
            result[i][1] = e.getValue();
            i++;
        }
        return result;
    }
}
