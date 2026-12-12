package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 226. Invert Binary Tree (Easy) - Trees
 * Problem: https://leetcode.com/problems/invert-binary-tree/
 *
 * Approach (original explanation):
 * Swap the left and right children of every node, recursing into both subtrees. Each node
 * is visited once, and the recursion depth follows the height of the tree.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0226InvertBinaryTree {
    public TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }
        TreeNode temp = root.left;
        root.left = invertTree(root.right);
        root.right = invertTree(temp);
        return root;
    }
}
