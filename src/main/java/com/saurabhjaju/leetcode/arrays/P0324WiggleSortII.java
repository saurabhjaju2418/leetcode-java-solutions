package com.saurabhjaju.leetcode.arrays;

import java.util.Arrays;

/**
 * LeetCode 324. Wiggle Sort II (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/wiggle-sort-ii/
 *
 * Approach (original explanation):
 * Sort a copy, then deal values from the largest end into the odd
 * positions and from the middle into the even positions. Taking both
 * halves in reverse keeps equal values apart, so every peak is
 * strictly greater than its neighbours.
 *
 * Time: O(n log n)
 * Space: O(n)
 */
public class P0324WiggleSortII {

    public void wiggleSort(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int mid = (n + 1) / 2;
        int left = mid - 1;
        int right = n - 1;
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                nums[i] = sorted[left--];
            } else {
                nums[i] = sorted[right--];
            }
        }
    }
}
