package com.saurabhjaju.leetcode.binarysearch;

/**
 * LeetCode 162. Find Peak Element (Medium) - Binary Search
 * Problem: https://leetcode.com/problems/find-peak-element/
 *
 * Approach (original explanation):
 * Compare the middle element with its right neighbour: if it is
 * smaller, a peak must exist to the right; otherwise a peak exists at
 * or to the left of the middle. Halving the range this way keeps a
 * peak inside until one element remains.
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0162FindPeakElement {
    public int findPeakElement(int[] nums) {
        int lo = 0;
        int hi = nums.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] < nums[mid + 1]) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
