package com.saurabhjaju.leetcode.binarysearch;

/**
 * LeetCode 704. Binary Search (Easy) - Binary Search
 * Problem: https://leetcode.com/problems/binary-search/
 *
 * Approach (original explanation):
 * Compare the target with the middle element of the remaining sorted range. Each
 * comparison discards half of the range, so the target is found or the range empties in
 * logarithmic steps.
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0704BinarySearch {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}
