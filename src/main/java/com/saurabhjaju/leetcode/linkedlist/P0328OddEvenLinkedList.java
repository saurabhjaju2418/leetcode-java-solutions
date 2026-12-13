package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 328. Odd Even Linked List (Medium) - Linked List
 * Problem: https://leetcode.com/problems/odd-even-linked-list/
 *
 * Approach (original explanation):
 * Walk two interleaved chains in one pass: odd-position nodes link to
 * the next odd node, even-position nodes to the next even node. When
 * the walk ends, attach the even chain behind the odd chain.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0328OddEvenLinkedList {

    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = even;
        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
        }
        odd.next = evenHead;
        return head;
    }
}
