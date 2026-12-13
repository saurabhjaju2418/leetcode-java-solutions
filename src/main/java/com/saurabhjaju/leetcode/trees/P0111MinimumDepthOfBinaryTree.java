package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 111. Minimum Depth of Binary Tree (Easy) - Trees
 * Problem: https://leetcode.com/problems/minimum-depth-of-binary-tree/
 *
 * Approach (original explanation):
 * The nearest leaf decides the answer; a node with only one child
 * cannot end the path, so follow the existing child in that case.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0111MinimumDepthOfBinaryTree {
    public int minDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        if (root.left == null) {
            return 1 + minDepth(root.right);
        }
        if (root.right == null) {
            return 1 + minDepth(root.left);
        }
        return 1 + Math.min(minDepth(root.left), minDepth(root.right));
    }
}
