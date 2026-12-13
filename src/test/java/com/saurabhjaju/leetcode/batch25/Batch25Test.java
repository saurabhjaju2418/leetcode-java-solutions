package com.saurabhjaju.leetcode.batch25;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.arrays.P0349IntersectionOfTwoArrays;
import com.saurabhjaju.leetcode.arrays.P0350IntersectionOfTwoArraysII;
import com.saurabhjaju.leetcode.dynamicprogramming.P0343IntegerBreak;
import com.saurabhjaju.leetcode.dynamicprogramming.P0354RussianDollEnvelopes;
import com.saurabhjaju.leetcode.dynamicprogramming.P0357CountNumbersWithUniqueDigits;
import com.saurabhjaju.leetcode.intervals.P0352DataStreamAsDisjointIntervals;
import com.saurabhjaju.leetcode.mathgeometry.P0342PowerOfFour;
import com.saurabhjaju.leetcode.matrix.P0363MaxSumOfRectangleNoLargerThanK;
import com.saurabhjaju.leetcode.twopointers.P0344ReverseString;
import com.saurabhjaju.leetcode.twopointers.P0345ReverseVowelsOfAString;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

class Batch25Test {

    @Test
    void powerOfFour() {
        P0342PowerOfFour s = new P0342PowerOfFour();
        assertTrue(s.isPowerOfFour(1));
        assertTrue(s.isPowerOfFour(16));
        assertTrue(s.isPowerOfFour(64));
        assertFalse(s.isPowerOfFour(5));
        assertFalse(s.isPowerOfFour(8));
        assertFalse(s.isPowerOfFour(0));
        assertFalse(s.isPowerOfFour(-4));
    }

    @Test
    void integerBreak() {
        P0343IntegerBreak s = new P0343IntegerBreak();
        assertEquals(1, s.integerBreak(2));
        assertEquals(2, s.integerBreak(3));
        assertEquals(36, s.integerBreak(10));
        assertEquals(9, s.integerBreak(6));
    }

    @Test
    void reverseString() {
        char[] a = {'h', 'e', 'l', 'l', 'o'};
        new P0344ReverseString().reverseString(a);
        assertArrayEquals(new char[]{'o', 'l', 'l', 'e', 'h'}, a);
        char[] b = {'H', 'a', 'n', 'n', 'a', 'h'};
        new P0344ReverseString().reverseString(b);
        assertArrayEquals(new char[]{'h', 'a', 'n', 'n', 'a', 'H'}, b);
    }

    @Test
    void reverseVowels() {
        P0345ReverseVowelsOfAString s = new P0345ReverseVowelsOfAString();
        assertEquals("holle", s.reverseVowels("hello"));
        assertEquals("leotcede", s.reverseVowels("leetcode"));
        assertEquals("aA", s.reverseVowels("Aa"));
        assertEquals("bcdf", s.reverseVowels("bcdf"));
    }

    @Test
    void intersection() {
        int[] r = new P0349IntersectionOfTwoArrays()
                .intersection(new int[]{1, 2, 2, 1}, new int[]{2, 2});
        assertArrayEquals(new int[]{2}, r);
        int[] r2 = new P0349IntersectionOfTwoArrays()
                .intersection(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4});
        Arrays.sort(r2);
        assertArrayEquals(new int[]{4, 9}, r2);
    }

    @Test
    void intersectionII() {
        int[] r = new P0350IntersectionOfTwoArraysII()
                .intersect(new int[]{1, 2, 2, 1}, new int[]{2, 2});
        Arrays.sort(r);
        assertArrayEquals(new int[]{2, 2}, r);
        int[] r2 = new P0350IntersectionOfTwoArraysII()
                .intersect(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4});
        Arrays.sort(r2);
        assertArrayEquals(new int[]{4, 9}, r2);
    }

    @Test
    void disjointIntervals() {
        P0352DataStreamAsDisjointIntervals s = new P0352DataStreamAsDisjointIntervals();
        s.addNum(1);
        assertArrayEquals(new int[][]{{1, 1}}, s.getIntervals());
        s.addNum(3);
        assertArrayEquals(new int[][]{{1, 1}, {3, 3}}, s.getIntervals());
        s.addNum(7);
        s.addNum(2);
        assertArrayEquals(new int[][]{{1, 3}, {7, 7}}, s.getIntervals());
        s.addNum(6);
        assertArrayEquals(new int[][]{{1, 3}, {6, 7}}, s.getIntervals());
        s.addNum(6);
        assertArrayEquals(new int[][]{{1, 3}, {6, 7}}, s.getIntervals());
    }

    @Test
    void russianDollEnvelopes() {
        P0354RussianDollEnvelopes s = new P0354RussianDollEnvelopes();
        assertEquals(3, s.maxEnvelopes(new int[][]{{5, 4}, {6, 4}, {6, 7}, {2, 3}}));
        assertEquals(1, s.maxEnvelopes(new int[][]{{1, 1}, {1, 1}, {1, 1}}));
        assertEquals(3, s.maxEnvelopes(new int[][]{{1, 3}, {3, 5}, {6, 7}, {6, 8}, {8, 4}, {9, 5}}));
    }

    @Test
    void countNumbersWithUniqueDigits() {
        P0357CountNumbersWithUniqueDigits s = new P0357CountNumbersWithUniqueDigits();
        assertEquals(1, s.countNumbersWithUniqueDigits(0));
        assertEquals(10, s.countNumbersWithUniqueDigits(1));
        assertEquals(91, s.countNumbersWithUniqueDigits(2));
        assertEquals(739, s.countNumbersWithUniqueDigits(3));
    }

    @Test
    void maxSumSubmatrix() {
        P0363MaxSumOfRectangleNoLargerThanK s = new P0363MaxSumOfRectangleNoLargerThanK();
        assertEquals(2, s.maxSumSubmatrix(new int[][]{{1, 0, 1}, {0, -2, 3}}, 2));
        assertEquals(3, s.maxSumSubmatrix(new int[][]{{2, 2, -1}}, 3));
        assertEquals(-1, s.maxSumSubmatrix(new int[][]{{-1}}, 0));
    }
}
