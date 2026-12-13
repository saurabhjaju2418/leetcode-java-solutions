package com.saurabhjaju.leetcode.binarysearch;

/**
 * LeetCode 275. H-Index II (Medium) - Binary Search
 * Problem: https://leetcode.com/problems/h-index-ii/
 *
 * Approach (original explanation):
 * Citations are sorted ascending, so the predicate "at least k papers
 * have k or more citations" flips from true to false exactly once as
 * k grows. Binary-search the largest k that still holds: at mid, the
 * count of papers with at least mid citations is n - firstIndexAtLeast(mid),
 * and comparing citations[n - mid] with mid tells which half to keep.
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0275HIndexII {

    public int hIndex(int[] citations) {
        int n = citations.length;
        int lo = 0;
        int hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo + 1) / 2;
            if (citations[n - mid] >= mid) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }
}
