package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 148. Sort List (Medium) - Linked List
 * Problem: https://leetcode.com/problems/sort-list/
 *
 * Approach (original explanation):
 * Merge sort fits a linked list well: split at the midpoint found with
 * slow and fast pointers, sort each half recursively, then merge the
 * two sorted halves by relinking nodes.
 *
 * Time: O(n log n)
 * Space: O(log n)
 */
public class P0148SortList {
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode slow = head;
        ListNode fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode right = slow.next;
        slow.next = null;
        return merge(sortList(head), sortList(right));
    }

    private ListNode merge(ListNode a, ListNode b) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (a != null && b != null) {
            if (a.val <= b.val) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }
        tail.next = a != null ? a : b;
        return dummy.next;
    }
}
