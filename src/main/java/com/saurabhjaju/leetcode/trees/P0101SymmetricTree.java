package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 101. Symmetric Tree (Easy) - Trees
 * Problem: https://leetcode.com/problems/symmetric-tree/
 *
 * Approach (original explanation):
 * Compare the left and right subtrees as mirror images: values must
 * match, and the outer children must mirror each other just as the
 * inner children must.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0101SymmetricTree {
    public boolean isSymmetric(TreeNode root) {
        return root == null || isMirror(root.left, root.right);
    }

    private boolean isMirror(TreeNode a, TreeNode b) {
        if (a == null || b == null) {
            return a == b;
        }
        return a.val == b.val
                && isMirror(a.left, b.right)
                && isMirror(a.right, b.left);
    }
}
