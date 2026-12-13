package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;

/**
 * LeetCode 337. House Robber III (Medium) - Trees
 * Problem: https://leetcode.com/problems/house-robber-iii/
 *
 * Approach (original explanation):
 * Each subtree returns two numbers: the best haul when its root is
 * robbed and when it is skipped. Robbing adds the root plus the
 * skipped values of both children; skipping takes the better value
 * from each child. The answer is the larger of the two at the top.
 *
 * Time: O(n)
 * Space: O(h)
 */
public class P0337HouseRobberIII {

    public int rob(TreeNode root) {
        int[] pair = solve(root);
        return Math.max(pair[0], pair[1]);
    }

    private int[] solve(TreeNode node) {
        if (node == null) {
            return new int[] {0, 0};
        }
        int[] left = solve(node.left);
        int[] right = solve(node.right);
        int robbed = node.val + left[1] + right[1];
        int skipped = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        return new int[] {robbed, skipped};
    }
}
