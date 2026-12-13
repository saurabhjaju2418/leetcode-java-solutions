package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;
import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 173. Binary Search Tree Iterator (Medium) - Trees
 * Problem: https://leetcode.com/problems/binary-search-tree-iterator/
 *
 * Approach (original explanation):
 * Keep a stack holding the left spine of the not-yet-visited part.
 * The top is always the next smallest value; after popping it, push
 * the left spine of its right subtree so inorder order continues.
 *
 * Time: O(1) amortized per next
 * Space: O(h)
 */
public class P0173BinarySearchTreeIterator {
    private final Deque<TreeNode> stack = new ArrayDeque<>();

    public P0173BinarySearchTreeIterator(TreeNode root) {
        pushLeft(root);
    }

    public int next() {
        TreeNode node = stack.pop();
        pushLeft(node.right);
        return node.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }

    private void pushLeft(TreeNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    }
}
