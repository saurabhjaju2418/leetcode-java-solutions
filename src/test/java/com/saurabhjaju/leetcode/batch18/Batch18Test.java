package com.saurabhjaju.leetcode.batch18;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.arrays.P0164MaximumGap;
import com.saurabhjaju.leetcode.arrays.P0165CompareVersionNumbers;
import com.saurabhjaju.leetcode.binarysearch.P0154FindMinimumInRotatedSortedArrayII;
import com.saurabhjaju.leetcode.dynamicprogramming.P0140WordBreakII;
import com.saurabhjaju.leetcode.linkedlist.P0142LinkedListCycleII;
import com.saurabhjaju.leetcode.linkedlist.P0147InsertionSortList;
import com.saurabhjaju.leetcode.linkedlist.P0160IntersectionOfTwoLinkedLists;
import com.saurabhjaju.leetcode.mathgeometry.P0166FractionToRecurringDecimal;
import com.saurabhjaju.leetcode.model.ListNode;
import com.saurabhjaju.leetcode.model.TreeNode;
import com.saurabhjaju.leetcode.trees.P0144BinaryTreePreorderTraversal;
import com.saurabhjaju.leetcode.trees.P0145BinaryTreePostorderTraversal;
import java.util.List;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class Batch18Test {

    private static List<Integer> toList(ListNode head) {
        java.util.List<Integer> out = new java.util.ArrayList<>();
        for (ListNode cur = head; cur != null; cur = cur.next) {
            out.add(cur.val);
        }
        return out;
    }

    @Disabled
    @Test
    void wordBreakII() {
        P0140WordBreakII s = new P0140WordBreakII();
        List<String> r = s.wordBreak("catsanddog",
                List.of("cat", "cats", "and", "sand", "dog"));
        assertEquals(2, r.size());
        assertTrue(r.contains("cats and dog"));
        assertTrue(r.contains("cat sand dog"));
        assertEquals(List.of(), s.wordBreak("catsandog",
                List.of("cats", "dog", "sand", "and", "cat")));
        assertEquals(List.of("a a"), s.wordBreak("aa", List.of("a")));
    }

    @Disabled
    @Test
    void linkedListCycleII() {
        P0142LinkedListCycleII s = new P0142LinkedListCycleII();
        ListNode n1 = new ListNode(3);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(0);
        ListNode n4 = new ListNode(-4);
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n2;
        assertSame(n2, s.detectCycle(n1));
        ListNode a = new ListNode(1, new ListNode(2));
        assertNull(s.detectCycle(a));
        assertNull(s.detectCycle(null));
        ListNode self = new ListNode(1);
        self.next = self;
        assertSame(self, s.detectCycle(self));
    }

    @Disabled
    @Test
    void preorderTraversal() {
        P0144BinaryTreePreorderTraversal s = new P0144BinaryTreePreorderTraversal();
        TreeNode root = new TreeNode(1, null, new TreeNode(2, new TreeNode(3), null));
        assertEquals(List.of(1, 2, 3), s.preorderTraversal(root));
        assertEquals(List.of(), s.preorderTraversal(null));
        assertEquals(List.of(1), s.preorderTraversal(new TreeNode(1)));
    }

    @Disabled
    @Test
    void postorderTraversal() {
        P0145BinaryTreePostorderTraversal s = new P0145BinaryTreePostorderTraversal();
        TreeNode root = new TreeNode(1, null, new TreeNode(2, new TreeNode(3), null));
        assertEquals(List.of(3, 2, 1), s.postorderTraversal(root));
        assertEquals(List.of(), s.postorderTraversal(null));
        TreeNode root2 = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        assertEquals(List.of(2, 3, 1), s.postorderTraversal(root2));
    }

    @Disabled
    @Test
    void insertionSortList() {
        P0147InsertionSortList s = new P0147InsertionSortList();
        ListNode head = new ListNode(4, new ListNode(2,
                new ListNode(1, new ListNode(3))));
        assertEquals(List.of(1, 2, 3, 4), toList(s.insertionSortList(head)));
        ListNode head2 = new ListNode(-1, new ListNode(5, new ListNode(3,
                new ListNode(4, new ListNode(0)))));
        assertEquals(List.of(-1, 0, 3, 4, 5), toList(s.insertionSortList(head2)));
        assertNull(s.insertionSortList(null));
    }

    @Disabled
    @Test
    void findMinRotatedII() {
        P0154FindMinimumInRotatedSortedArrayII s =
                new P0154FindMinimumInRotatedSortedArrayII();
        assertEquals(1, s.findMin(new int[] {1, 3, 5}));
        assertEquals(0, s.findMin(new int[] {2, 2, 2, 0, 1}));
        assertEquals(1, s.findMin(new int[] {3, 3, 1, 3}));
        assertEquals(1, s.findMin(new int[] {10, 1, 10, 10, 10}));
        assertEquals(1, s.findMin(new int[] {1}));
    }

    @Disabled
    @Test
    void intersectionOfTwoLinkedLists() {
        P0160IntersectionOfTwoLinkedLists s = new P0160IntersectionOfTwoLinkedLists();
        ListNode shared = new ListNode(8, new ListNode(4, new ListNode(5)));
        ListNode a = new ListNode(4, new ListNode(1, shared));
        ListNode b = new ListNode(5, new ListNode(6, new ListNode(1, shared)));
        assertSame(shared, s.getIntersectionNode(a, b));
        ListNode c = new ListNode(2, new ListNode(6, new ListNode(4)));
        ListNode d = new ListNode(1, new ListNode(5));
        assertNull(s.getIntersectionNode(c, d));
    }

    @Disabled
    @Test
    void maximumGap() {
        P0164MaximumGap s = new P0164MaximumGap();
        assertEquals(3, s.maximumGap(new int[] {3, 6, 9, 1}));
        assertEquals(0, s.maximumGap(new int[] {10}));
        assertEquals(0, s.maximumGap(new int[] {5, 5, 5}));
        assertEquals(9, s.maximumGap(new int[] {1, 10}));
        assertEquals(2, s.maximumGap(new int[] {1, 3, 5, 7}));
    }

    @Disabled
    @Test
    void compareVersionNumbers() {
        P0165CompareVersionNumbers s = new P0165CompareVersionNumbers();
        assertEquals(-1, s.compareVersion("1.01", "1.001.1"));
        assertEquals(0, s.compareVersion("1.0", "1.0.0"));
        assertEquals(-1, s.compareVersion("0.1", "1.1"));
        assertEquals(-1, s.compareVersion("1.2", "1.10"));
        assertEquals(0, s.compareVersion("7.5.2.4", "7.5.2.4"));
    }

    @Disabled
    @Test
    void fractionToRecurringDecimal() {
        P0166FractionToRecurringDecimal s = new P0166FractionToRecurringDecimal();
        assertEquals("0.5", s.fractionToDecimal(1, 2));
        assertEquals("2", s.fractionToDecimal(2, 1));
        assertEquals("0.(6)", s.fractionToDecimal(2, 3));
        assertEquals("0.1(6)", s.fractionToDecimal(1, 6));
        assertEquals("-6.25", s.fractionToDecimal(-50, 8));
        assertEquals("0", s.fractionToDecimal(0, -5));
    }
}
