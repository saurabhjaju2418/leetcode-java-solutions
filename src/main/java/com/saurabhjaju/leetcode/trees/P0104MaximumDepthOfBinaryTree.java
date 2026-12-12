package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 104. Maximum Depth of Binary Tree (Easy) - Trees
 * Problem: https://leetcode.com/problems/maximum-depth-of-binary-tree/
 *
 * Approach (original explanation):
 * The depth of a tree is one plus the deeper of its two subtree depths, with an empty tree
 * at depth zero. A simple recursion expresses that definition directly.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0104MaximumDepthOfBinaryTree {
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
}
