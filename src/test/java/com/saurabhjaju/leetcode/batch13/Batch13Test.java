package com.saurabhjaju.leetcode.batch13;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.arrays.P0068TextJustification;
import com.saurabhjaju.leetcode.binarysearch.P0034FindFirstAndLastPositionOfElementInSortedArray;
import com.saurabhjaju.leetcode.bitmanipulation.P0067AddBinary;
import com.saurabhjaju.leetcode.bitmanipulation.P0137SingleNumberII;
import com.saurabhjaju.leetcode.greedy.P0122BestTimeToBuyAndSellStockII;
import com.saurabhjaju.leetcode.heap.P0373FindKPairsWithSmallestSums;
import com.saurabhjaju.leetcode.heap.P0502IPO;
import com.saurabhjaju.leetcode.mathgeometry.P0009PalindromeNumber;
import com.saurabhjaju.leetcode.stack.P0227BasicCalculatorII;
import com.saurabhjaju.leetcode.dynamicprogramming.P0120Triangle;
import java.util.List;
import org.junit.jupiter.api.Test;

class Batch13Test {

    @Test
    void bestTimeToBuyAndSellStockII() {
        P0122BestTimeToBuyAndSellStockII s =
                new P0122BestTimeToBuyAndSellStockII();
        assertEquals(7, s.maxProfit(new int[] {7, 1, 5, 3, 6, 4}));
        assertEquals(4, s.maxProfit(new int[] {1, 2, 3, 4, 5}));
        assertEquals(0, s.maxProfit(new int[] {7, 6, 4, 3, 1}));
        assertEquals(0, s.maxProfit(new int[] {5}));
    }

    @Test
    void textJustification() {
        P0068TextJustification s = new P0068TextJustification();
        assertEquals(List.of("a   bb", "ccc   "),
                s.fullJustify(new String[] {"a", "bb", "ccc"}, 6));
        assertEquals(List.of("ab cd", "ef   "),
                s.fullJustify(new String[] {"ab", "cd", "ef"}, 5));
        assertEquals(List.of("hello world"),
                s.fullJustify(new String[] {"hello", "world"}, 11));
    }

    @Test
    void basicCalculatorII() {
        P0227BasicCalculatorII s = new P0227BasicCalculatorII();
        assertEquals(7, s.calculate("3+2*2"));
        assertEquals(1, s.calculate(" 3/2 "));
        assertEquals(5, s.calculate("3+5 / 2"));
        assertEquals(42, s.calculate("42"));
    }

    @Test
    void triangle() {
        P0120Triangle s = new P0120Triangle();
        assertEquals(11, s.minimumTotal(List.of(
                List.of(2), List.of(3, 4), List.of(6, 5, 7),
                List.of(4, 1, 8, 3))));
        assertEquals(-10, s.minimumTotal(List.of(List.of(-10))));
        assertEquals(4, s.minimumTotal(List.of(
                List.of(1), List.of(2, 3), List.of(1, 5, 1))));
    }

    @Test
    void searchRange() {
        P0034FindFirstAndLastPositionOfElementInSortedArray s =
                new P0034FindFirstAndLastPositionOfElementInSortedArray();
        assertArrayEquals(new int[] {3, 4},
                s.searchRange(new int[] {5, 7, 7, 8, 8, 10}, 8));
        assertArrayEquals(new int[] {-1, -1},
                s.searchRange(new int[] {5, 7, 7, 8, 8, 10}, 6));
        assertArrayEquals(new int[] {-1, -1},
                s.searchRange(new int[] {}, 0));
        assertArrayEquals(new int[] {0, 0},
                s.searchRange(new int[] {1}, 1));
    }

    @Test
    void kSmallestPairs() {
        P0373FindKPairsWithSmallestSums s =
                new P0373FindKPairsWithSmallestSums();
        assertEquals(List.of(List.of(1, 2), List.of(1, 4), List.of(1, 6)),
                s.kSmallestPairs(new int[] {1, 7, 11},
                        new int[] {2, 4, 6}, 3));
        assertEquals(List.of(List.of(1, 1), List.of(1, 1)),
                s.kSmallestPairs(new int[] {1, 1, 2},
                        new int[] {1, 2, 3}, 2));
    }

    @Test
    void ipo() {
        P0502IPO s = new P0502IPO();
        assertEquals(4, s.findMaximizedCapital(2, 0,
                new int[] {1, 2, 3}, new int[] {0, 1, 1}));
        assertEquals(1, s.findMaximizedCapital(1, 0,
                new int[] {1, 2, 3}, new int[] {0, 1, 2}));
        assertEquals(0, s.findMaximizedCapital(2, 0,
                new int[] {5}, new int[] {3}));
    }

    @Test
    void addBinary() {
        P0067AddBinary s = new P0067AddBinary();
        assertEquals("100", s.addBinary("11", "1"));
        assertEquals("10101", s.addBinary("1010", "1011"));
        assertEquals("0", s.addBinary("0", "0"));
    }

    @Test
    void singleNumberII() {
        P0137SingleNumberII s = new P0137SingleNumberII();
        assertEquals(3, s.singleNumber(new int[] {2, 2, 3, 2}));
        assertEquals(99, s.singleNumber(
                new int[] {0, 1, 0, 1, 0, 1, 99}));
        assertEquals(-4, s.singleNumber(new int[] {-4, 5, 5, 5}));
    }

    @Test
    void palindromeNumber() {
        P0009PalindromeNumber s = new P0009PalindromeNumber();
        assertTrue(s.isPalindrome(121));
        assertTrue(s.isPalindrome(0));
        assertTrue(s.isPalindrome(1221));
        assertFalse(s.isPalindrome(-121));
        assertFalse(s.isPalindrome(10));
    }
}
