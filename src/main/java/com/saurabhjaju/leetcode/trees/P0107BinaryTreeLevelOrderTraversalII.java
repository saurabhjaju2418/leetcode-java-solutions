package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 107. Binary Tree Level Order Traversal II (Medium) - Trees
 * Problem: https://leetcode.com/problems/binary-tree-level-order-traversal-ii/
 *
 * Approach (original explanation):
 * Visit level by level with a queue, collecting each level as its own list, then
 * reverse the list of levels so the deepest level comes first.
 *
 * Time: O(n)
 * Space: O(w)
 */
public class P0107BinaryTreeLevelOrderTraversalII {
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> levels = new ArrayList<>();
        if (root == null) {
            return levels;
        }
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }
            levels.add(level);
        }
        Collections.reverse(levels);
        return levels;
    }
}
