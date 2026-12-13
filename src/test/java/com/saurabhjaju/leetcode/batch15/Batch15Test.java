package com.saurabhjaju.leetcode.batch15;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.arrays.P0031NextPermutation;
import com.saurabhjaju.leetcode.arrays.P0038CountAndSay;
import com.saurabhjaju.leetcode.arrays.P0041FirstMissingPositive;
import com.saurabhjaju.leetcode.backtracking.P0037SudokuSolver;
import com.saurabhjaju.leetcode.dynamicprogramming.P0044WildcardMatching;
import com.saurabhjaju.leetcode.linkedlist.P0024SwapNodesInPairs;
import com.saurabhjaju.leetcode.mathgeometry.P0029DivideTwoIntegers;
import com.saurabhjaju.leetcode.model.ListNode;
import com.saurabhjaju.leetcode.stack.P0032LongestValidParentheses;
import com.saurabhjaju.leetcode.twopointers.P0016ThreeSumClosest;
import com.saurabhjaju.leetcode.twopointers.P0018FourSum;
import java.util.List;
import org.junit.jupiter.api.Test;

class Batch15Test {

    @Test
    void threeSumClosest() {
        P0016ThreeSumClosest s = new P0016ThreeSumClosest();
        assertEquals(2, s.threeSumClosest(new int[] {-1, 2, 1, -4}, 1));
        assertEquals(0, s.threeSumClosest(new int[] {0, 0, 0}, 1));
        assertEquals(2, s.threeSumClosest(new int[] {1, 1, 1, 0}, -100));
    }

    @Test
    void fourSum() {
        P0018FourSum s = new P0018FourSum();
        assertEquals(
                List.of(
                        List.of(-2, -1, 1, 2),
                        List.of(-2, 0, 0, 2),
                        List.of(-1, 0, 0, 1)),
                s.fourSum(new int[] {1, 0, -1, 0, -2, 2}, 0));
        assertEquals(
                List.of(List.of(2, 2, 2, 2)),
                s.fourSum(new int[] {2, 2, 2, 2, 2}, 8));
    }

    @Test
    void swapNodesInPairs() {
        P0024SwapNodesInPairs s = new P0024SwapNodesInPairs();
        ListNode head = new ListNode(1,
                new ListNode(2, new ListNode(3, new ListNode(4))));
        ListNode out = s.swapPairs(head);
        assertEquals(2, out.val);
        assertEquals(1, out.next.val);
        assertEquals(4, out.next.next.val);
        assertEquals(3, out.next.next.next.val);
        assertNull(s.swapPairs(null));
        assertEquals(1, s.swapPairs(new ListNode(1)).val);
    }

    @Test
    void divideTwoIntegers() {
        P0029DivideTwoIntegers s = new P0029DivideTwoIntegers();
        assertEquals(3, s.divide(10, 3));
        assertEquals(-2, s.divide(7, -3));
        assertEquals(Integer.MAX_VALUE,
                s.divide(Integer.MIN_VALUE, -1));
        assertEquals(Integer.MIN_VALUE,
                s.divide(Integer.MIN_VALUE, 1));
        assertEquals(0, s.divide(0, 1));
        assertEquals(1073741823, s.divide(Integer.MAX_VALUE, 2));
    }

    @Test
    void nextPermutation() {
        P0031NextPermutation s = new P0031NextPermutation();
        int[] a = {1, 2, 3};
        s.nextPermutation(a);
        assertArrayEquals(new int[] {1, 3, 2}, a);
        int[] b = {3, 2, 1};
        s.nextPermutation(b);
        assertArrayEquals(new int[] {1, 2, 3}, b);
        int[] c = {1, 1, 5};
        s.nextPermutation(c);
        assertArrayEquals(new int[] {1, 5, 1}, c);
    }

    @Test
    void longestValidParentheses() {
        P0032LongestValidParentheses s = new P0032LongestValidParentheses();
        assertEquals(2, s.longestValidParentheses("(()"));
        assertEquals(4, s.longestValidParentheses(")()())"));
        assertEquals(0, s.longestValidParentheses(""));
        assertEquals(2, s.longestValidParentheses("()(("));
    }

    @Test
    void sudokuSolver() {
        String[] puzzle = {
            "53..7....", "6..195...", ".98....6.",
            "8...6...3", "4..8.3..1", "7...2...6",
            ".6....28.", "...419..5", "....8..79"};
        String[] solved = {
            "534678912", "672195348", "198342567",
            "859761423", "426853791", "713924856",
            "961537284", "287419635", "345286179"};
        char[][] board = new char[9][];
        for (int i = 0; i < 9; i++) {
            board[i] = puzzle[i].toCharArray();
        }
        new P0037SudokuSolver().solveSudoku(board);
        for (int i = 0; i < 9; i++) {
            assertEquals(solved[i], new String(board[i]));
        }
    }

    @Test
    void countAndSay() {
        P0038CountAndSay s = new P0038CountAndSay();
        assertEquals("1", s.countAndSay(1));
        assertEquals("11", s.countAndSay(2));
        assertEquals("21", s.countAndSay(3));
        assertEquals("1211", s.countAndSay(4));
        assertEquals("111221", s.countAndSay(5));
    }

    @Test
    void firstMissingPositive() {
        P0041FirstMissingPositive s = new P0041FirstMissingPositive();
        assertEquals(3, s.firstMissingPositive(new int[] {1, 2, 0}));
        assertEquals(2, s.firstMissingPositive(new int[] {3, 4, -1, 1}));
        assertEquals(1,
                s.firstMissingPositive(new int[] {7, 8, 9, 11, 12}));
        assertEquals(2, s.firstMissingPositive(new int[] {1}));
        assertEquals(1, s.firstMissingPositive(new int[] {2}));
    }

    @Test
    void wildcardMatching() {
        P0044WildcardMatching s = new P0044WildcardMatching();
        assertFalse(s.isMatch("aa", "a"));
        assertTrue(s.isMatch("aa", "*"));
        assertFalse(s.isMatch("cb", "?a"));
        assertTrue(s.isMatch("adceb", "*a*b"));
        assertFalse(s.isMatch("acdcb", "a*c?b"));
        assertTrue(s.isMatch("", "***"));
    }
}
