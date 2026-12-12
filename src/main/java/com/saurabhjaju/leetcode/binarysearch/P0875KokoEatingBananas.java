package com.saurabhjaju.leetcode.binarysearch;

/**
 * LeetCode 875. Koko Eating Bananas (Medium) - Binary Search
 * Problem: https://leetcode.com/problems/koko-eating-bananas/
 *
 * Approach (original explanation):
 * Feasibility is monotone in the eating speed: if a speed finishes in time, every faster
 * speed also does. Binary search the smallest feasible speed between 1 and the largest
 * pile, checking each candidate by summing ceiling divisions.
 *
 * Time: O(n log m)
 * Space: O(1)
 */
public class P0875KokoEatingBananas {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;
        for (int pile : piles) {
            right = Math.max(right, pile);
        }
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (canFinish(piles, h, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    private boolean canFinish(int[] piles, int h, int speed) {
        long hours = 0;
        for (int pile : piles) {
            hours += (pile + speed - 1) / speed;
            if (hours > h) {
                return false;
            }
        }
        return hours <= h;
    }
}
