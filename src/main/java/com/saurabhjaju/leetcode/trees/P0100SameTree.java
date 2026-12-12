package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 100. Same Tree (Easy) - Trees
 * Problem: https://leetcode.com/problems/same-tree/
 *
 * Approach (original explanation):
 * Two trees match when both are empty, or their roots hold equal values and both pairs of
 * subtrees match. Any structural or value mismatch short-circuits to false.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0100SameTree {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null || q == null) {
            return p == q;
        }
        return p.val == q.val
                && isSameTree(p.left, q.left)
                && isSameTree(p.right, q.right);
    }
}
