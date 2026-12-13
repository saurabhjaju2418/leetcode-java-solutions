package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 189. Rotate Array (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/rotate-array/
 *
 * Approach (original explanation):
 * Reverse the whole array, then reverse each of the two segments; the last
 * k elements end up at the front in their original order.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0189RotateArray {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int tmp = nums[left];
            nums[left++] = nums[right];
            nums[right--] = tmp;
        }
    }
}
