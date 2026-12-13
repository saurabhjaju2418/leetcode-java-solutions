package com.saurabhjaju.leetcode.twopointers;

/**
 * LeetCode 75. Sort Colors (Medium) - Two Pointers
 * Problem: https://leetcode.com/problems/sort-colors/
 *
 * Approach (original explanation):
 * One pass with three regions: everything before the low pointer is
 * 0, everything after the high pointer is 2, and the middle is scanned
 * once, swapping 0s left and 2s right as they appear.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0075SortColors {
    public void sortColors(int[] nums) {
        int lo = 0;
        int mid = 0;
        int hi = nums.length - 1;
        while (mid <= hi) {
            if (nums[mid] == 0) {
                swap(nums, lo++, mid++);
            } else if (nums[mid] == 2) {
                swap(nums, mid, hi--);
            } else {
                mid++;
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }
}
