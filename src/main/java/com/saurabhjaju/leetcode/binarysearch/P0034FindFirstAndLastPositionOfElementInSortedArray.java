package com.saurabhjaju.leetcode.binarysearch;

/**
 * LeetCode 34. Find First and Last Position of Element in Sorted Array (Medium) - Binary Search
 * Problem: https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
 *
 * Approach (original explanation):
 * Run binary search twice: once biased to keep moving left after a hit to find
 * the first occurrence, and once biased to keep moving right to find the last.
 * Each search halves the range, so both boundaries cost logarithmic time.
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0034FindFirstAndLastPositionOfElementInSortedArray {
    public int[] searchRange(int[] nums, int target) {
        return new int[] {bound(nums, target, true),
                bound(nums, target, false)};
    }

    private int bound(int[] nums, int target, boolean first) {
        int lo = 0;
        int hi = nums.length - 1;
        int found = -1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) {
                found = mid;
                if (first) {
                    hi = mid - 1;
                } else {
                    lo = mid + 1;
                }
            } else if (nums[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return found;
    }
}
