package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 637. Average of Levels in Binary Tree (Easy) - Trees
 * Problem: https://leetcode.com/problems/average-of-levels-in-binary-tree/
 *
 * Approach (original explanation):
 * Walk the tree level by level with a queue, summing each level in
 * a long to avoid overflow, then divide by how many nodes it held.
 *
 * Time: O(n)
 * Space: O(w)
 */
public class P0637AverageOfLevelsInBinaryTree {
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            long sum = 0;
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                sum += node.val;
                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }
            result.add((double) sum / size);
        }
        return result;
    }
}
