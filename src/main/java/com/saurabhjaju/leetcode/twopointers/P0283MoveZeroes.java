package com.saurabhjaju.leetcode.twopointers;

/**
 * LeetCode 283. Move Zeroes (Easy) - Two Pointers
 * Problem: https://leetcode.com/problems/move-zeroes/
 *
 * Approach (original explanation):
 * One pointer scans every element while a second marks where the
 * next non-zero value belongs. Copying non-zero values forward in
 * scan order keeps their relative order, then the tail from the
 * write pointer onward is filled with zeros.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0283MoveZeroes {

    public void moveZeroes(int[] nums) {
        int write = 0;
        for (int read = 0; read < nums.length; read++) {
            if (nums[read] != 0) {
                nums[write++] = nums[read];
            }
        }
        while (write < nums.length) {
            nums[write++] = 0;
        }
    }
}
