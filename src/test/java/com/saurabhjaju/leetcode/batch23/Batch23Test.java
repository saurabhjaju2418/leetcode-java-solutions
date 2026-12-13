package com.saurabhjaju.leetcode.batch23;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.arrays.P0307RangeSumQueryMutable;
import com.saurabhjaju.leetcode.arrays.P0315CountOfSmallerNumbersAfterSelf;
import com.saurabhjaju.leetcode.backtracking.P0306AdditiveNumber;
import com.saurabhjaju.leetcode.bitmanipulation.P0318MaximumProductOfWordLengths;
import com.saurabhjaju.leetcode.graphs.P0310MinimumHeightTrees;
import com.saurabhjaju.leetcode.heap.P0313SuperUglyNumber;
import com.saurabhjaju.leetcode.mathgeometry.P0319BulbSwitcher;
import com.saurabhjaju.leetcode.matrix.P0304RangeSumQuery2DImmutable;
import com.saurabhjaju.leetcode.stack.P0316RemoveDuplicateLetters;
import com.saurabhjaju.leetcode.stack.P0321CreateMaximumNumber;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

class Batch23Test {

    @Test
    void rangeSumQuery2DImmutable() {
        P0304RangeSumQuery2DImmutable s = new P0304RangeSumQuery2DImmutable(
                new int[][] {{3, 0, 1, 4, 2}, {5, 6, 3, 2, 1},
                        {1, 2, 0, 1, 5}, {4, 1, 0, 1, 7}, {1, 0, 3, 0, 5}});
        assertEquals(8, s.sumRegion(2, 1, 4, 3));
        assertEquals(11, s.sumRegion(1, 1, 2, 2));
        assertEquals(12, s.sumRegion(1, 2, 2, 4));
        assertEquals(3, s.sumRegion(0, 0, 0, 0));
    }

    @Test
    void additiveNumber() {
        P0306AdditiveNumber s = new P0306AdditiveNumber();
        assertTrue(s.isAdditiveNumber("112358"));
        assertTrue(s.isAdditiveNumber("199100199"));
        assertTrue(s.isAdditiveNumber("101"));
        assertFalse(s.isAdditiveNumber("1023"));
        assertTrue(s.isAdditiveNumber("123"));
        assertFalse(s.isAdditiveNumber("111"));
    }

    @Test
    void rangeSumQueryMutable() {
        P0307RangeSumQueryMutable s =
                new P0307RangeSumQueryMutable(new int[] {1, 3, 5});
        assertEquals(9, s.sumRange(0, 2));
        s.update(1, 2);
        assertEquals(8, s.sumRange(0, 2));
        assertEquals(1, s.sumRange(0, 0));
        s.update(0, -1);
        assertEquals(6, s.sumRange(0, 2));
    }

    @Test
    void minimumHeightTrees() {
        P0310MinimumHeightTrees s = new P0310MinimumHeightTrees();
        assertEquals(List.of(1), s.findMinHeightTrees(4,
                new int[][] {{1, 0}, {1, 2}, {1, 3}}));
        List<Integer> b = new ArrayList<>(s.findMinHeightTrees(6,
                new int[][] {{3, 0}, {3, 1}, {3, 2}, {3, 4}, {5, 4}}));
        Collections.sort(b);
        assertEquals(List.of(3, 4), b);
        assertEquals(List.of(0), s.findMinHeightTrees(1, new int[][] {}));
        List<Integer> c = new ArrayList<>(s.findMinHeightTrees(2,
                new int[][] {{0, 1}}));
        Collections.sort(c);
        assertEquals(List.of(0, 1), c);
    }

    @Test
    void superUglyNumber() {
        P0313SuperUglyNumber s = new P0313SuperUglyNumber();
        assertEquals(32, s.nthSuperUglyNumber(12, new int[] {2, 7, 13, 19}));
        assertEquals(1, s.nthSuperUglyNumber(1, new int[] {2, 3, 5}));
        assertEquals(3, s.nthSuperUglyNumber(3, new int[] {2, 3, 5}));
        assertEquals(15, s.nthSuperUglyNumber(11, new int[] {2, 3, 5}));
    }

    @Test
    void countSmaller() {
        P0315CountOfSmallerNumbersAfterSelf s =
                new P0315CountOfSmallerNumbersAfterSelf();
        assertEquals(List.of(2, 1, 1, 0), s.countSmaller(new int[] {5, 2, 6, 1}));
        assertEquals(List.of(0), s.countSmaller(new int[] {-1}));
        assertEquals(List.of(0, 0), s.countSmaller(new int[] {-1, -1}));
        assertEquals(List.of(3, 2, 1, 0), s.countSmaller(new int[] {4, 3, 2, 1}));
    }

    @Test
    void removeDuplicateLetters() {
        P0316RemoveDuplicateLetters s = new P0316RemoveDuplicateLetters();
        assertEquals("abc", s.removeDuplicateLetters("bcabc"));
        assertEquals("acdb", s.removeDuplicateLetters("cbacdcbc"));
        assertEquals("a", s.removeDuplicateLetters("aaaa"));
        assertEquals("abc", s.removeDuplicateLetters("cbaabc"));
    }

    @Test
    void maxProduct() {
        P0318MaximumProductOfWordLengths s =
                new P0318MaximumProductOfWordLengths();
        assertEquals(16, s.maxProduct(
                new String[] {"abcw", "baz", "foo", "bar", "xtfn", "abcdef"}));
        assertEquals(4, s.maxProduct(new String[] {"a", "ab", "abc", "d", "cd",
                "bcd", "abcd"}));
        assertEquals(0, s.maxProduct(new String[] {"a", "aa", "aaa", "aaaa"}));
    }

    @Test
    void bulbSwitcher() {
        P0319BulbSwitcher s = new P0319BulbSwitcher();
        assertEquals(1, s.bulbSwitch(3));
        assertEquals(0, s.bulbSwitch(0));
        assertEquals(1, s.bulbSwitch(1));
        assertEquals(2, s.bulbSwitch(4));
        assertEquals(3, s.bulbSwitch(10));
    }

    @Test
    void createMaximumNumber() {
        P0321CreateMaximumNumber s = new P0321CreateMaximumNumber();
        assertArrayEquals(new int[] {9, 8, 6, 5, 3}, s.maxNumber(
                new int[] {3, 4, 6, 5}, new int[] {9, 1, 2, 5, 8, 3}, 5));
        assertArrayEquals(new int[] {6, 7, 6, 0, 4}, s.maxNumber(
                new int[] {6, 7}, new int[] {6, 0, 4}, 5));
        assertArrayEquals(new int[] {9, 8, 9}, s.maxNumber(
                new int[] {3, 9}, new int[] {8, 9}, 3));
    }
}
