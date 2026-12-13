package com.saurabhjaju.leetcode.binarysearch;

/**
 * LeetCode 35. Search Insert Position (Easy) - Binary Search
 * Problem: https://leetcode.com/problems/search-insert-position/
 *
 * Approach (original explanation):
 * Binary search for the first position whose value is at least the
 * target: values smaller than the target push the left bound right,
 * everything else pulls the right bound left, and the surviving left
 * bound is the insertion point whether or not the target exists.
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0035SearchInsertPosition {
    public int searchInsert(int[] nums, int target) {
        int lo = 0;
        int hi = nums.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
