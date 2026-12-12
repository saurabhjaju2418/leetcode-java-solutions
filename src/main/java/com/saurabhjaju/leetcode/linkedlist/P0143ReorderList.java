package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 143. Reorder List (Medium) - Linked List
 * Problem: https://leetcode.com/problems/reorder-list/
 *
 * Approach (original explanation):
 * Split the list at its midpoint, reverse the second half, then weave the two halves
 * together alternately. The slow and fast pointers find the split in one pass without
 * counting nodes first.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0143ReorderList {
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) {
            return;
        }
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode second = reverse(slow.next);
        slow.next = null;
        ListNode first = head;
        while (second != null) {
            ListNode nextFirst = first.next;
            ListNode nextSecond = second.next;
            first.next = second;
            second.next = nextFirst;
            first = nextFirst;
            second = nextSecond;
        }
    }

    private ListNode reverse(ListNode head) {
        ListNode prev = null;
        while (head != null) {
            ListNode next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return prev;
    }
}
