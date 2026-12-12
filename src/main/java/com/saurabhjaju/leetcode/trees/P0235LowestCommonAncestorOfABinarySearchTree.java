package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 235. Lowest Common Ancestor of a Binary Search Tree (Medium) - Trees
 * Problem: https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/
 *
 * Approach (original explanation):
 * In a search tree, values smaller than the current node live on the left and larger ones
 * on the right. Descend toward the side containing both targets; the first node that
 * splits them, or equals one, is their lowest common ancestor.
 *
 * Time: O(h)
 * Space: O(1)
 */
public class P0235LowestCommonAncestorOfABinarySearchTree {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode node = root;
        while (node != null) {
            if (p.val < node.val && q.val < node.val) {
                node = node.left;
            } else if (p.val > node.val && q.val > node.val) {
                node = node.right;
            } else {
                return node;
            }
        }
        return null;
    }
}
