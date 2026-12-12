package com.saurabhjaju.leetcode.batch2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.backtracking.P0017LetterCombinationsOfAPhoneNumber;
import com.saurabhjaju.leetcode.backtracking.P0022GenerateParentheses;
import com.saurabhjaju.leetcode.backtracking.P0040CombinationSumII;
import com.saurabhjaju.leetcode.backtracking.P0051NQueens;
import com.saurabhjaju.leetcode.backtracking.P0090SubsetsII;
import com.saurabhjaju.leetcode.backtracking.P0131PalindromePartitioning;
import com.saurabhjaju.leetcode.binarysearch.P0981TimeBasedKeyValueStore;
import com.saurabhjaju.leetcode.heap.P0215KthLargestElementInAnArray;
import com.saurabhjaju.leetcode.heap.P0295FindMedianFromDataStream;
import com.saurabhjaju.leetcode.heap.P0621TaskScheduler;
import com.saurabhjaju.leetcode.stack.P0084LargestRectangleInHistogram;
import com.saurabhjaju.leetcode.stack.P0853CarFleet;
import java.util.List;
import org.junit.jupiter.api.Test;

class HeapStackBacktrackingBatch2Test {

    @Test
    void medianFromDataStream() {
        P0295FindMedianFromDataStream s = new P0295FindMedianFromDataStream();
        s.addNum(1);
        s.addNum(2);
        assertEquals(1.5, s.findMedian(), 1e-9);
        s.addNum(3);
        assertEquals(2.0, s.findMedian(), 1e-9);
        s.addNum(-5);
        assertEquals(1.5, s.findMedian(), 1e-9);
    }

    @Test
    void taskScheduler() {
        P0621TaskScheduler s = new P0621TaskScheduler();
        assertEquals(8, s.leastInterval(
                new char[] {'A', 'A', 'A', 'B', 'B', 'B'}, 2));
        assertEquals(6, s.leastInterval(
                new char[] {'A', 'A', 'A', 'B', 'B', 'B'}, 0));
        assertEquals(16, s.leastInterval(
                new char[] {'A', 'A', 'A', 'A', 'A', 'A',
                    'B', 'C', 'D', 'E', 'F', 'G'}, 2));
    }

    @Test
    void kthLargestInArray() {
        P0215KthLargestElementInAnArray s = new P0215KthLargestElementInAnArray();
        assertEquals(5, s.findKthLargest(new int[] {3, 2, 1, 5, 6, 4}, 2));
        assertEquals(4, s.findKthLargest(new int[] {3, 2, 3, 1, 2, 4, 5, 5, 6}, 4));
        assertEquals(1, s.findKthLargest(new int[] {1}, 1));
    }

    @Test
    void largestRectangleInHistogram() {
        P0084LargestRectangleInHistogram s = new P0084LargestRectangleInHistogram();
        assertEquals(10, s.largestRectangleArea(new int[] {2, 1, 5, 6, 2, 3}));
        assertEquals(4, s.largestRectangleArea(new int[] {2, 4}));
        assertEquals(0, s.largestRectangleArea(new int[] {0}));
        assertEquals(3, s.largestRectangleArea(new int[] {1, 1, 1}));
    }

    @Test
    void carFleet() {
        P0853CarFleet s = new P0853CarFleet();
        assertEquals(3, s.carFleet(12,
                new int[] {10, 8, 0, 5, 3}, new int[] {2, 4, 1, 1, 3}));
        assertEquals(1, s.carFleet(10, new int[] {3}, new int[] {3}));
        assertEquals(1, s.carFleet(100,
                new int[] {0, 2, 4}, new int[] {4, 2, 1}));
    }

    @Test
    void generateParentheses() {
        P0022GenerateParentheses s = new P0022GenerateParentheses();
        assertEquals(List.of("()"), s.generateParenthesis(1));
        assertEquals(
                List.of("((()))", "(()())", "(())()", "()(())", "()()()"),
                s.generateParenthesis(3));
    }

    @Test
    void combinationSumII() {
        P0040CombinationSumII s = new P0040CombinationSumII();
        assertEquals(
                List.of(List.of(1, 1, 6), List.of(1, 2, 5),
                        List.of(1, 7), List.of(2, 6)),
                s.combinationSum2(new int[] {10, 1, 2, 7, 6, 1, 5}, 8));
        assertEquals(
                List.of(List.of(1, 2, 2), List.of(5)),
                s.combinationSum2(new int[] {2, 5, 2, 1, 2}, 5));
    }

    @Test
    void subsetsII() {
        assertEquals(
                List.of(List.of(), List.of(1), List.of(1, 2),
                        List.of(1, 2, 2), List.of(2), List.of(2, 2)),
                new P0090SubsetsII().subsetsWithDup(new int[] {1, 2, 2}));
    }

    @Test
    void letterCombinations() {
        P0017LetterCombinationsOfAPhoneNumber s =
                new P0017LetterCombinationsOfAPhoneNumber();
        List<String> result = s.letterCombinations("23");
        assertEquals(9, result.size());
        assertEquals("ad", result.get(0));
        assertEquals("cf", result.get(8));
        assertTrue(s.letterCombinations("").isEmpty());
    }

    @Test
    void palindromePartitioning() {
        P0131PalindromePartitioning s = new P0131PalindromePartitioning();
        assertEquals(List.of(List.of("a", "a", "b"), List.of("aa", "b")),
                s.partition("aab"));
        assertEquals(List.of(List.of("a")), s.partition("a"));
    }

    @Test
    void nQueens() {
        P0051NQueens s = new P0051NQueens();
        List<List<String>> boards = s.solveNQueens(4);
        assertEquals(2, boards.size());
        assertEquals(List.of(".Q..", "...Q", "Q...", "..Q."), boards.get(0));
        assertEquals(List.of(List.of("Q")), s.solveNQueens(1));
        assertTrue(s.solveNQueens(2).isEmpty());
    }

    @Test
    void timeBasedKeyValueStore() {
        P0981TimeBasedKeyValueStore store = new P0981TimeBasedKeyValueStore();
        store.set("foo", "bar", 1);
        assertEquals("bar", store.get("foo", 1));
        assertEquals("bar", store.get("foo", 3));
        store.set("foo", "bar2", 4);
        assertEquals("bar2", store.get("foo", 4));
        assertEquals("bar2", store.get("foo", 5));
        assertEquals("", store.get("missing", 5));
        store.set("late", "value", 10);
        assertEquals("", store.get("late", 9));
    }
}
