package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 530. Minimum Absolute Difference in BST (Easy) - Trees
 * Problem: https://leetcode.com/problems/minimum-absolute-difference-in-bst/
 *
 * Approach (original explanation):
 * An inorder walk visits BST values in sorted order, so the closest
 * pair must be neighbours in that walk; track the previous value.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0530MinimumAbsoluteDifferenceInBST {
    private Integer previous;
    private int best;

    public int getMinimumDifference(TreeNode root) {
        previous = null;
        best = Integer.MAX_VALUE;
        inorder(root);
        return best;
    }

    private void inorder(TreeNode node) {
        if (node == null) {
            return;
        }
        inorder(node.left);
        if (previous != null) {
            best = Math.min(best, node.val - previous);
        }
        previous = node.val;
        inorder(node.right);
    }
}
