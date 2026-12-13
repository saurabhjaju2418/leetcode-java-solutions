package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 237. Delete Node in a Linked List (Medium) - Linked List
 * Problem: https://leetcode.com/problems/delete-node-in-a-linked-list/
 *
 * Approach (original explanation):
 * Only the node to remove is given, with no access to its predecessor.
 * Copy the next node's value into this node and bypass the next node;
 * the visible sequence loses exactly the intended value.
 *
 * Time: O(1)
 * Space: O(1)
 */
public class P0237DeleteNodeInALinkedList {
    public void deleteNode(ListNode node) {
        node.val = node.next.val;
        node.next = node.next.next;
    }
}
