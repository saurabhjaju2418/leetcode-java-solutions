package com.saurabhjaju.leetcode.batch10;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.linkedlist.P0061RotateList;
import com.saurabhjaju.leetcode.linkedlist.P0082RemoveDuplicatesFromSortedListII;
import com.saurabhjaju.leetcode.linkedlist.P0086PartitionList;
import com.saurabhjaju.leetcode.linkedlist.P0092ReverseLinkedListII;
import com.saurabhjaju.leetcode.linkedlist.P0148SortList;
import com.saurabhjaju.leetcode.model.ListNode;
import com.saurabhjaju.leetcode.model.TreeNode;
import com.saurabhjaju.leetcode.stack.P0224BasicCalculator;
import com.saurabhjaju.leetcode.trees.P0101SymmetricTree;
import com.saurabhjaju.leetcode.trees.P0106ConstructBinaryTreeFromInorderAndPostorderTraversal;
import com.saurabhjaju.leetcode.trees.P0114FlattenBinaryTreeToLinkedList;
import com.saurabhjaju.leetcode.trees.P0117PopulatingNextRightPointersInEachNodeII;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class Batch10Test {

    private static ListNode list(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    private static int[] toArray(ListNode head) {
        List<Integer> values = new ArrayList<>();
        while (head != null) {
            values.add(head.val);
            head = head.next;
        }
        return values.stream().mapToInt(Integer::intValue).toArray();
    }

    @Test
    void basicCalculator() {
        P0224BasicCalculator s = new P0224BasicCalculator();
        assertEquals(2, s.calculate("1 + 1"));
        assertEquals(3, s.calculate(" 2-1 + 2 "));
        assertEquals(23, s.calculate("(1+(4+5+2)-3)+(6+8)"));
        assertEquals(-12, s.calculate("-(3+(4-5)) - 10"));
    }

    @Test
    void removeDuplicatesII() {
        P0082RemoveDuplicatesFromSortedListII s =
                new P0082RemoveDuplicatesFromSortedListII();
        assertArrayEquals(new int[] {1, 2, 5},
                toArray(s.deleteDuplicates(list(1, 2, 3, 3, 4, 4, 5))));
        assertArrayEquals(new int[] {2, 3},
                toArray(s.deleteDuplicates(list(1, 1, 1, 2, 3))));
        assertArrayEquals(new int[] {},
                toArray(s.deleteDuplicates(list(1, 1))));
    }

    @Test
    void partitionList() {
        P0086PartitionList s = new P0086PartitionList();
        assertArrayEquals(new int[] {1, 2, 2, 4, 3, 5},
                toArray(s.partition(list(1, 4, 3, 2, 5, 2), 3)));
        assertArrayEquals(new int[] {1, 2},
                toArray(s.partition(list(2, 1), 2)));
    }

    @Test
    void reverseLinkedListII() {
        P0092ReverseLinkedListII s = new P0092ReverseLinkedListII();
        assertArrayEquals(new int[] {1, 4, 3, 2, 5},
                toArray(s.reverseBetween(list(1, 2, 3, 4, 5), 2, 4)));
        assertArrayEquals(new int[] {5},
                toArray(s.reverseBetween(list(5), 1, 1)));
    }

    @Test
    void rotateList() {
        P0061RotateList s = new P0061RotateList();
        assertArrayEquals(new int[] {4, 5, 1, 2, 3},
                toArray(s.rotateRight(list(1, 2, 3, 4, 5), 2)));
        assertArrayEquals(new int[] {2, 0, 1},
                toArray(s.rotateRight(list(0, 1, 2), 4)));
        assertArrayEquals(new int[] {1, 2},
                toArray(s.rotateRight(list(1, 2), 2)));
    }

    @Test
    void sortList() {
        P0148SortList s = new P0148SortList();
        assertArrayEquals(new int[] {1, 2, 3, 4},
                toArray(s.sortList(list(4, 2, 1, 3))));
        assertArrayEquals(new int[] {-1, 0, 3, 4, 5},
                toArray(s.sortList(list(-1, 5, 3, 4, 0))));
        assertNull(s.sortList(null));
    }

    @Test
    void symmetricTree() {
        P0101SymmetricTree s = new P0101SymmetricTree();
        TreeNode symmetric = new TreeNode(1,
                new TreeNode(2, new TreeNode(3), new TreeNode(4)),
                new TreeNode(2, new TreeNode(4), new TreeNode(3)));
        TreeNode asymmetric = new TreeNode(1,
                new TreeNode(2, null, new TreeNode(3)),
                new TreeNode(2, null, new TreeNode(3)));
        assertTrue(s.isSymmetric(symmetric));
        assertFalse(s.isSymmetric(asymmetric));
    }

    @Test
    void constructFromInorderPostorder() {
        P0106ConstructBinaryTreeFromInorderAndPostorderTraversal s =
                new P0106ConstructBinaryTreeFromInorderAndPostorderTraversal();
        TreeNode root = s.buildTree(
                new int[] {9, 3, 15, 20, 7}, new int[] {9, 15, 7, 20, 3});
        assertEquals(3, root.val);
        assertEquals(9, root.left.val);
        assertEquals(20, root.right.val);
        assertEquals(15, root.right.left.val);
        assertEquals(7, root.right.right.val);
    }

    @Test
    void populatingNextRightPointersII() {
        P0117PopulatingNextRightPointersInEachNodeII.Node root =
                new P0117PopulatingNextRightPointersInEachNodeII.Node(1);
        root.left = new P0117PopulatingNextRightPointersInEachNodeII.Node(2);
        root.right = new P0117PopulatingNextRightPointersInEachNodeII.Node(3);
        root.left.left = new P0117PopulatingNextRightPointersInEachNodeII.Node(4);
        root.left.right = new P0117PopulatingNextRightPointersInEachNodeII.Node(5);
        root.right.right = new P0117PopulatingNextRightPointersInEachNodeII.Node(7);
        new P0117PopulatingNextRightPointersInEachNodeII().connect(root);
        assertNull(root.next);
        assertEquals(3, root.left.next.val);
        assertNull(root.right.next);
        assertEquals(5, root.left.left.next.val);
        assertEquals(7, root.left.right.next.val);
        assertNull(root.right.right.next);
    }

    @Test
    void flattenBinaryTree() {
        TreeNode root = new TreeNode(1,
                new TreeNode(2, new TreeNode(3), new TreeNode(4)),
                new TreeNode(5, null, new TreeNode(6)));
        new P0114FlattenBinaryTreeToLinkedList().flatten(root);
        List<Integer> values = new ArrayList<>();
        for (TreeNode node = root; node != null; node = node.right) {
            assertNull(node.left);
            values.add(node.val);
        }
        assertEquals(List.of(1, 2, 3, 4, 5, 6), values);
    }
}
