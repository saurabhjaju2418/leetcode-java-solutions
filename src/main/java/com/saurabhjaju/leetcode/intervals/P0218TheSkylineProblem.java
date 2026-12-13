package com.saurabhjaju.leetcode.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TreeMap;

/**
 * LeetCode 218. The Skyline Problem (Hard) - Intervals
 * Problem: https://leetcode.com/problems/the-skyline-problem/
 *
 * Approach (original explanation):
 * Sweep building edges left to right, keeping a multiset of the heights\n * currently standing. Starts are processed before ends at the same x (taller\n * starts first, shorter ends first) so touching buildings merge cleanly.\n * Whenever the tallest active height changes, record a key point.
 *
 * Time: O(n log n)
 * Space: O(n)
 */
public class P0218TheSkylineProblem {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        // event: {x, height, kind} where kind 0 = start, 1 = end
        int[][] events = new int[buildings.length * 2][3];
        for (int i = 0; i < buildings.length; i++) {
            events[2 * i] = new int[] {buildings[i][0], buildings[i][2], 0};
            events[2 * i + 1] = new int[] {buildings[i][1], buildings[i][2], 1};
        }
        Arrays.sort(events, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            if (a[2] != b[2]) {
                return Integer.compare(a[2], b[2]);
            }
            return a[2] == 0
                    ? Integer.compare(b[1], a[1])
                    : Integer.compare(a[1], b[1]);
        });
        TreeMap<Integer, Integer> active = new TreeMap<>();
        active.put(0, 1);
        List<List<Integer>> result = new ArrayList<>();
        int previousMax = 0;
        for (int[] event : events) {
            if (event[2] == 0) {
                active.merge(event[1], 1, Integer::sum);
            } else {
                int count = active.get(event[1]);
                if (count == 1) {
                    active.remove(event[1]);
                } else {
                    active.put(event[1], count - 1);
                }
            }
            int currentMax = active.lastKey();
            if (currentMax != previousMax) {
                result.add(List.of(event[0], currentMax));
                previousMax = currentMax;
            }
        }
        return result;
    }
}
