package com.saurabhjaju.leetcode.intervals;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * LeetCode 1851. Minimum Interval to Include Each Query (Hard) - Intervals
 * Problem: https://leetcode.com/problems/minimum-interval-to-include-each-query/
 *
 * Approach (original explanation):
 * Sort intervals by start and answer queries in increasing order, pushing
 * every interval that has started into a min-heap keyed by length. Intervals
 * whose end is before the current query are stale and popped lazily; the
 * heap top, if any, is then the shortest interval covering that query.
 *
 * Time: O((n + q) log n)
 * Space: O(n + q)
 */
public class P1851MinimumIntervalToIncludeEachQuery {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        Integer[] order = new Integer[queries.length];
        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(queries[a], queries[b]));
        PriorityQueue<int[]> heap =
                new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        int[] answer = new int[queries.length];
        int idx = 0;
        for (int qi : order) {
            int q = queries[qi];
            while (idx < intervals.length && intervals[idx][0] <= q) {
                int size = intervals[idx][1] - intervals[idx][0] + 1;
                heap.offer(new int[] {size, intervals[idx][1]});
                idx++;
            }
            while (!heap.isEmpty() && heap.peek()[1] < q) {
                heap.poll();
            }
            answer[qi] = heap.isEmpty() ? -1 : heap.peek()[0];
        }
        return answer;
    }
}
