package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * LeetCode 145. Binary Tree Postorder Traversal (Easy) - Trees
 * Problem: https://leetcode.com/problems/binary-tree-postorder-traversal/
 *
 * Approach (original explanation):
 * Collect nodes in root-right-left order with a stack, inserting each value
 * at the front of the answer. Reversing that visit order gives
 * left-right-root, which is postorder.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0145BinaryTreePostorderTraversal {
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            result.add(0, node.val);
            if (node.left != null) {
                stack.push(node.left);
            }
            if (node.right != null) {
                stack.push(node.right);
            }
        }
        return result;
    }
}
