package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 88. Merge Sorted Array (Easy) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/merge-sorted-array/
 *
 * Approach (original explanation):
 * Fill the destination from the back, always taking the larger of the two
 * remaining tails, so nothing still needed gets overwritten.
 *
 * Time: O(m + n)
 * Space: O(1)
 */
public class P0088MergeSortedArray {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;
        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }
    }
}
