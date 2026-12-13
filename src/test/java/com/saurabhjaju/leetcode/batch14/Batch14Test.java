package com.saurabhjaju.leetcode.batch14;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.saurabhjaju.leetcode.arrays.P0008StringToIntegerAtoi;
import com.saurabhjaju.leetcode.binarysearch.P0069SqrtX;
import com.saurabhjaju.leetcode.dynamicprogramming.P0063UniquePathsII;
import com.saurabhjaju.leetcode.dynamicprogramming.P0064MinimumPathSum;
import com.saurabhjaju.leetcode.dynamicprogramming.P0118PascalsTriangle;
import com.saurabhjaju.leetcode.dynamicprogramming.P0123BestTimeToBuyAndSellStockIII;
import com.saurabhjaju.leetcode.dynamicprogramming.P0188BestTimeToBuyAndSellStockIV;
import com.saurabhjaju.leetcode.mathgeometry.P0149MaxPointsOnALine;
import com.saurabhjaju.leetcode.mathgeometry.P0172FactorialTrailingZeroes;
import com.saurabhjaju.leetcode.twopointers.P0075SortColors;
import java.util.List;
import org.junit.jupiter.api.Test;

class Batch14Test {

    @Test
    void uniquePathsII() {
        P0063UniquePathsII s = new P0063UniquePathsII();
        assertEquals(2, s.uniquePathsWithObstacles(new int[][] {
                {0, 0, 0}, {0, 1, 0}, {0, 0, 0}}));
        assertEquals(1, s.uniquePathsWithObstacles(new int[][] {
                {0, 1}, {0, 0}}));
        assertEquals(0, s.uniquePathsWithObstacles(new int[][] {{1}}));
    }

    @Test
    void minimumPathSum() {
        P0064MinimumPathSum s = new P0064MinimumPathSum();
        assertEquals(7, s.minPathSum(new int[][] {
                {1, 3, 1}, {1, 5, 1}, {4, 2, 1}}));
        assertEquals(12, s.minPathSum(new int[][] {{1, 2, 3}, {4, 5, 6}}));
    }

    @Test
    void bestTimeToBuyAndSellStockIII() {
        P0123BestTimeToBuyAndSellStockIII s =
                new P0123BestTimeToBuyAndSellStockIII();
        assertEquals(6, s.maxProfit(new int[] {3, 3, 5, 0, 0, 3, 1, 4}));
        assertEquals(4, s.maxProfit(new int[] {1, 2, 3, 4, 5}));
        assertEquals(0, s.maxProfit(new int[] {7, 6, 4, 3, 1}));
    }

    @Test
    void bestTimeToBuyAndSellStockIV() {
        P0188BestTimeToBuyAndSellStockIV s =
                new P0188BestTimeToBuyAndSellStockIV();
        assertEquals(2, s.maxProfit(2, new int[] {2, 4, 1}));
        assertEquals(7, s.maxProfit(2, new int[] {3, 2, 6, 5, 0, 3}));
        assertEquals(0, s.maxProfit(0, new int[] {1, 2, 3}));
        assertEquals(1, s.maxProfit(100, new int[] {1, 2}));
    }

    @Test
    void factorialTrailingZeroes() {
        P0172FactorialTrailingZeroes s = new P0172FactorialTrailingZeroes();
        assertEquals(0, s.trailingZeroes(3));
        assertEquals(1, s.trailingZeroes(5));
        assertEquals(0, s.trailingZeroes(0));
        assertEquals(6, s.trailingZeroes(25));
        assertEquals(24, s.trailingZeroes(100));
    }

    @Test
    void sqrtX() {
        P0069SqrtX s = new P0069SqrtX();
        assertEquals(2, s.mySqrt(4));
        assertEquals(2, s.mySqrt(8));
        assertEquals(0, s.mySqrt(0));
        assertEquals(1, s.mySqrt(1));
        assertEquals(46340, s.mySqrt(2147395600));
    }

    @Test
    void maxPointsOnALine() {
        P0149MaxPointsOnALine s = new P0149MaxPointsOnALine();
        assertEquals(3, s.maxPoints(new int[][] {{1, 1}, {2, 2}, {3, 3}}));
        assertEquals(4, s.maxPoints(new int[][] {
                {1, 1}, {3, 2}, {5, 3}, {4, 1}, {2, 3}, {1, 4}}));
        assertEquals(1, s.maxPoints(new int[][] {{5, 5}}));
    }

    @Test
    void pascalsTriangle() {
        P0118PascalsTriangle s = new P0118PascalsTriangle();
        assertEquals(List.of(List.of(1)), s.generate(1));
        List<List<Integer>> five = s.generate(5);
        assertEquals(5, five.size());
        assertEquals(List.of(1, 4, 6, 4, 1), five.get(4));
    }

    @Test
    void sortColors() {
        P0075SortColors s = new P0075SortColors();
        int[] a = {2, 0, 2, 1, 1, 0};
        s.sortColors(a);
        assertArrayEquals(new int[] {0, 0, 1, 1, 2, 2}, a);
        int[] b = {2, 0, 1};
        s.sortColors(b);
        assertArrayEquals(new int[] {0, 1, 2}, b);
    }

    @Test
    void stringToIntegerAtoi() {
        P0008StringToIntegerAtoi s = new P0008StringToIntegerAtoi();
        assertEquals(42, s.myAtoi("42"));
        assertEquals(-42, s.myAtoi(" -042"));
        assertEquals(1337, s.myAtoi("1337c0d3"));
        assertEquals(0, s.myAtoi("0-1"));
        assertEquals(0, s.myAtoi("words and 987"));
        assertEquals(Integer.MIN_VALUE, s.myAtoi("-91283472332"));
        assertEquals(1, s.myAtoi("+1"));
    }
}
