package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;
import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 199. Binary Tree Right Side View (Medium) - Trees
 * Problem: https://leetcode.com/problems/binary-tree-right-side-view/
 *
 * Approach (original explanation):
 * Visit the right child before the left while tracking depth; the first node reached at
 * each depth is the rightmost one there. Recording a value only when its depth is new
 * yields exactly the visible column.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0199BinaryTreeRightSideView {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        visit(root, 0, result);
        return result;
    }

    private void visit(TreeNode node, int depth, List<Integer> result) {
        if (node == null) {
            return;
        }
        if (depth == result.size()) {
            result.add(node.val);
        }
        visit(node.right, depth + 1, result);
        visit(node.left, depth + 1, result);
    }
}
