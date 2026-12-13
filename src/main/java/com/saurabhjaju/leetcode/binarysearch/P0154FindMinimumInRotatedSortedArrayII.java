package com.saurabhjaju.leetcode.binarysearch;

/**
 * LeetCode 154. Find Minimum in Rotated Sorted Array II (Hard) - Binary Search
 * Problem: https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/
 *
 * Approach (original explanation):
 * Compare the middle value with the rightmost value. If the middle is
 * larger, the drop (and the minimum) lies to its right; if smaller, the
 * minimum is at or left of the middle. Equal values hide which side holds
 * the drop, so shrink the right edge by one - safe because the middle
 * already holds that same value.
 *
 * Time: O(log n) average, O(n) worst case with many duplicates
 * Space: O(1)
 */
public class P0154FindMinimumInRotatedSortedArrayII {
    public int findMin(int[] nums) {
        int lo = 0;
        int hi = nums.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] > nums[hi]) {
                lo = mid + 1;
            } else if (nums[mid] < nums[hi]) {
                hi = mid;
            } else {
                hi--;
            }
        }
        return nums[lo];
    }
}
