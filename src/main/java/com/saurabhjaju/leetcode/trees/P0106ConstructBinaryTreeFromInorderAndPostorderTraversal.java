package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;
import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 106. Construct Binary Tree from Inorder and Postorder Traversal (Medium) - Trees
 * Problem: https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/
 *
 * Approach (original explanation):
 * The last postorder value is the root, and its inorder position splits
 * the remaining values into left and right subtrees. Reading postorder
 * backwards visits root, then right subtree, then left, so build the
 * right side first; a value-to-index map keeps splits constant time.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0106ConstructBinaryTreeFromInorderAndPostorderTraversal {
    private int postIndex;

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        Map<Integer, Integer> positions = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            positions.put(inorder[i], i);
        }
        postIndex = postorder.length - 1;
        return build(postorder, 0, inorder.length - 1, positions);
    }

    private TreeNode build(int[] postorder, int lo, int hi,
            Map<Integer, Integer> positions) {
        if (lo > hi) {
            return null;
        }
        int value = postorder[postIndex--];
        TreeNode node = new TreeNode(value);
        int mid = positions.get(value);
        node.right = build(postorder, mid + 1, hi, positions);
        node.left = build(postorder, lo, mid - 1, positions);
        return node;
    }
}
