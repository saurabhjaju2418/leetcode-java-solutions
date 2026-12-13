package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * LeetCode 144. Binary Tree Preorder Traversal (Easy) - Trees
 * Problem: https://leetcode.com/problems/binary-tree-preorder-traversal/
 *
 * Approach (original explanation):
 * Use a stack as a to-do list. Pop a node, record it immediately (that is
 * what makes the order preorder), then push its right child before its left
 * child so the left subtree is processed first.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0144BinaryTreePreorderTraversal {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            result.add(node.val);
            if (node.right != null) {
                stack.push(node.right);
            }
            if (node.left != null) {
                stack.push(node.left);
            }
        }
        return result;
    }
}
