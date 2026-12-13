package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;
import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 257. Binary Tree Paths (Easy) - Trees
 * Problem: https://leetcode.com/problems/binary-tree-paths/
 *
 * Approach (original explanation):
 * Depth-first walk carrying the path built so far in a string builder.
 * Append on entry, record a copy at each leaf, and truncate back to the
 * saved length on exit so sibling branches start clean.
 *
 * Time: O(n * h)
 * Space: O(h)
 */
public class P0257BinaryTreePaths {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> out = new ArrayList<>();
        walk(root, new StringBuilder(), out);
        return out;
    }

    private void walk(TreeNode node, StringBuilder path, List<String> out) {
        if (node == null) {
            return;
        }
        int saved = path.length();
        if (saved > 0) {
            path.append("->");
        }
        path.append(node.val);
        if (node.left == null && node.right == null) {
            out.add(path.toString());
        } else {
            walk(node.left, path, out);
            walk(node.right, path, out);
        }
        path.setLength(saved);
    }
}
