package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 129. Sum Root to Leaf Numbers (Medium) - Trees
 * Problem: https://leetcode.com/problems/sum-root-to-leaf-numbers/
 *
 * Approach (original explanation):
 * Carry the number built so far down the path, shifting it by one
 * decimal digit at each node, and add it up whenever a leaf ends a path.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0129SumRootToLeafNumbers {
    public int sumNumbers(TreeNode root) {
        return dfs(root, 0);
    }

    private int dfs(TreeNode node, int built) {
        if (node == null) {
            return 0;
        }
        int current = built * 10 + node.val;
        if (node.left == null && node.right == null) {
            return current;
        }
        return dfs(node.left, current) + dfs(node.right, current);
    }
}
