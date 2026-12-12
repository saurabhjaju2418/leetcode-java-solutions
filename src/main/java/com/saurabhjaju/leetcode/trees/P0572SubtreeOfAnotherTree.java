package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 572. Subtree of Another Tree (Easy) - Trees
 * Problem: https://leetcode.com/problems/subtree-of-another-tree/
 *
 * Approach (original explanation):
 * Walk the larger tree and, at each node whose value matches the pattern root, test the
 * two trees for exact equality. If no node anchors a full match, the pattern is not a
 * subtree.
 *
 * Time: O(n * m)
 * Space: O(h)
 */
public class P0572SubtreeOfAnotherTree {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null) {
            return false;
        }
        if (same(root, subRoot)) {
            return true;
        }
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    private boolean same(TreeNode a, TreeNode b) {
        if (a == null || b == null) {
            return a == b;
        }
        return a.val == b.val && same(a.left, b.left) && same(a.right, b.right);
    }
}
