package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;
import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 105. Construct Binary Tree from Preorder and Inorder Traversal (Medium) - Trees
 * Problem: https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/
 *
 * Approach (original explanation):
 * The first preorder value is always the root, and its position in the inorder listing
 * splits the remaining values into left and right subtrees. A map from value to inorder
 * index makes each split a constant-time lookup.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0105ConstructBinaryTreeFromPreorderAndInorderTraversal {
    private int preIndex;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> positions = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            positions.put(inorder[i], i);
        }
        preIndex = 0;
        return build(preorder, 0, inorder.length - 1, positions);
    }

    private TreeNode build(int[] preorder, int lo, int hi, Map<Integer, Integer> positions) {
        if (lo > hi) {
            return null;
        }
        int value = preorder[preIndex++];
        TreeNode node = new TreeNode(value);
        int mid = positions.get(value);
        node.left = build(preorder, lo, mid - 1, positions);
        node.right = build(preorder, mid + 1, hi, positions);
        return node;
    }
}
