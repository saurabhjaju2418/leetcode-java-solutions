package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 26. Remove Duplicates from Sorted Array (Easy) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 *
 * Approach (original explanation):
 * Because the array is sorted, a value is new exactly when it differs from
 * the last value kept; a write pointer stores each new value once.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0026RemoveDuplicatesFromSortedArray {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int write = 1;
        for (int read = 1; read < nums.length; read++) {
            if (nums[read] != nums[write - 1]) {
                nums[write++] = nums[read];
            }
        }
        return write;
    }
}
