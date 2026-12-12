package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 206. Reverse Linked List (Easy) - Linked List
 * Problem: https://leetcode.com/problems/reverse-linked-list/
 *
 * Approach (original explanation):
 * Walk the list once, flipping each next pointer to point at the previous node. Keep hold
 * of the following node before overwriting the pointer so the rest of the list is never
 * lost.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0206ReverseLinkedList {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode current = head;
        while (current != null) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }
}
