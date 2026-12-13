package com.saurabhjaju.leetcode.batch19;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.arrays.P0214ShortestPalindrome;
import com.saurabhjaju.leetcode.backtracking.P0216CombinationSumIII;
import com.saurabhjaju.leetcode.bitmanipulation.P0201BitwiseAndOfNumbersRange;
import com.saurabhjaju.leetcode.dynamicprogramming.P0174DungeonGame;
import com.saurabhjaju.leetcode.greedy.P0179LargestNumber;
import com.saurabhjaju.leetcode.linkedlist.P0203RemoveLinkedListElements;
import com.saurabhjaju.leetcode.mathgeometry.P0168ExcelSheetColumnTitle;
import com.saurabhjaju.leetcode.mathgeometry.P0171ExcelSheetColumnNumber;
import com.saurabhjaju.leetcode.mathgeometry.P0204CountPrimes;
import com.saurabhjaju.leetcode.model.ListNode;
import com.saurabhjaju.leetcode.slidingwindow.P0187RepeatedDnaSequences;
import java.util.List;
import org.junit.jupiter.api.Test;

class Batch19Test {

    @Test
    void excelColumnTitle() {
        P0168ExcelSheetColumnTitle s = new P0168ExcelSheetColumnTitle();
        assertEquals("A", s.convertToTitle(1));
        assertEquals("AB", s.convertToTitle(28));
        assertEquals("ZY", s.convertToTitle(701));
        assertEquals("FXSHRXW", s.convertToTitle(2147483647));
    }

    @Test
    void excelColumnNumber() {
        P0171ExcelSheetColumnNumber s = new P0171ExcelSheetColumnNumber();
        assertEquals(1, s.titleToNumber("A"));
        assertEquals(28, s.titleToNumber("AB"));
        assertEquals(701, s.titleToNumber("ZY"));
    }

    @Test
    void dungeonGame() {
        P0174DungeonGame s = new P0174DungeonGame();
        assertEquals(7, s.calculateMinimumHP(new int[][] {
            {-2, -3, 3}, {-5, -10, 1}, {10, 30, -5}}));
        assertEquals(1, s.calculateMinimumHP(new int[][] {{0}}));
        assertEquals(4, s.calculateMinimumHP(new int[][] {{-3, 5}}));
        assertEquals(1, s.calculateMinimumHP(new int[][] {{100}}));
    }

    @Test
    void largestNumber() {
        P0179LargestNumber s = new P0179LargestNumber();
        assertEquals("210", s.largestNumber(new int[] {10, 2}));
        assertEquals("9534330", s.largestNumber(new int[] {3, 30, 34, 5, 9}));
        assertEquals("0", s.largestNumber(new int[] {0, 0}));
        assertEquals("1", s.largestNumber(new int[] {1}));
    }

    @Test
    void repeatedDna() {
        P0187RepeatedDnaSequences s = new P0187RepeatedDnaSequences();
        List<String> r = s.findRepeatedDnaSequences("AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT");
        assertEquals(2, r.size());
        assertTrue(r.contains("AAAAACCCCC"));
        assertTrue(r.contains("CCCCCAAAAA"));
        assertEquals(List.of("AAAAAAAAAA"),
                s.findRepeatedDnaSequences("AAAAAAAAAAA"));
        assertTrue(s.findRepeatedDnaSequences("ACGT").isEmpty());
    }

    @Test
    void rangeBitwiseAnd() {
        P0201BitwiseAndOfNumbersRange s = new P0201BitwiseAndOfNumbersRange();
        assertEquals(4, s.rangeBitwiseAnd(5, 7));
        assertEquals(0, s.rangeBitwiseAnd(0, 0));
        assertEquals(0, s.rangeBitwiseAnd(1, 2147483647));
        assertEquals(8, s.rangeBitwiseAnd(8, 15));
    }

    @Test
    void removeElements() {
        P0203RemoveLinkedListElements s = new P0203RemoveLinkedListElements();
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(6,
                new ListNode(3, new ListNode(4, new ListNode(5, new ListNode(6)))))));
        ListNode out = s.removeElements(head, 6);
        StringBuilder sb = new StringBuilder();
        for (ListNode cur = out; cur != null; cur = cur.next) {
            sb.append(cur.val);
        }
        assertEquals("12345", sb.toString());
        assertNull(s.removeElements(new ListNode(7, new ListNode(7)), 7));
        assertNull(s.removeElements(null, 1));
    }

    @Test
    void countPrimes() {
        P0204CountPrimes s = new P0204CountPrimes();
        assertEquals(4, s.countPrimes(10));
        assertEquals(0, s.countPrimes(0));
        assertEquals(0, s.countPrimes(2));
        assertEquals(25, s.countPrimes(100));
    }

    @Test
    void shortestPalindrome() {
        P0214ShortestPalindrome s = new P0214ShortestPalindrome();
        assertEquals("aaacecaaa", s.shortestPalindrome("aacecaaa"));
        assertEquals("dcbabcd", s.shortestPalindrome("abcd"));
        assertEquals("", s.shortestPalindrome(""));
        assertEquals("a", s.shortestPalindrome("a"));
        assertEquals("aba", s.shortestPalindrome("aba"));
    }

    @Test
    void combinationSum3() {
        P0216CombinationSumIII s = new P0216CombinationSumIII();
        assertEquals(List.of(List.of(1, 2, 4)), s.combinationSum3(3, 7));
        List<List<Integer>> r = s.combinationSum3(3, 9);
        assertEquals(3, r.size());
        assertTrue(r.contains(List.of(1, 2, 6)));
        assertTrue(r.contains(List.of(1, 3, 5)));
        assertTrue(r.contains(List.of(2, 3, 4)));
        assertEquals(List.of(), s.combinationSum3(4, 1));
    }
}
