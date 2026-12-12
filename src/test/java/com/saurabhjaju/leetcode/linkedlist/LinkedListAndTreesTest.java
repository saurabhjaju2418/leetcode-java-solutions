
package com.saurabhjaju.leetcode.linkedlist;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.model.ListNode;
import com.saurabhjaju.leetcode.model.TreeNode;
import com.saurabhjaju.leetcode.trees.P0098ValidateBinarySearchTree;
import com.saurabhjaju.leetcode.trees.P0102BinaryTreeLevelOrderTraversal;
import com.saurabhjaju.leetcode.trees.P0104MaximumDepthOfBinaryTree;
import com.saurabhjaju.leetcode.trees.P0226InvertBinaryTree;
import com.saurabhjaju.leetcode.trees.P0230KthSmallestElementInABST;
import com.saurabhjaju.leetcode.trees.P0543DiameterOfBinaryTree;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class LinkedListAndTreesTest {

    private ListNode listOf(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    private List<Integer> valuesOf(ListNode head) {
        List<Integer> values = new ArrayList<>();
        for (ListNode node = head; node != null; node = node.next) {
            values.add(node.val);
        }
        return values;
    }

    @Test
    void reverseAndMerge() {
        assertEquals(List.of(5, 4, 3, 2, 1),
                valuesOf(new P0206ReverseLinkedList().reverseList(listOf(1, 2, 3, 4, 5))));
        assertEquals(List.of(1, 1, 2, 3, 4, 4),
                valuesOf(new P0021MergeTwoSortedLists()
                        .mergeTwoLists(listOf(1, 2, 4), listOf(1, 3, 4))));
        assertEquals(List.of(), valuesOf(new P0021MergeTwoSortedLists().mergeTwoLists(null, null)));
    }

    @Test
    void cycleDetection() {
        ListNode head = listOf(3, 2, 0, -4);
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }
        tail.next = head.next;
        assertTrue(new P0141LinkedListCycle().hasCycle(head));
        assertFalse(new P0141LinkedListCycle().hasCycle(listOf(1, 2)));
        assertFalse(new P0141LinkedListCycle().hasCycle(null));
    }

    @Test
    void removeNthFromEndIncludingHead() {
        assertEquals(List.of(1, 2, 3, 5), valuesOf(new P0019RemoveNthNodeFromEndOfList()
                .removeNthFromEnd(listOf(1, 2, 3, 4, 5), 2)));
        assertEquals(List.of(), valuesOf(new P0019RemoveNthNodeFromEndOfList()
                .removeNthFromEnd(listOf(1), 1)));
        assertEquals(List.of(2), valuesOf(new P0019RemoveNthNodeFromEndOfList()
                .removeNthFromEnd(listOf(1, 2), 2)));
    }

    @Test
    void addTwoNumbersWithCarry() {
        assertEquals(List.of(7, 0, 8), valuesOf(new P0002AddTwoNumbers()
                .addTwoNumbers(listOf(2, 4, 3), listOf(5, 6, 4))));
        assertEquals(List.of(0), valuesOf(new P0002AddTwoNumbers()
                .addTwoNumbers(listOf(0), listOf(0))));
        assertEquals(List.of(8, 9, 9, 9, 0, 0, 0, 1), valuesOf(new P0002AddTwoNumbers()
                .addTwoNumbers(listOf(9, 9, 9, 9, 9, 9, 9), listOf(9, 9, 9, 9))));
    }

    private TreeNode sampleTree() {
        return new TreeNode(4,
                new TreeNode(2, new TreeNode(1), new TreeNode(3)),
                new TreeNode(7, new TreeNode(6), new TreeNode(9)));
    }

    @Test
    void treeBasics() {
        assertEquals(3, new P0104MaximumDepthOfBinaryTree().maxDepth(sampleTree()));
        assertEquals(0, new P0104MaximumDepthOfBinaryTree().maxDepth(null));
        assertEquals(List.of(List.of(4), List.of(2, 7), List.of(1, 3, 6, 9)),
                new P0102BinaryTreeLevelOrderTraversal().levelOrder(sampleTree()));
        assertEquals(List.of(), new P0102BinaryTreeLevelOrderTraversal().levelOrder(null));

        TreeNode inverted = new P0226InvertBinaryTree().invertTree(sampleTree());
        assertEquals(List.of(List.of(4), List.of(7, 2), List.of(9, 6, 3, 1)),
                new P0102BinaryTreeLevelOrderTraversal().levelOrder(inverted));
    }

    @Test
    void diameterAndBstChecks() {
        TreeNode tree = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), new TreeNode(5)),
                new TreeNode(3));
        assertEquals(3, new P0543DiameterOfBinaryTree().diameterOfBinaryTree(tree));
        assertEquals(0, new P0543DiameterOfBinaryTree().diameterOfBinaryTree(new TreeNode(1)));

        assertTrue(new P0098ValidateBinarySearchTree().isValidBST(sampleTree()));
        TreeNode invalid = new TreeNode(5, new TreeNode(1),
                new TreeNode(4, new TreeNode(3), new TreeNode(6)));
        assertFalse(new P0098ValidateBinarySearchTree().isValidBST(invalid));

        assertEquals(1, new P0230KthSmallestElementInABST().kthSmallest(sampleTree(), 1));
        assertEquals(4, new P0230KthSmallestElementInABST().kthSmallest(sampleTree(), 4));
        assertEquals(9, new P0230KthSmallestElementInABST().kthSmallest(sampleTree(), 7));
    }
}
