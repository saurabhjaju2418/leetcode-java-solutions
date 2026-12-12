package com.saurabhjaju.leetcode.binarysearch;

/**
 * LeetCode 33. Search in Rotated Sorted Array (Medium) - Binary Search
 * Problem: https://leetcode.com/problems/search-in-rotated-sorted-array/
 *
 * Approach (original explanation):
 * At any midpoint, at least one half of the remaining range is properly sorted. Decide
 * which half is sorted, check whether the target falls inside its value range, and keep
 * only the half that can contain the target.
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0033SearchInRotatedSortedArray {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }
}
