package com.saurabhjaju.leetcode.binarysearch;

/**
 * LeetCode 81. Search in Rotated Sorted Array II (Medium) - Binary Search
 * Problem: https://leetcode.com/problems/search-in-rotated-sorted-array-ii/
 *
 * Approach (original explanation):
 * Binary search as in the distinct version, but when the left, middle, and right
 * values are all equal neither half can be identified as sorted, so shrink both ends
 * by one. Otherwise the sorted half is recognisable and can be range-checked.
 *
 * Time: O(n) worst case
 * Space: O(1)
 */
public class P0081SearchInRotatedSortedArrayII {
    public boolean search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return true;
            }
            if (nums[left] == nums[mid] && nums[mid] == nums[right]) {
                left++;
                right--;
            } else if (nums[left] <= nums[mid]) {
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
        return false;
    }
}
