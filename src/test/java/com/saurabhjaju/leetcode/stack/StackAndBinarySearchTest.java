
package com.saurabhjaju.leetcode.stack;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.binarysearch.P0033SearchInRotatedSortedArray;
import com.saurabhjaju.leetcode.binarysearch.P0074SearchA2DMatrix;
import com.saurabhjaju.leetcode.binarysearch.P0153FindMinimumInRotatedSortedArray;
import com.saurabhjaju.leetcode.binarysearch.P0704BinarySearch;
import com.saurabhjaju.leetcode.binarysearch.P0875KokoEatingBananas;
import org.junit.jupiter.api.Test;

class StackAndBinarySearchTest {

    @Test
    void validParentheses() {
        P0020ValidParentheses solution = new P0020ValidParentheses();
        assertTrue(solution.isValid("()[]{}"));
        assertFalse(solution.isValid("(]"));
        assertFalse(solution.isValid("([)]"));
        assertFalse(solution.isValid("("));
    }

    @Test
    void minStackTracksMinimum() {
        P0155MinStack stack = new P0155MinStack();
        stack.push(-2);
        stack.push(0);
        stack.push(-3);
        assertEquals(-3, stack.getMin());
        stack.pop();
        assertEquals(0, stack.top());
        assertEquals(-2, stack.getMin());
    }

    @Test
    void evaluateRpn() {
        P0150EvaluateReversePolishNotation solution = new P0150EvaluateReversePolishNotation();
        assertEquals(9, solution.evalRPN(new String[] {"2", "1", "+", "3", "*"}));
        assertEquals(6, solution.evalRPN(new String[] {"4", "13", "5", "/", "+"}));
        assertEquals(22, solution.evalRPN(
                new String[] {"10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"}));
    }

    @Test
    void dailyTemperatures() {
        assertArrayEquals(new int[] {1, 1, 4, 2, 1, 1, 0, 0},
                new P0739DailyTemperatures()
                        .dailyTemperatures(new int[] {73, 74, 75, 71, 69, 72, 76, 73}));
        assertArrayEquals(new int[] {0, 0}, new P0739DailyTemperatures()
                .dailyTemperatures(new int[] {30, 30}));
    }

    @Test
    void binarySearchVariants() {
        assertEquals(4, new P0704BinarySearch().search(new int[] {-1, 0, 3, 5, 9, 12}, 9));
        assertEquals(-1, new P0704BinarySearch().search(new int[] {-1, 0, 3, 5, 9, 12}, 2));

        int[][] matrix = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        assertTrue(new P0074SearchA2DMatrix().searchMatrix(matrix, 3));
        assertFalse(new P0074SearchA2DMatrix().searchMatrix(matrix, 13));

        assertEquals(1, new P0153FindMinimumInRotatedSortedArray().findMin(new int[] {3, 4, 5, 1, 2}));
        assertEquals(11, new P0153FindMinimumInRotatedSortedArray().findMin(new int[] {11, 13, 15, 17}));
        assertEquals(1, new P0153FindMinimumInRotatedSortedArray().findMin(new int[] {1}));

        P0033SearchInRotatedSortedArray rotated = new P0033SearchInRotatedSortedArray();
        assertEquals(4, rotated.search(new int[] {4, 5, 6, 7, 0, 1, 2}, 0));
        assertEquals(-1, rotated.search(new int[] {4, 5, 6, 7, 0, 1, 2}, 3));
        assertEquals(0, rotated.search(new int[] {1}, 1));
    }

    @Test
    void kokoEatingBananas() {
        P0875KokoEatingBananas solution = new P0875KokoEatingBananas();
        assertEquals(4, solution.minEatingSpeed(new int[] {3, 6, 7, 11}, 8));
        assertEquals(30, solution.minEatingSpeed(new int[] {30, 11, 23, 4, 20}, 5));
        assertEquals(23, solution.minEatingSpeed(new int[] {30, 11, 23, 4, 20}, 6));
    }
}
