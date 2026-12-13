package com.saurabhjaju.leetcode.batch21;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.binarysearch.P0240SearchA2DMatrixII;
import com.saurabhjaju.leetcode.bitmanipulation.P0260SingleNumberIII;
import com.saurabhjaju.leetcode.dynamicprogramming.P0241DifferentWaysToAddParentheses;
import com.saurabhjaju.leetcode.heap.P0264UglyNumberII;
import com.saurabhjaju.leetcode.linkedlist.P0234PalindromeLinkedList;
import com.saurabhjaju.leetcode.linkedlist.P0237DeleteNodeInALinkedList;
import com.saurabhjaju.leetcode.mathgeometry.P0258AddDigits;
import com.saurabhjaju.leetcode.mathgeometry.P0263UglyNumber;
import com.saurabhjaju.leetcode.mathgeometry.P0273IntegerToEnglishWords;
import com.saurabhjaju.leetcode.model.ListNode;
import com.saurabhjaju.leetcode.model.TreeNode;
import com.saurabhjaju.leetcode.trees.P0257BinaryTreePaths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

class Batch21Test {

    private ListNode list(int... vals) {
        ListNode head = null;
        for (int i = vals.length - 1; i >= 0; i--) {
            head = new ListNode(vals[i], head);
        }
        return head;
    }

    private List<Integer> values(ListNode head) {
        List<Integer> out = new ArrayList<>();
        for (ListNode n = head; n != null; n = n.next) {
            out.add(n.val);
        }
        return out;
    }

    @Test
    void palindromeLinkedList() {
        P0234PalindromeLinkedList s = new P0234PalindromeLinkedList();
        ListNode a = list(1, 2, 2, 1);
        assertTrue(s.isPalindrome(a));
        assertEquals(List.of(1, 2, 2, 1), values(a));
        assertFalse(s.isPalindrome(list(1, 2)));
        assertTrue(s.isPalindrome(list(1, 2, 3, 2, 1)));
        assertTrue(s.isPalindrome(list(7)));
        assertFalse(s.isPalindrome(list(1, 2, 3)));
    }

    @Test
    void deleteNode() {
        P0237DeleteNodeInALinkedList s = new P0237DeleteNodeInALinkedList();
        ListNode head = list(4, 5, 1, 9);
        s.deleteNode(head.next);
        assertEquals(List.of(4, 1, 9), values(head));
        ListNode head2 = list(4, 5, 1, 9);
        s.deleteNode(head2.next.next);
        assertEquals(List.of(4, 5, 9), values(head2));
    }

    @Test
    void searchMatrixII() {
        P0240SearchA2DMatrixII s = new P0240SearchA2DMatrixII();
        int[][] m = {
            {1, 4, 7, 11, 15},
            {2, 5, 8, 12, 19},
            {3, 6, 9, 16, 22},
            {10, 13, 14, 17, 24},
            {18, 21, 23, 26, 30}};
        assertTrue(s.searchMatrix(m, 5));
        assertFalse(s.searchMatrix(m, 20));
        assertTrue(s.searchMatrix(m, 30));
        assertFalse(s.searchMatrix(new int[][] {{-5}}, -10));
    }

    @Test
    void diffWays() {
        P0241DifferentWaysToAddParentheses s =
                new P0241DifferentWaysToAddParentheses();
        List<Integer> a = new ArrayList<>(s.diffWaysToCompute("2-1-1"));
        Collections.sort(a);
        assertEquals(List.of(0, 2), a);
        List<Integer> b = new ArrayList<>(s.diffWaysToCompute("2*3-4*5"));
        Collections.sort(b);
        assertEquals(List.of(-34, -14, -10, -10, 10), b);
        assertEquals(List.of(11), s.diffWaysToCompute("11"));
    }

    @Test
    void binaryTreePaths() {
        P0257BinaryTreePaths s = new P0257BinaryTreePaths();
        TreeNode root = new TreeNode(1,
                new TreeNode(2, null, new TreeNode(5)), new TreeNode(3));
        assertEquals(List.of("1->2->5", "1->3"), s.binaryTreePaths(root));
        assertEquals(List.of("1"), s.binaryTreePaths(new TreeNode(1)));
    }

    @Test
    void addDigits() {
        P0258AddDigits s = new P0258AddDigits();
        assertEquals(2, s.addDigits(38));
        assertEquals(0, s.addDigits(0));
        assertEquals(9, s.addDigits(9));
        assertEquals(1, s.addDigits(10));
        assertEquals(6, s.addDigits(12345));
    }

    @Test
    void singleNumberIII() {
        P0260SingleNumberIII s = new P0260SingleNumberIII();
        int[] a = s.singleNumber(new int[] {1, 2, 1, 3, 2, 5});
        java.util.Arrays.sort(a);
        assertArrayEquals(new int[] {3, 5}, a);
        int[] b = s.singleNumber(new int[] {-1, 0});
        java.util.Arrays.sort(b);
        assertArrayEquals(new int[] {-1, 0}, b);
        int[] c = s.singleNumber(new int[] {0, 1});
        java.util.Arrays.sort(c);
        assertArrayEquals(new int[] {0, 1}, c);
    }

    @Test
    void uglyNumber() {
        P0263UglyNumber s = new P0263UglyNumber();
        assertTrue(s.isUgly(6));
        assertTrue(s.isUgly(1));
        assertFalse(s.isUgly(14));
        assertFalse(s.isUgly(0));
        assertFalse(s.isUgly(-6));
        assertTrue(s.isUgly(30));
    }

    @Test
    void uglyNumberII() {
        P0264UglyNumberII s = new P0264UglyNumberII();
        assertEquals(1, s.nthUglyNumber(1));
        assertEquals(12, s.nthUglyNumber(10));
        assertEquals(1536, s.nthUglyNumber(100));
        assertEquals(2123366400, s.nthUglyNumber(1690));
    }

    @Test
    void integerToEnglishWords() {
        P0273IntegerToEnglishWords s = new P0273IntegerToEnglishWords();
        assertEquals("Zero", s.numberToWords(0));
        assertEquals("One Hundred Twenty Three", s.numberToWords(123));
        assertEquals("Twelve Thousand Three Hundred Forty Five",
                s.numberToWords(12345));
        assertEquals("One Million Two Hundred Thirty Four Thousand "
                + "Five Hundred Sixty Seven", s.numberToWords(1234567));
        assertEquals("One Billion Two Hundred Thirty Four Million "
                + "Five Hundred Sixty Seven Thousand Eight Hundred "
                + "Ninety One", s.numberToWords(1234567891));
        assertEquals("One Thousand", s.numberToWords(1000));
        assertEquals("Twenty", s.numberToWords(20));
    }
}
