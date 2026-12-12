package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 543. Diameter of Binary Tree (Easy) - Trees
 * Problem: https://leetcode.com/problems/diameter-of-binary-tree/
 *
 * Approach (original explanation):
 * The longest path through a node joins the heights of its two subtrees, so compute
 * heights bottom-up while tracking the best left-plus-right total seen anywhere. One
 * traversal yields both the heights and the answer.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0543DiameterOfBinaryTree {
    private int best;

    public int diameterOfBinaryTree(TreeNode root) {
        best = 0;
        height(root);
        return best;
    }

    private int height(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = height(node.left);
        int right = height(node.right);
        best = Math.max(best, left + right);
        return 1 + Math.max(left, right);
    }
}
