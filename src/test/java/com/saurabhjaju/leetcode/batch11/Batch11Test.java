package com.saurabhjaju.leetcode.batch11;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.model.TreeNode;
import com.saurabhjaju.leetcode.trees.P0103BinaryTreeZigzagLevelOrderTraversal;
import com.saurabhjaju.leetcode.trees.P0111MinimumDepthOfBinaryTree;
import com.saurabhjaju.leetcode.trees.P0112PathSum;
import com.saurabhjaju.leetcode.trees.P0116PopulatingNextRightPointersInEachNode;
import com.saurabhjaju.leetcode.trees.P0129SumRootToLeafNumbers;
import com.saurabhjaju.leetcode.trees.P0173BinarySearchTreeIterator;
import com.saurabhjaju.leetcode.trees.P0222CountCompleteTreeNodes;
import com.saurabhjaju.leetcode.trees.P0236LowestCommonAncestorOfABinaryTree;
import com.saurabhjaju.leetcode.trees.P0530MinimumAbsoluteDifferenceInBST;
import com.saurabhjaju.leetcode.trees.P0637AverageOfLevelsInBinaryTree;
import java.util.List;
import org.junit.jupiter.api.Test;

class Batch11Test {

    @Test
    void pathSum() {
        P0112PathSum s = new P0112PathSum();
        TreeNode root = new TreeNode(5,
                new TreeNode(4, new TreeNode(11,
                        new TreeNode(7), new TreeNode(2)), null),
                new TreeNode(8, new TreeNode(13),
                        new TreeNode(4, null, new TreeNode(1))));
        assertTrue(s.hasPathSum(root, 22));
        assertFalse(s.hasPathSum(root, 5));
        assertFalse(s.hasPathSum(null, 0));
    }

    @Test
    void sumRootToLeafNumbers() {
        P0129SumRootToLeafNumbers s = new P0129SumRootToLeafNumbers();
        TreeNode root = new TreeNode(4,
                new TreeNode(9, new TreeNode(5), new TreeNode(1)),
                new TreeNode(0));
        assertEquals(1026, s.sumNumbers(root));
        assertEquals(25, s.sumNumbers(
                new TreeNode(1, new TreeNode(2), new TreeNode(3))));
    }

    @Test
    void bstIterator() {
        TreeNode root = new TreeNode(7,
                new TreeNode(3),
                new TreeNode(15, new TreeNode(9), new TreeNode(20)));
        P0173BinarySearchTreeIterator it =
                new P0173BinarySearchTreeIterator(root);
        assertEquals(3, it.next());
        assertEquals(7, it.next());
        assertTrue(it.hasNext());
        assertEquals(9, it.next());
        assertTrue(it.hasNext());
        assertEquals(15, it.next());
        assertTrue(it.hasNext());
        assertEquals(20, it.next());
        assertFalse(it.hasNext());
    }

    @Test
    void countCompleteTreeNodes() {
        P0222CountCompleteTreeNodes s = new P0222CountCompleteTreeNodes();
        TreeNode root = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), new TreeNode(5)),
                new TreeNode(3, new TreeNode(6), null));
        assertEquals(6, s.countNodes(root));
        assertEquals(0, s.countNodes(null));
        assertEquals(1, s.countNodes(new TreeNode(1)));
    }

    @Test
    void lowestCommonAncestor() {
        TreeNode five = new TreeNode(5,
                new TreeNode(6),
                new TreeNode(2, new TreeNode(7), new TreeNode(4)));
        TreeNode one = new TreeNode(1,
                new TreeNode(0), new TreeNode(8));
        TreeNode root = new TreeNode(3, five, one);
        P0236LowestCommonAncestorOfABinaryTree s =
                new P0236LowestCommonAncestorOfABinaryTree();
        assertEquals(3, s.lowestCommonAncestor(root, five, one).val);
        assertEquals(5, s.lowestCommonAncestor(
                root, five, five.right.right).val);
    }

    @Test
    void averageOfLevels() {
        P0637AverageOfLevelsInBinaryTree s =
                new P0637AverageOfLevelsInBinaryTree();
        TreeNode root = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        assertEquals(List.of(3.0, 14.5, 11.0), s.averageOfLevels(root));
    }

    @Test
    void zigzagLevelOrder() {
        P0103BinaryTreeZigzagLevelOrderTraversal s =
                new P0103BinaryTreeZigzagLevelOrderTraversal();
        TreeNode root = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        assertEquals(List.of(List.of(3), List.of(20, 9), List.of(15, 7)),
                s.zigzagLevelOrder(root));
        assertEquals(List.of(), s.zigzagLevelOrder(null));
    }

    @Test
    void minimumAbsoluteDifferenceInBst() {
        P0530MinimumAbsoluteDifferenceInBST s =
                new P0530MinimumAbsoluteDifferenceInBST();
        TreeNode root = new TreeNode(4,
                new TreeNode(2, new TreeNode(1), new TreeNode(3)),
                new TreeNode(6));
        assertEquals(1, s.getMinimumDifference(root));
        TreeNode root2 = new TreeNode(1,
                new TreeNode(0),
                new TreeNode(48, new TreeNode(12), new TreeNode(49)));
        assertEquals(1, s.getMinimumDifference(root2));
    }

    @Test
    void minimumDepth() {
        P0111MinimumDepthOfBinaryTree s =
                new P0111MinimumDepthOfBinaryTree();
        TreeNode root = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        assertEquals(2, s.minDepth(root));
        TreeNode skewed = new TreeNode(2, null,
                new TreeNode(3, null,
                        new TreeNode(4, null,
                                new TreeNode(5, null, new TreeNode(6)))));
        assertEquals(5, s.minDepth(skewed));
        assertEquals(0, s.minDepth(null));
    }

    @Test
    void populatingNextRightPointers() {
        P0116PopulatingNextRightPointersInEachNode.Node root =
                new P0116PopulatingNextRightPointersInEachNode.Node(1);
        root.left = new P0116PopulatingNextRightPointersInEachNode.Node(2);
        root.right = new P0116PopulatingNextRightPointersInEachNode.Node(3);
        root.left.left =
                new P0116PopulatingNextRightPointersInEachNode.Node(4);
        root.left.right =
                new P0116PopulatingNextRightPointersInEachNode.Node(5);
        root.right.left =
                new P0116PopulatingNextRightPointersInEachNode.Node(6);
        root.right.right =
                new P0116PopulatingNextRightPointersInEachNode.Node(7);
        new P0116PopulatingNextRightPointersInEachNode().connect(root);
        assertNull(root.next);
        assertEquals(3, root.left.next.val);
        assertNull(root.right.next);
        assertEquals(5, root.left.left.next.val);
        assertEquals(6, root.left.right.next.val);
        assertEquals(7, root.right.left.next.val);
        assertNull(root.right.right.next);
    }
}
