package com.saurabhjaju.leetcode.batch2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.model.TreeNode;
import com.saurabhjaju.leetcode.trees.P0100SameTree;
import com.saurabhjaju.leetcode.trees.P0105ConstructBinaryTreeFromPreorderAndInorderTraversal;
import com.saurabhjaju.leetcode.trees.P0110BalancedBinaryTree;
import com.saurabhjaju.leetcode.trees.P0124BinaryTreeMaximumPathSum;
import com.saurabhjaju.leetcode.trees.P0199BinaryTreeRightSideView;
import com.saurabhjaju.leetcode.trees.P0235LowestCommonAncestorOfABinarySearchTree;
import com.saurabhjaju.leetcode.trees.P0297SerializeAndDeserializeBinaryTree;
import com.saurabhjaju.leetcode.trees.P0572SubtreeOfAnotherTree;
import com.saurabhjaju.leetcode.trees.P1448CountGoodNodesInBinaryTree;
import com.saurabhjaju.leetcode.trie.P0208ImplementTriePrefixTree;
import com.saurabhjaju.leetcode.trie.P0211DesignAddAndSearchWordsDataStructure;
import com.saurabhjaju.leetcode.trie.P0212WordSearchII;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TreesTrieBatch2Test {

    /** Builds a tree from level-order values, null for missing nodes. */
    private static TreeNode treeOf(Integer... values) {
        if (values.length == 0 || values[0] == null) {
            return null;
        }
        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        int i = 1;
        while (!queue.isEmpty() && i < values.length) {
            TreeNode node = queue.poll();
            if (i < values.length && values[i] != null) {
                node.left = new TreeNode(values[i]);
                queue.offer(node.left);
            }
            i++;
            if (i < values.length && values[i] != null) {
                node.right = new TreeNode(values[i]);
                queue.offer(node.right);
            }
            i++;
        }
        return root;
    }

    private static TreeNode find(TreeNode node, int value) {
        if (node == null || node.val == value) {
            return node;
        }
        TreeNode left = find(node.left, value);
        return left != null ? left : find(node.right, value);
    }

    @Test
    void sameTree() {
        P0100SameTree s = new P0100SameTree();
        assertTrue(s.isSameTree(treeOf(1, 2, 3), treeOf(1, 2, 3)));
        assertFalse(s.isSameTree(treeOf(1, 2), treeOf(1, null, 2)));
        assertFalse(s.isSameTree(treeOf(1, 2, 1), treeOf(1, 1, 2)));
        assertTrue(s.isSameTree(null, null));
    }

    @Test
    void maximumPathSum() {
        P0124BinaryTreeMaximumPathSum s = new P0124BinaryTreeMaximumPathSum();
        assertEquals(6, s.maxPathSum(treeOf(1, 2, 3)));
        assertEquals(42, s.maxPathSum(treeOf(-10, 9, 20, null, null, 15, 7)));
        assertEquals(-3, s.maxPathSum(treeOf(-3)));
    }

    @Test
    void serializeDeserializeRoundTrip() {
        P0297SerializeAndDeserializeBinaryTree s =
                new P0297SerializeAndDeserializeBinaryTree();
        TreeNode root = treeOf(1, 2, 3, null, null, 4, 5);
        String data = s.serialize(root);
        assertEquals(data, s.serialize(s.deserialize(data)));
        assertNull(s.deserialize(s.serialize(null)));
        TreeNode single = s.deserialize(s.serialize(treeOf(7)));
        assertEquals(7, single.val);
        assertNull(single.left);
        assertNull(single.right);
    }

    @Test
    void subtreeOfAnotherTree() {
        P0572SubtreeOfAnotherTree s = new P0572SubtreeOfAnotherTree();
        assertTrue(s.isSubtree(treeOf(3, 4, 5, 1, 2), treeOf(4, 1, 2)));
        assertFalse(s.isSubtree(
                treeOf(3, 4, 5, 1, 2, null, null, null, null, 0), treeOf(4, 1, 2)));
    }

    @Test
    void constructFromPreorderInorder() {
        TreeNode root = new P0105ConstructBinaryTreeFromPreorderAndInorderTraversal()
                .buildTree(new int[] {3, 9, 20, 15, 7}, new int[] {9, 3, 15, 20, 7});
        assertEquals(3, root.val);
        assertEquals(9, root.left.val);
        assertEquals(20, root.right.val);
        assertEquals(15, root.right.left.val);
        assertEquals(7, root.right.right.val);
    }

    @Test
    void lowestCommonAncestorBst() {
        TreeNode root = treeOf(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
        P0235LowestCommonAncestorOfABinarySearchTree s =
                new P0235LowestCommonAncestorOfABinarySearchTree();
        assertEquals(6, s.lowestCommonAncestor(root, find(root, 2), find(root, 8)).val);
        assertEquals(2, s.lowestCommonAncestor(root, find(root, 2), find(root, 4)).val);
    }

    @Test
    void rightSideView() {
        P0199BinaryTreeRightSideView s = new P0199BinaryTreeRightSideView();
        assertEquals(List.of(1, 3, 4), s.rightSideView(treeOf(1, 2, 3, null, 5, null, 4)));
        assertEquals(List.of(1, 3), s.rightSideView(treeOf(1, null, 3)));
        assertEquals(List.of(), s.rightSideView(null));
    }

    @Test
    void countGoodNodes() {
        P1448CountGoodNodesInBinaryTree s = new P1448CountGoodNodesInBinaryTree();
        assertEquals(4, s.goodNodes(treeOf(3, 1, 4, 3, null, 1, 5)));
        assertEquals(3, s.goodNodes(treeOf(3, 3, null, 4, 2)));
    }

    @Test
    void balancedBinaryTree() {
        P0110BalancedBinaryTree s = new P0110BalancedBinaryTree();
        assertTrue(s.isBalanced(treeOf(3, 9, 20, null, null, 15, 7)));
        assertFalse(s.isBalanced(treeOf(1, 2, 2, 3, 3, null, null, 4, 4)));
        assertTrue(s.isBalanced(null));
    }

    @Test
    void implementTrie() {
        P0208ImplementTriePrefixTree trie = new P0208ImplementTriePrefixTree();
        trie.insert("apple");
        assertTrue(trie.search("apple"));
        assertFalse(trie.search("app"));
        assertTrue(trie.startsWith("app"));
        trie.insert("app");
        assertTrue(trie.search("app"));
        assertFalse(trie.startsWith("banana"));
    }

    @Test
    void addAndSearchWords() {
        P0211DesignAddAndSearchWordsDataStructure dict =
                new P0211DesignAddAndSearchWordsDataStructure();
        dict.addWord("bad");
        dict.addWord("dad");
        dict.addWord("mad");
        assertFalse(dict.search("pad"));
        assertTrue(dict.search("bad"));
        assertTrue(dict.search(".ad"));
        assertTrue(dict.search("b.."));
        assertFalse(dict.search(".."));
    }

    @Test
    void wordSearchII() {
        char[][] board = {
            {'o', 'a', 'a', 'n'},
            {'e', 't', 'a', 'e'},
            {'i', 'h', 'k', 'r'},
            {'i', 'f', 'l', 'v'}
        };
        List<String> found = new P0212WordSearchII()
                .findWords(board, new String[] {"oath", "pea", "eat", "rain"});
        assertEquals(Set.of("oath", "eat"), Set.copyOf(found));
        assertEquals(2, found.size());
    }
}
