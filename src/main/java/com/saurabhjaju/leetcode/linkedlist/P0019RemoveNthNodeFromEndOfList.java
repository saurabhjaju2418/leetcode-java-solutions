package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 19. Remove Nth Node From End of List (Medium) - Linked List
 * Problem: https://leetcode.com/problems/remove-nth-node-from-end-of-list/
 *
 * Approach (original explanation):
 * Start both pointers at a dummy node before the head and move the lead pointer n steps
 * ahead, creating a fixed gap. Advancing both together then stops the trailing pointer
 * just before the node to remove, dummy included so removing the head needs no special
 * case.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0019RemoveNthNodeFromEndOfList {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode lead = dummy;
        ListNode trail = dummy;
        for (int i = 0; i < n; i++) {
            lead = lead.next;
        }
        while (lead.next != null) {
            lead = lead.next;
            trail = trail.next;
        }
        trail.next = trail.next.next;
        return dummy.next;
    }
}
