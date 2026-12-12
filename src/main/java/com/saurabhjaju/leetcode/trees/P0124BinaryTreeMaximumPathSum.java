package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 124. Binary Tree Maximum Path Sum (Hard) - Trees
 * Problem: https://leetcode.com/problems/binary-tree-maximum-path-sum/
 *
 * Approach (original explanation):
 * For each node, the best path passing through it joins the positive contributions of both
 * children, while the value returned upward can only take one side. A shared best variable
 * records the through-path at every node.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0124BinaryTreeMaximumPathSum {
    private int best;

    public int maxPathSum(TreeNode root) {
        best = Integer.MIN_VALUE;
        gain(root);
        return best;
    }

    private int gain(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = Math.max(0, gain(node.left));
        int right = Math.max(0, gain(node.right));
        best = Math.max(best, node.val + left + right);
        return node.val + Math.max(left, right);
    }
}
