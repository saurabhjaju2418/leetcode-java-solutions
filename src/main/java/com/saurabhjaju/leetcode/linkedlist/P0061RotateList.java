package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 61. Rotate List (Medium) - Linked List
 * Problem: https://leetcode.com/problems/rotate-list/
 *
 * Approach (original explanation):
 * Measure the length, reduce the rotation modulo that length, then
 * close the list into a ring and cut it at the point that puts the
 * last k nodes first.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0061RotateList {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }
        int length = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }
        int shift = k % length;
        if (shift == 0) {
            return head;
        }
        tail.next = head;
        ListNode newTail = head;
        for (int i = 0; i < length - shift - 1; i++) {
            newTail = newTail.next;
        }
        ListNode newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }
}
