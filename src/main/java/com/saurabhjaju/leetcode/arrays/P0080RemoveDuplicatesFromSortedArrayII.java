package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 80. Remove Duplicates from Sorted Array II (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/
 *
 * Approach (original explanation):
 * Keep a value unless the two slots already written hold the same value,
 * which would make it a third copy.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0080RemoveDuplicatesFromSortedArrayII {
    public int removeDuplicates(int[] nums) {
        int write = 0;
        for (int num : nums) {
            if (write < 2 || num != nums[write - 2]) {
                nums[write++] = num;
            }
        }
        return write;
    }
}
