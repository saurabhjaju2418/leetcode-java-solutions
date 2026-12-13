package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 27. Remove Element (Easy) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/remove-element/
 *
 * Approach (original explanation):
 * A write pointer compacts every value that should stay toward the front;
 * its final position is the new length.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0027RemoveElement {
    public int removeElement(int[] nums, int val) {
        int write = 0;
        for (int num : nums) {
            if (num != val) {
                nums[write++] = num;
            }
        }
        return write;
    }
}
