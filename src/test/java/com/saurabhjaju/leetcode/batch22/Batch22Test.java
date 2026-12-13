package com.saurabhjaju.leetcode.batch22;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.arrays.P0299BullsAndCows;
import com.saurabhjaju.leetcode.arrays.P0303RangeSumQueryImmutable;
import com.saurabhjaju.leetcode.backtracking.P0282ExpressionAddOperators;
import com.saurabhjaju.leetcode.backtracking.P0301RemoveInvalidParentheses;
import com.saurabhjaju.leetcode.binarysearch.P0275HIndexII;
import com.saurabhjaju.leetcode.binarysearch.P0278FirstBadVersion;
import com.saurabhjaju.leetcode.dynamicprogramming.P0279PerfectSquares;
import com.saurabhjaju.leetcode.mathgeometry.P0292NimGame;
import com.saurabhjaju.leetcode.stack.P0284PeekingIterator;
import com.saurabhjaju.leetcode.twopointers.P0283MoveZeroes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

class Batch22Test {

    @Test
    void hIndexII() {
        P0275HIndexII s = new P0275HIndexII();
        assertEquals(3, s.hIndex(new int[] {0, 1, 3, 5, 6}));
        assertEquals(2, s.hIndex(new int[] {1, 2, 100}));
        assertEquals(0, s.hIndex(new int[] {0}));
        assertEquals(0, s.hIndex(new int[] {0, 0}));
        assertEquals(2, s.hIndex(new int[] {2, 2}));
        assertEquals(4, s.hIndex(new int[] {4, 4, 4, 4}));
    }

    @Test
    void firstBadVersion() {
        assertEquals(4, new P0278FirstBadVersion(v -> v >= 4)
                .firstBadVersion(5));
        assertEquals(1, new P0278FirstBadVersion(v -> v >= 1)
                .firstBadVersion(1));
        assertEquals(7, new P0278FirstBadVersion(v -> v >= 7)
                .firstBadVersion(10));
        assertEquals(10, new P0278FirstBadVersion(v -> v >= 10)
                .firstBadVersion(10));
    }

    @Test
    void perfectSquares() {
        P0279PerfectSquares s = new P0279PerfectSquares();
        assertEquals(3, s.numSquares(12));
        assertEquals(2, s.numSquares(13));
        assertEquals(1, s.numSquares(1));
        assertEquals(1, s.numSquares(16));
        assertEquals(2, s.numSquares(18));
        assertEquals(4, s.numSquares(7));
    }

    @Test
    void expressionAddOperators() {
        P0282ExpressionAddOperators s = new P0282ExpressionAddOperators();
        List<String> a = new ArrayList<>(s.addOperators("123", 6));
        Collections.sort(a);
        assertEquals(List.of("1*2*3", "1+2+3"), a);
        List<String> b = new ArrayList<>(s.addOperators("232", 8));
        Collections.sort(b);
        assertEquals(List.of("2*3+2", "2+3*2"), b);
        assertEquals(List.of(), s.addOperators("3456237490", 9191));
        assertEquals(List.of("0+0", "0-0", "0*0"), s.addOperators("00", 0));
    }

    @Test
    void moveZeroes() {
        P0283MoveZeroes s = new P0283MoveZeroes();
        int[] a = {0, 1, 0, 3, 12};
        s.moveZeroes(a);
        assertArrayEquals(new int[] {1, 3, 12, 0, 0}, a);
        int[] b = {0};
        s.moveZeroes(b);
        assertArrayEquals(new int[] {0}, b);
        int[] c = {1, 2, 3};
        s.moveZeroes(c);
        assertArrayEquals(new int[] {1, 2, 3}, c);
        int[] d = {0, 0, 1};
        s.moveZeroes(d);
        assertArrayEquals(new int[] {1, 0, 0}, d);
    }

    @Test
    void peekingIterator() {
        P0284PeekingIterator<Integer> it = new P0284PeekingIterator<>(
                List.of(1, 2, 3).iterator());
        assertEquals(1, it.peek());
        assertEquals(1, it.peek());
        assertEquals(1, it.next());
        assertEquals(2, it.peek());
        assertEquals(2, it.next());
        assertTrue(it.hasNext());
        assertEquals(3, it.peek());
        assertEquals(3, it.next());
        assertFalse(it.hasNext());
    }

    @Test
    void nimGame() {
        P0292NimGame s = new P0292NimGame();
        assertTrue(s.canWinNim(1));
        assertTrue(s.canWinNim(3));
        assertFalse(s.canWinNim(4));
        assertTrue(s.canWinNim(5));
        assertFalse(s.canWinNim(8));
    }

    @Test
    void bullsAndCows() {
        P0299BullsAndCows s = new P0299BullsAndCows();
        assertEquals("1A3B", s.getHint("1807", "7810"));
        assertEquals("1A1B", s.getHint("1123", "0111"));
        assertEquals("4A0B", s.getHint("1234", "1234"));
        assertEquals("0A4B", s.getHint("1234", "4321"));
        assertEquals("0A0B", s.getHint("11", "22"));
    }

    @Test
    void removeInvalidParentheses() {
        P0301RemoveInvalidParentheses s =
                new P0301RemoveInvalidParentheses();
        List<String> a = new ArrayList<>(
                s.removeInvalidParentheses("()())()"));
        Collections.sort(a);
        assertEquals(List.of("(())()", "()()()"), a);
        List<String> b = new ArrayList<>(
                s.removeInvalidParentheses("(a)())()"));
        Collections.sort(b);
        assertEquals(List.of("(a())()", "(a)()()"), b);
        assertEquals(List.of(""), s.removeInvalidParentheses(")("));
        assertEquals(List.of("abc"), s.removeInvalidParentheses("abc"));
    }

    @Test
    void rangeSumQueryImmutable() {
        P0303RangeSumQueryImmutable s =
                new P0303RangeSumQueryImmutable(
                        new int[] {-2, 0, 3, -5, 2, -1});
        assertEquals(1, s.sumRange(0, 2));
        assertEquals(-1, s.sumRange(2, 5));
        assertEquals(-3, s.sumRange(0, 5));
        assertEquals(-2, s.sumRange(0, 0));
        assertEquals(-1, s.sumRange(5, 5));
    }
}
