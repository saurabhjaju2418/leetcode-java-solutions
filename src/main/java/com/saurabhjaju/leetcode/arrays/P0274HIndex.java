package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 274. H-Index (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/h-index/
 *
 * Approach (original explanation):
 * Cap every citation count at the number of papers, bucket how many papers
 * reach each level, then walk down from the top until the papers at or above
 * a level first cover that level itself.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0274HIndex {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] buckets = new int[n + 1];
        for (int c : citations) {
            buckets[Math.min(c, n)]++;
        }
        int papers = 0;
        for (int h = n; h >= 0; h--) {
            papers += buckets[h];
            if (papers >= h) {
                return h;
            }
        }
        return 0;
    }
}
