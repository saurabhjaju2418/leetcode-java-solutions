package com.saurabhjaju.leetcode.binarysearch;

/**
 * LeetCode 153. Find Minimum in Rotated Sorted Array (Medium) - Binary Search
 * Problem: https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/
 *
 * Approach (original explanation):
 * In a rotated sorted array, comparing the midpoint with the right end tells which half
 * contains the rotation point. If the midpoint is larger than the right end the minimum
 * lies to its right, otherwise it lies at or to the left of the midpoint.
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0153FindMinimumInRotatedSortedArray {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return nums[left];
    }
}
