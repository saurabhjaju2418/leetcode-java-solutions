package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 98. Validate Binary Search Tree (Medium) - Trees
 * Problem: https://leetcode.com/problems/validate-binary-search-tree/
 *
 * Approach (original explanation):
 * Every node must lie strictly between bounds inherited from its ancestors, not merely
 * compare correctly with its parent. Recurse with a tightening low and high bound, using
 * long values so extreme node values cannot overflow the initial bounds.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0098ValidateBinarySearchTree {
    public boolean isValidBST(TreeNode root) {
        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean isValid(TreeNode node, long low, long high) {
        if (node == null) {
            return true;
        }
        if (node.val <= low || node.val >= high) {
            return false;
        }
        return isValid(node.left, low, node.val) && isValid(node.right, node.val, high);
    }
}
