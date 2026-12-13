package com.saurabhjaju.leetcode.dynamicprogramming;

import java.util.Arrays;

/**
 * LeetCode 354. Russian Doll Envelopes (Hard) - Dynamic Programming
 * Problem: https://leetcode.com/problems/russian-doll-envelopes/
 *
 * Approach (original explanation):
 * Sort by width ascending and, for equal widths, height descending so
 * same-width envelopes can never chain. The problem then becomes a
 * strictly increasing subsequence over heights, solved with the
 * patience-sorting piles and binary search.
 *
 * Time: O(n log n)
 * Space: O(n)
 */
public class P0354RussianDollEnvelopes {
    public int maxEnvelopes(int[][] envelopes) {
        Arrays.sort(envelopes, (a, b) -> a[0] != b[0]
                ? Integer.compare(a[0], b[0])
                : Integer.compare(b[1], a[1]));
        int[] piles = new int[envelopes.length];
        int size = 0;
        for (int[] envelope : envelopes) {
            int height = envelope[1];
            int pos = Arrays.binarySearch(piles, 0, size, height);
            if (pos < 0) {
                pos = -pos - 1;
            }
            piles[pos] = height;
            if (pos == size) {
                size++;
            }
        }
        return size;
    }
}
