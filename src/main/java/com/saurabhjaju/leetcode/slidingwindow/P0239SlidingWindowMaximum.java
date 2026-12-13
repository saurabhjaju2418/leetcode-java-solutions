package com.saurabhjaju.leetcode.slidingwindow;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 239. Sliding Window Maximum (Hard) - Sliding Window
 * Problem: https://leetcode.com/problems/sliding-window-maximum/
 *
 * Approach (original explanation):
 * A deque holds candidate indices whose values decrease from front to back, so
 * the front is always the current window maximum. Smaller tail elements can
 * never win while a newer larger element is in the window, so they are dropped.
 *
 * Time: O(n)
 * Space: O(k)
 */
public class P0239SlidingWindowMaximum {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] result = new int[nums.length - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();
        for (int i = 0; i < nums.length; i++) {
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return result;
    }
}
