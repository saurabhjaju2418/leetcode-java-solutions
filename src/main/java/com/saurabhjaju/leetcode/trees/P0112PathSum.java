package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 112. Path Sum (Easy) - Trees
 * Problem: https://leetcode.com/problems/path-sum/
 *
 * Approach (original explanation):
 * Subtract each node's value while walking down; a leaf succeeds
 * exactly when the remaining target reaches zero at that leaf.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0112PathSum {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return false;
        }
        if (root.left == null && root.right == null) {
            return root.val == targetSum;
        }
        int rest = targetSum - root.val;
        return hasPathSum(root.left, rest) || hasPathSum(root.right, rest);
    }
}
