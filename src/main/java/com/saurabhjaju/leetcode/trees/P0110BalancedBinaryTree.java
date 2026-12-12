package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 110. Balanced Binary Tree (Easy) - Trees
 * Problem: https://leetcode.com/problems/balanced-binary-tree/
 *
 * Approach (original explanation):
 * Compute heights bottom-up, returning a sentinel of minus one as soon as a subtree is
 * unbalanced or its children differ in height by more than one. The sentinel propagates up
 * so the whole tree is judged in one pass.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0110BalancedBinaryTree {
    public boolean isBalanced(TreeNode root) {
        return height(root) >= 0;
    }

    private int height(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = height(node.left);
        if (left < 0) {
            return -1;
        }
        int right = height(node.right);
        if (right < 0 || Math.abs(left - right) > 1) {
            return -1;
        }
        return Math.max(left, right) + 1;
    }
}
