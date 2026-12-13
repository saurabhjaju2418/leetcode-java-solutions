package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 31. Next Permutation (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/next-permutation/
 *
 * Approach (original explanation):
 * Scan from the right for the first place where the sequence stops
 * falling; that pivot swaps with the smallest larger value to its
 * right. Reversing the suffix after the pivot then gives the smallest
 * arrangement with that new prefix. No pivot means the whole array
 * reverses.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0031NextPermutation {
    public void nextPermutation(int[] nums) {
        int i = nums.length - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }
        if (i >= 0) {
            int j = nums.length - 1;
            while (nums[j] <= nums[i]) {
                j--;
            }
            swap(nums, i, j);
        }
        int lo = i + 1;
        int hi = nums.length - 1;
        while (lo < hi) {
            swap(nums, lo++, hi--);
        }
    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }
}
