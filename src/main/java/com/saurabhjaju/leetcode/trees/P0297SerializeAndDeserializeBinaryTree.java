package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;
import java.util.ArrayDeque;
import java.util.Queue;

/**
 * LeetCode 297. Serialize and Deserialize Binary Tree (Hard) - Trees
 * Problem: https://leetcode.com/problems/serialize-and-deserialize-binary-tree/
 *
 * Approach (original explanation):
 * A preorder listing with an explicit marker for missing children captures the exact
 * shape, because each value is immediately followed by its two subtrees. Reading the
 * tokens back in the same order rebuilds the tree node for node.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0297SerializeAndDeserializeBinaryTree {
    public String serialize(TreeNode root) {
        StringBuilder out = new StringBuilder();
        write(root, out);
        return out.toString();
    }

    private void write(TreeNode node, StringBuilder out) {
        if (node == null) {
            out.append("#,");
            return;
        }
        out.append(node.val).append(',');
        write(node.left, out);
        write(node.right, out);
    }

    public TreeNode deserialize(String data) {
        Queue<String> tokens = new ArrayDeque<>();
        for (String token : data.split(",")) {
            if (!token.isEmpty()) {
                tokens.offer(token);
            }
        }
        return read(tokens);
    }

    private TreeNode read(Queue<String> tokens) {
        String token = tokens.poll();
        if (token == null || token.equals("#")) {
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(token));
        node.left = read(tokens);
        node.right = read(tokens);
        return node;
    }
}
