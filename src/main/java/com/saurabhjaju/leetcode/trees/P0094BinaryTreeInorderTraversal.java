package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * LeetCode 94. Binary Tree Inorder Traversal (Easy) - Trees
 * Problem: https://leetcode.com/problems/binary-tree-inorder-traversal/
 *
 * Approach (original explanation):
 * Walk down the left spine pushing nodes on a stack, then repeatedly pop a node,
 * record it, and move to its right child before descending left again. The stack
 * remembers ancestors whose own visit is still pending.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0094BinaryTreeInorderTraversal {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode current = root;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            result.add(current.val);
            current = current.right;
        }
        return result;
    }
}
