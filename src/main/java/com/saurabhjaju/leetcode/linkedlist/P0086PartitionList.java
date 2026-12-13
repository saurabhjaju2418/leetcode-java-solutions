package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 86. Partition List (Medium) - Linked List
 * Problem: https://leetcode.com/problems/partition-list/
 *
 * Approach (original explanation):
 * Distribute nodes into two chains, one for values below the pivot and
 * one for the rest, preserving their original relative order. Then
 * join the tail of the first chain to the head of the second.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0086PartitionList {
    public ListNode partition(ListNode head, int x) {
        ListNode lessDummy = new ListNode(0);
        ListNode greaterDummy = new ListNode(0);
        ListNode less = lessDummy;
        ListNode greater = greaterDummy;
        while (head != null) {
            if (head.val < x) {
                less.next = head;
                less = head;
            } else {
                greater.next = head;
                greater = head;
            }
            head = head.next;
        }
        greater.next = null;
        less.next = greaterDummy.next;
        return lessDummy.next;
    }
}
