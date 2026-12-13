package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;
import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 95. Unique Binary Search Trees II (Medium) - Trees
 * Problem: https://leetcode.com/problems/unique-binary-search-trees-ii/
 *
 * Approach (original explanation):
 * For a value range, try each value as the root. Every tree built from the smaller
 * values can sit on the left and every tree from the larger values on the right, so
 * combine all left/right pairs. An empty range contributes one null tree.
 *
 * Time: O(n * 4^n / n^(3/2))
 * Space: O(n * 4^n / n^(3/2))
 */
public class P0095UniqueBinarySearchTreesII {
    public List<TreeNode> generateTrees(int n) {
        if (n == 0) {
            return new ArrayList<>();
        }
        return build(1, n);
    }

    private List<TreeNode> build(int low, int high) {
        List<TreeNode> trees = new ArrayList<>();
        if (low > high) {
            trees.add(null);
            return trees;
        }
        for (int rootVal = low; rootVal <= high; rootVal++) {
            for (TreeNode left : build(low, rootVal - 1)) {
                for (TreeNode right : build(rootVal + 1, high)) {
                    trees.add(new TreeNode(rootVal, left, right));
                }
            }
        }
        return trees;
    }
}
