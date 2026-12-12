package com.saurabhjaju.leetcode.model;

/**
 * Binary tree node shared by the tree solutions.
 * Mirrors the node shape LeetCode uses, defined here so the
 * solutions compile and can be unit tested outside LeetCode.
 */
public class TreeNode {
    public int val;
    public TreeNode left;
    public TreeNode right;

    public TreeNode() {
    }

    public TreeNode(int val) {
        this.val = val;
    }

    public TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
