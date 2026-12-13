package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 92. Reverse Linked List II (Medium) - Linked List
 * Problem: https://leetcode.com/problems/reverse-linked-list-ii/
 *
 * Approach (original explanation):
 * Step to the node just before the segment, then repeatedly lift the
 * node after the segment start and splice it to the front of the
 * segment. Each splice grows the reversed part by one in place.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0092ReverseLinkedListII {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0, head);
        ListNode before = dummy;
        for (int i = 1; i < left; i++) {
            before = before.next;
        }
        ListNode segmentStart = before.next;
        for (int i = 0; i < right - left; i++) {
            ListNode moved = segmentStart.next;
            segmentStart.next = moved.next;
            moved.next = before.next;
            before.next = moved;
        }
        return dummy.next;
    }
}
