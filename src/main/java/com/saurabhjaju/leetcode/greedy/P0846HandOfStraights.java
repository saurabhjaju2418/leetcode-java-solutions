package com.saurabhjaju.leetcode.greedy;

import java.util.TreeMap;

/**
 * LeetCode 846. Hand of Straights (Medium) - Greedy
 * Problem: https://leetcode.com/problems/hand-of-straights/
 *
 * Approach (original explanation):
 * Count how many copies of each value exist, then always build a group
 * starting from the smallest remaining value: that value cannot belong to
 * any group starting earlier, so it must start a group now. Consume one
 * copy of each of the next groupSize-1 values, failing if any is missing.
 *
 * Time: O(n log n)
 * Space: O(n)
 */
public class P0846HandOfStraights {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) {
            return false;
        }
        TreeMap<Integer, Integer> counts = new TreeMap<>();
        for (int card : hand) {
            counts.merge(card, 1, Integer::sum);
        }
        while (!counts.isEmpty()) {
            int first = counts.firstKey();
            for (int v = first; v < first + groupSize; v++) {
                Integer c = counts.get(v);
                if (c == null) {
                    return false;
                }
                if (c == 1) {
                    counts.remove(v);
                } else {
                    counts.put(v, c - 1);
                }
            }
        }
        return true;
    }
}
