package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.TreeNode;


/**
 * LeetCode 108. Convert Sorted Array to Binary Search Tree (Easy) - Trees
 * Problem: https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/
 *
 * Approach (original explanation):
 * The middle element of a sorted range splits it into two halves of
 * nearly equal size, so making it the root and recursing on each half
 * produces a height-balanced search tree directly.
 *
 * Time: O(n)
 * Space: O(log n)
 */
public class P0108ConvertSortedArrayToBinarySearchTree {
    public TreeNode sortedArrayToBST(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }

    private TreeNode build(int[] nums, int lo, int hi) {
        if (lo > hi) {
            return null;
        }
        int mid = lo + (hi - lo) / 2;
        TreeNode root = new TreeNode(nums[mid]);
        root.left = build(nums, lo, mid - 1);
        root.right = build(nums, mid + 1, hi);
        return root;
    }
}
