package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 236. Lowest Common Ancestor of a Binary Tree (Medium) - Trees
 * Problem: https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/
 *
 * Approach (original explanation):
 * Search both subtrees; a node is the answer when it matches one
 * target itself, or when the two targets turn up on opposite sides.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0236LowestCommonAncestorOfABinaryTree {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        if (left != null && right != null) {
            return root;
        }
        return left != null ? left : right;
    }
}
