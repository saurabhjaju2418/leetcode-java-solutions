package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;
import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 230. Kth Smallest Element in a BST (Medium) - Trees
 * Problem: https://leetcode.com/problems/kth-smallest-element-in-a-bst/
 *
 * Approach (original explanation):
 * An in-order traversal of a binary search tree visits values in ascending order. Walk
 * iteratively with an explicit stack and stop as soon as the k-th value is reached,
 * without traversing the rest of the tree.
 *
 * Time: O(h + k)
 * Space: O(h)
 */
public class P0230KthSmallestElementInABST {
    public int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode current = root;
        int remaining = k;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            remaining--;
            if (remaining == 0) {
                return current.val;
            }
            current = current.right;
        }
        throw new IllegalArgumentException("k is larger than the number of nodes");
    }
}
