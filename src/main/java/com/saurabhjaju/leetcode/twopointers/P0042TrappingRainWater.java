package com.saurabhjaju.leetcode.twopointers;

/**
 * LeetCode 42. Trapping Rain Water (Hard) - Two Pointers
 * Problem: https://leetcode.com/problems/trapping-rain-water/
 *
 * Approach (original explanation):
 * Water above a position is bounded by the smaller of the tallest walls on either side.
 * Keep both running maxima with two pointers and always settle the side with the smaller
 * maximum, because that side's water level is already decided.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0042TrappingRainWater {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int water = 0;
        while (left < right) {
            if (height[left] < height[right]) {
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
                right--;
            }
        }
        return water;
    }
}
