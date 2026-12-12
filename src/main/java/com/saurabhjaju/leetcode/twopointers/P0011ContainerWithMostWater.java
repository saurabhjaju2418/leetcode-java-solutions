package com.saurabhjaju.leetcode.twopointers;

/**
 * LeetCode 11. Container With Most Water (Medium) - Two Pointers
 * Problem: https://leetcode.com/problems/container-with-most-water/
 *
 * Approach (original explanation):
 * Start with the widest possible container and record its area. The shorter wall limits
 * the height, so moving that wall inward is the only move that can possibly improve the
 * area; repeat until the walls meet.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0011ContainerWithMostWater {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int best = 0;
        while (left < right) {
            int area = Math.min(height[left], height[right]) * (right - left);
            best = Math.max(best, area);
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return best;
    }
}
