package com.saurabhjaju.leetcode.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 85. Maximal Rectangle (Hard) - Stack
 * Problem: https://leetcode.com/problems/maximal-rectangle/
 *
 * Approach (original explanation):
 * Treat each row as the base of a histogram whose bar heights count consecutive
 * ones above it. A monotonic increasing stack finds, for every bar, the widest span
 * where it is the shortest, giving the best rectangle ending at that row.
 *
 * Time: O(rows * cols)
 * Space: O(cols)
 */
public class P0085MaximalRectangle {
    public int maximalRectangle(char[][] matrix) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }
        int cols = matrix[0].length;
        int[] heights = new int[cols];
        int best = 0;
        for (char[] row : matrix) {
            for (int col = 0; col < cols; col++) {
                heights[col] = row[col] == '1' ? heights[col] + 1 : 0;
            }
            best = Math.max(best, largestInHistogram(heights));
        }
        return best;
    }

    private int largestInHistogram(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>();
        int best = 0;
        for (int i = 0; i <= heights.length; i++) {
            int current = i == heights.length ? 0 : heights[i];
            while (!stack.isEmpty() && heights[stack.peek()] > current) {
                int height = heights[stack.pop()];
                int leftBound = stack.isEmpty() ? -1 : stack.peek();
                best = Math.max(best, height * (i - leftBound - 1));
            }
            stack.push(i);
        }
        return best;
    }
}
