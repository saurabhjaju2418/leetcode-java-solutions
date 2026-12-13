package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 222. Count Complete Tree Nodes (Easy) - Trees
 * Problem: https://leetcode.com/problems/count-complete-tree-nodes/
 *
 * Approach (original explanation):
 * Measure the leftmost and rightmost depths; when they match the
 * subtree is perfect and its size is a power of two, otherwise add
 * the root and recurse into both children.
 *
 * Time: O(log^2 n)
 * Space: O(log n)
 */
public class P0222CountCompleteTreeNodes {
    public int countNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftDepth = depth(root, true);
        int rightDepth = depth(root, false);
        if (leftDepth == rightDepth) {
            return (1 << leftDepth) - 1;
        }
        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    private int depth(TreeNode node, boolean goLeft) {
        int d = 0;
        while (node != null) {
            d++;
            node = goLeft ? node.left : node.right;
        }
        return d;
    }
}
