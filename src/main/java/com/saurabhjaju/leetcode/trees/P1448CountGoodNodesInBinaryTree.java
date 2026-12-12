package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 1448. Count Good Nodes in Binary Tree (Medium) - Trees
 * Problem: https://leetcode.com/problems/count-good-nodes-in-binary-tree/
 *
 * Approach (original explanation):
 * Carry the largest value seen on the path from the root; a node counts when it is at
 * least that maximum. Passing the updated maximum down to both children checks every
 * root-to-node path once.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P1448CountGoodNodesInBinaryTree {
    public int goodNodes(TreeNode root) {
        return count(root, Integer.MIN_VALUE);
    }

    private int count(TreeNode node, int maxSoFar) {
        if (node == null) {
            return 0;
        }
        int here = node.val >= maxSoFar ? 1 : 0;
        int nextMax = Math.max(maxSoFar, node.val);
        return here + count(node.left, nextMax) + count(node.right, nextMax);
    }
}
