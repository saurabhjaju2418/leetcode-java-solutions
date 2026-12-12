package com.saurabhjaju.leetcode.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 84. Largest Rectangle in Histogram (Hard) - Stack
 * Problem: https://leetcode.com/problems/largest-rectangle-in-histogram/
 *
 * Approach (original explanation):
 * A stack of bars in increasing height means a shorter incoming bar closes every taller
 * bar it passes; each closed bar's widest span runs from the previous shorter bar to the
 * current position. A zero-height sentinel flushes the stack at the end.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0084LargestRectangleInHistogram {
    public int largestRectangleArea(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>();
        int best = 0;
        for (int i = 0; i <= heights.length; i++) {
            int current = i == heights.length ? 0 : heights[i];
            while (!stack.isEmpty() && heights[stack.peek()] > current) {
                int height = heights[stack.pop()];
                int leftBound = stack.isEmpty() ? -1 : stack.peek();
                int width = i - leftBound - 1;
                best = Math.max(best, height * width);
            }
            if (i < heights.length) {
                stack.push(i);
            }
        }
        return best;
    }
}
