package com.saurabhjaju.leetcode.batch16;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.arrays.P0065ValidNumber;
import com.saurabhjaju.leetcode.backtracking.P0047PermutationsII;
import com.saurabhjaju.leetcode.backtracking.P0093RestoreIpAddresses;
import com.saurabhjaju.leetcode.binarysearch.P0081SearchInRotatedSortedArrayII;
import com.saurabhjaju.leetcode.bitmanipulation.P0089GrayCode;
import com.saurabhjaju.leetcode.dynamicprogramming.P0087ScrambleString;
import com.saurabhjaju.leetcode.linkedlist.P0083RemoveDuplicatesFromSortedList;
import com.saurabhjaju.leetcode.mathgeometry.P0060PermutationSequence;
import com.saurabhjaju.leetcode.matrix.P0059SpiralMatrixII;
import com.saurabhjaju.leetcode.model.ListNode;
import com.saurabhjaju.leetcode.stack.P0085MaximalRectangle;
import java.util.List;
import org.junit.jupiter.api.Test;

class Batch16Test {

    @Test
    void permutationsII() {
        P0047PermutationsII s = new P0047PermutationsII();
        assertEquals(
                List.of(
                        List.of(1, 1, 2),
                        List.of(1, 2, 1),
                        List.of(2, 1, 1)),
                s.permuteUnique(new int[] {1, 1, 2}));
        assertEquals(6, s.permuteUnique(new int[] {1, 2, 3}).size());
        assertEquals(List.of(List.of(1)), s.permuteUnique(new int[] {1}));
    }

    @Test
    void spiralMatrixII() {
        P0059SpiralMatrixII s = new P0059SpiralMatrixII();
        int[][] expected = {{1, 2, 3}, {8, 9, 4}, {7, 6, 5}};
        int[][] actual = s.generateMatrix(3);
        for (int i = 0; i < 3; i++) {
            assertArrayEquals(expected[i], actual[i]);
        }
        assertArrayEquals(new int[] {1}, s.generateMatrix(1)[0]);
        assertArrayEquals(new int[] {1, 2}, s.generateMatrix(2)[0]);
        assertArrayEquals(new int[] {4, 3}, s.generateMatrix(2)[1]);
    }

    @Test
    void permutationSequence() {
        P0060PermutationSequence s = new P0060PermutationSequence();
        assertEquals("213", s.getPermutation(3, 3));
        assertEquals("2314", s.getPermutation(4, 9));
        assertEquals("123", s.getPermutation(3, 1));
        assertEquals("321", s.getPermutation(3, 6));
        assertEquals("1", s.getPermutation(1, 1));
    }

    @Test
    void validNumber() {
        P0065ValidNumber s = new P0065ValidNumber();
        assertTrue(s.isNumber("0"));
        assertTrue(s.isNumber("-0.1"));
        assertTrue(s.isNumber("+3.14"));
        assertTrue(s.isNumber("4."));
        assertTrue(s.isNumber("-.9"));
        assertTrue(s.isNumber("2e10"));
        assertTrue(s.isNumber("-90E3"));
        assertTrue(s.isNumber("3e+7"));
        assertTrue(s.isNumber("+6e-1"));
        assertTrue(s.isNumber("53.5e93"));
        assertTrue(s.isNumber("-123.456e789"));
        assertFalse(s.isNumber("abc"));
        assertFalse(s.isNumber("1a"));
        assertFalse(s.isNumber("1e"));
        assertFalse(s.isNumber("e3"));
        assertFalse(s.isNumber("99e2.5"));
        assertFalse(s.isNumber("--6"));
        assertFalse(s.isNumber("-+3"));
        assertFalse(s.isNumber("95a54e53"));
        assertFalse(s.isNumber("."));
        assertFalse(s.isNumber("+."));
        assertFalse(s.isNumber("1e+"));
    }

    @Test
    void searchRotatedII() {
        P0081SearchInRotatedSortedArrayII s =
                new P0081SearchInRotatedSortedArrayII();
        assertTrue(s.search(new int[] {2, 5, 6, 0, 0, 1, 2}, 0));
        assertFalse(s.search(new int[] {2, 5, 6, 0, 0, 1, 2}, 3));
        assertTrue(s.search(new int[] {1, 0, 1, 1, 1}, 0));
        assertTrue(s.search(new int[] {1, 1, 1, 1, 1}, 1));
        assertFalse(s.search(new int[] {1}, 0));
    }

    @Test
    void removeDuplicatesFromSortedList() {
        P0083RemoveDuplicatesFromSortedList s =
                new P0083RemoveDuplicatesFromSortedList();
        ListNode head = new ListNode(1,
                new ListNode(1, new ListNode(2, new ListNode(3,
                        new ListNode(3)))));
        ListNode out = s.deleteDuplicates(head);
        assertEquals(1, out.val);
        assertEquals(2, out.next.val);
        assertEquals(3, out.next.next.val);
        assertNull(out.next.next.next);
        assertNull(s.deleteDuplicates(null));
    }

    @Test
    void maximalRectangle() {
        P0085MaximalRectangle s = new P0085MaximalRectangle();
        char[][] matrix = {
            {'1', '0', '1', '0', '0'},
            {'1', '0', '1', '1', '1'},
            {'1', '1', '1', '1', '1'},
            {'1', '0', '0', '1', '0'}};
        assertEquals(6, s.maximalRectangle(matrix));
        assertEquals(0, s.maximalRectangle(new char[][] {{'0'}}));
        assertEquals(1, s.maximalRectangle(new char[][] {{'1'}}));
    }

    @Test
    void scrambleString() {
        P0087ScrambleString s = new P0087ScrambleString();
        assertTrue(s.isScramble("great", "rgeat"));
        assertFalse(s.isScramble("abcde", "caebd"));
        assertTrue(s.isScramble("a", "a"));
        assertTrue(s.isScramble("abcd", "cdab"));
        assertFalse(s.isScramble("ab", "aa"));
    }

    @Test
    void grayCode() {
        P0089GrayCode s = new P0089GrayCode();
        assertEquals(List.of(0, 1, 3, 2), s.grayCode(2));
        assertEquals(List.of(0, 1), s.grayCode(1));
        List<Integer> codes = s.grayCode(4);
        assertEquals(16, codes.size());
        for (int i = 1; i < codes.size(); i++) {
            int diff = codes.get(i) ^ codes.get(i - 1);
            assertTrue(diff != 0 && (diff & (diff - 1)) == 0);
        }
    }

    @Test
    void restoreIpAddresses() {
        P0093RestoreIpAddresses s = new P0093RestoreIpAddresses();
        assertEquals(
                List.of("255.255.11.135", "255.255.111.35"),
                s.restoreIpAddresses("25525511135"));
        assertEquals(List.of("0.0.0.0"), s.restoreIpAddresses("0000"));
        assertEquals(
                List.of(
                        "1.0.10.23", "1.0.102.3", "10.1.0.23",
                        "10.10.2.3", "101.0.2.3"),
                s.restoreIpAddresses("101023"));
        assertTrue(s.restoreIpAddresses("111").isEmpty());
    }
}
