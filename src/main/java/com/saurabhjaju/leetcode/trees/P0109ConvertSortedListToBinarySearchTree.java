package com.saurabhjaju.leetcode.trees;

import com.saurabhjaju.leetcode.model.ListNode;
import com.saurabhjaju.leetcode.model.TreeNode;
import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 109. Convert Sorted List to Binary Search Tree (Medium) - Trees
 * Problem: https://leetcode.com/problems/convert-sorted-list-to-binary-search-tree/
 *
 * Approach (original explanation):
 * Copy the sorted values into an array, then recursively take the middle value as
 * the root so both halves have near-equal size and the tree stays height balanced.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0109ConvertSortedListToBinarySearchTree {
    public TreeNode sortedListToBST(ListNode head) {
        List<Integer> values = new ArrayList<>();
        for (ListNode node = head; node != null; node = node.next) {
            values.add(node.val);
        }
        return build(values, 0, values.size() - 1);
    }

    private TreeNode build(List<Integer> values, int low, int high) {
        if (low > high) {
            return null;
        }
        int mid = low + (high - low) / 2;
        TreeNode root = new TreeNode(values.get(mid));
        root.left = build(values, low, mid - 1);
        root.right = build(values, mid + 1, high);
        return root;
    }
}
