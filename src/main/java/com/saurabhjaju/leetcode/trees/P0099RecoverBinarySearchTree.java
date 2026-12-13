package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 99. Recover Binary Search Tree (Medium) - Trees
 * Problem: https://leetcode.com/problems/recover-binary-search-tree/
 *
 * Approach (original explanation):
 * An inorder walk of a valid search tree is increasing. Swapping two values creates
 * one or two places where the sequence drops: the larger value at the first drop
 * and the smaller value at the last drop are the pair to swap back.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0099RecoverBinarySearchTree {
    private TreeNode previous;
    private TreeNode first;
    private TreeNode second;

    public void recoverTree(TreeNode root) {
        previous = null;
        first = null;
        second = null;
        inorder(root);
        if (first != null && second != null) {
            int tmp = first.val;
            first.val = second.val;
            second.val = tmp;
        }
    }

    private void inorder(TreeNode node) {
        if (node == null) {
            return;
        }
        inorder(node.left);
        if (previous != null && previous.val > node.val) {
            if (first == null) {
                first = previous;
            }
            second = node;
        }
        previous = node;
        inorder(node.right);
    }
}
