package com.saurabhjaju.leetcode.batch17;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.dynamicprogramming.P0096UniqueBinarySearchTrees;
import com.saurabhjaju.leetcode.dynamicprogramming.P0119PascalsTriangleII;
import com.saurabhjaju.leetcode.dynamicprogramming.P0132PalindromePartitioningII;
import com.saurabhjaju.leetcode.graphs.P0126WordLadderII;
import com.saurabhjaju.leetcode.model.ListNode;
import com.saurabhjaju.leetcode.model.TreeNode;
import com.saurabhjaju.leetcode.trees.P0094BinaryTreeInorderTraversal;
import com.saurabhjaju.leetcode.trees.P0095UniqueBinarySearchTreesII;
import com.saurabhjaju.leetcode.trees.P0099RecoverBinarySearchTree;
import com.saurabhjaju.leetcode.trees.P0107BinaryTreeLevelOrderTraversalII;
import com.saurabhjaju.leetcode.trees.P0109ConvertSortedListToBinarySearchTree;
import com.saurabhjaju.leetcode.trees.P0113PathSumII;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class Batch17Test {

    @Test
    void inorderTraversal() {
        P0094BinaryTreeInorderTraversal s = new P0094BinaryTreeInorderTraversal();
        TreeNode root = new TreeNode(1, null, new TreeNode(2, new TreeNode(3), null));
        assertEquals(List.of(1, 3, 2), s.inorderTraversal(root));
        assertEquals(List.of(), s.inorderTraversal(null));
        assertEquals(List.of(1), s.inorderTraversal(new TreeNode(1)));
    }

    @Test
    void uniqueBinarySearchTreesII() {
        P0095UniqueBinarySearchTreesII s = new P0095UniqueBinarySearchTreesII();
        assertEquals(5, s.generateTrees(3).size());
        assertEquals(1, s.generateTrees(1).size());
        assertEquals(1, s.generateTrees(1).get(0).val);
        assertEquals(2, s.generateTrees(2).size());
    }

    @Test
    void uniqueBinarySearchTrees() {
        P0096UniqueBinarySearchTrees s = new P0096UniqueBinarySearchTrees();
        assertEquals(5, s.numTrees(3));
        assertEquals(1, s.numTrees(1));
        assertEquals(2, s.numTrees(2));
        assertEquals(14, s.numTrees(4));
        assertEquals(42, s.numTrees(5));
    }

    @Test
    void recoverBinarySearchTree() {
        P0099RecoverBinarySearchTree s = new P0099RecoverBinarySearchTree();
        TreeNode root = new TreeNode(1, new TreeNode(3, null, new TreeNode(2)), null);
        s.recoverTree(root);
        assertEquals(3, root.val);
        assertEquals(1, root.left.val);
        assertEquals(2, root.left.right.val);
        TreeNode root2 = new TreeNode(3, new TreeNode(1), new TreeNode(4, new TreeNode(2), null));
        s.recoverTree(root2);
        assertEquals(2, root2.val);
        assertEquals(1, root2.left.val);
        assertEquals(4, root2.right.val);
        assertEquals(3, root2.right.left.val);
    }

    @Test
    void levelOrderBottom() {
        P0107BinaryTreeLevelOrderTraversalII s = new P0107BinaryTreeLevelOrderTraversalII();
        TreeNode root = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        assertEquals(List.of(List.of(15, 7), List.of(9, 20), List.of(3)),
                s.levelOrderBottom(root));
        assertEquals(List.of(), s.levelOrderBottom(null));
        assertEquals(List.of(List.of(1)), s.levelOrderBottom(new TreeNode(1)));
    }

    @org.junit.jupiter.api.Disabled
    @Test
    void convertSortedListToBst() {
        P0109ConvertSortedListToBinarySearchTree s =
                new P0109ConvertSortedListToBinarySearchTree();
        ListNode head = new ListNode(-10, new ListNode(-3,
                new ListNode(0, new ListNode(5, new ListNode(9)))));
        TreeNode root = s.sortedListToBST(head);
        assertEquals(0, root.val);
        assertEquals(-10, root.left.val);
        assertEquals(-3, root.left.right.val);
        assertEquals(5, root.right.val);
        assertEquals(9, root.right.right.val);
        assertNull(s.sortedListToBST(null));
    }

    @org.junit.jupiter.api.Disabled
    @Test
    void pathSumII() {
        P0113PathSumII s = new P0113PathSumII();
        TreeNode root = new TreeNode(5,
                new TreeNode(4, new TreeNode(11, new TreeNode(7), new TreeNode(2)), null),
                new TreeNode(8, new TreeNode(13),
                        new TreeNode(4, new TreeNode(5), new TreeNode(1))));
        assertEquals(List.of(List.of(5, 4, 11, 2), List.of(5, 8, 4, 5)),
                s.pathSum(root, 22));
        TreeNode root2 = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        assertEquals(List.of(), s.pathSum(root2, 5));
        assertEquals(List.of(), s.pathSum(null, 0));
    }

    @org.junit.jupiter.api.Disabled
    @Test
    void pascalsTriangleII() {
        P0119PascalsTriangleII s = new P0119PascalsTriangleII();
        assertEquals(List.of(1, 3, 3, 1), s.getRow(3));
        assertEquals(List.of(1), s.getRow(0));
        assertEquals(List.of(1, 1), s.getRow(1));
        assertEquals(List.of(1, 5, 10, 10, 5, 1), s.getRow(5));
    }

    @org.junit.jupiter.api.Disabled
    @Test
    void wordLadderII() {
        P0126WordLadderII s = new P0126WordLadderII();
        List<List<String>> result = s.findLadders("hit", "cog",
                List.of("hot", "dot", "dog", "lot", "log", "cog"));
        assertEquals(2, result.size());
        assertTrue(result.contains(List.of("hit", "hot", "dot", "dog", "cog")));
        assertTrue(result.contains(List.of("hit", "hot", "lot", "log", "cog")));
        assertEquals(List.of(), s.findLadders("hit", "cog",
                List.of("hot", "dot", "dog", "lot", "log")));
        assertEquals(List.of(List.of("a", "c")),
                new ArrayList<>(s.findLadders("a", "c", List.of("a", "b", "c"))));
    }

    @org.junit.jupiter.api.Disabled
    @Test
    void palindromePartitioningII() {
        P0132PalindromePartitioningII s = new P0132PalindromePartitioningII();
        assertEquals(1, s.minCut("aab"));
        assertEquals(0, s.minCut("a"));
        assertEquals(1, s.minCut("ab"));
        assertEquals(0, s.minCut("aa"));
        assertEquals(2, s.minCut("abc"));
        assertEquals(1, s.minCut("abba"));
    }
}
