package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;
import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 113. Path Sum II (Medium) - Trees
 * Problem: https://leetcode.com/problems/path-sum-ii/
 *
 * Approach (original explanation):
 * Depth-first search carries the running sum and the current path. At a leaf, keep
 * a copy of the path when the sum matches the target; undo each choice on the way
 * back up so sibling branches start clean.
 *
 * Time: O(n^2) worst case
 * Space: O(h)
 */
public class P0113PathSumII {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(root, targetSum, 0, new ArrayList<>(), result);
        return result;
    }

    private void dfs(TreeNode node, int target, int sum, List<Integer> path,
                     List<List<Integer>> result) {
        if (node == null) {
            return;
        }
        path.add(node.val);
        sum += node.val;
        if (node.left == null && node.right == null && sum == target) {
            result.add(new ArrayList<>(path));
        } else {
            dfs(node.left, target, sum, path, result);
            dfs(node.right, target, sum, path, result);
        }
        path.remove(path.size() - 1);
    }
}
