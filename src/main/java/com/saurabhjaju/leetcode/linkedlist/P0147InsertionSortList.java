package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 147. Insertion Sort List (Medium) - Linked List
 * Problem: https://leetcode.com/problems/insertion-sort-list/
 *
 * Approach (original explanation):
 * Grow a sorted list behind a dummy head. Take nodes one at a time from the
 * original list and splice each into the sorted part just before the first
 * larger value, remembering the last insertion point to skip rescans when
 * the next node is already in place.
 *
 * Time: O(n^2)
 * Space: O(1)
 */
public class P0147InsertionSortList {
    public ListNode insertionSortList(ListNode head) {
        ListNode dummy = new ListNode(0);
        ListNode current = head;
        while (current != null) {
            ListNode next = current.next;
            ListNode prev = dummy;
            while (prev.next != null && prev.next.val <= current.val) {
                prev = prev.next;
            }
            current.next = prev.next;
            prev.next = current;
            current = next;
        }
        return dummy.next;
    }
}
