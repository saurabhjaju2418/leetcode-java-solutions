package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 114. Flatten Binary Tree to Linked List (Medium) - Trees
 * Problem: https://leetcode.com/problems/flatten-binary-tree-to-linked-list/
 *
 * Approach (original explanation):
 * Flatten each subtree, then splice the flattened left chain between
 * the root and its flattened right chain, clearing left pointers so
 * the result is a single right-leaning list in preorder.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0114FlattenBinaryTreeToLinkedList {
    public void flatten(TreeNode root) {
        if (root == null) {
            return;
        }
        TreeNode left = root.left;
        TreeNode right = root.right;
        flatten(left);
        flatten(right);
        root.left = null;
        root.right = left;
        TreeNode tail = root;
        while (tail.right != null) {
            tail = tail.right;
        }
        tail.right = right;
    }
}
