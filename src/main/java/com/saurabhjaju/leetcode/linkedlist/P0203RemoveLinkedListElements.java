package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 203. Remove Linked List Elements (Easy) - Linked List
 * Problem: https://leetcode.com/problems/remove-linked-list-elements/
 *
 * Approach (original explanation):
 * A dummy head makes removing the first node the same as removing any other:
 * walk with a predecessor pointer and unlink every node holding the value.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0203RemoveLinkedListElements {
    public ListNode removeElements(ListNode head, int val) {
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;
        while (prev.next != null) {
            if (prev.next.val == val) {
                prev.next = prev.next.next;
            } else {
                prev = prev.next;
            }
        }
        return dummy.next;
    }
}
