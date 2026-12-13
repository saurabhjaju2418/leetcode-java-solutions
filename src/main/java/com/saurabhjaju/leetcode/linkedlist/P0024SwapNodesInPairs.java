package com.saurabhjaju.leetcode.linkedlist;

/**
 * LeetCode 24. Swap Nodes in Pairs (Medium) - Linked List
 * Problem: https://leetcode.com/problems/swap-nodes-in-pairs/
 *
 * Approach (original explanation):
 * Walk with a dummy head and a pointer to the node before each pair.
 * Rewire the three links around the pair so the second node comes
 * first, then step past the swapped pair. An odd leftover node is left
 * in place.
 *
 * Time: O(n)
 * Space: O(1)
 */
import com.saurabhjaju.leetcode.model.ListNode;

public class P0024SwapNodesInPairs {
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;
        while (prev.next != null && prev.next.next != null) {
            ListNode first = prev.next;
            ListNode second = first.next;
            first.next = second.next;
            second.next = first;
            prev.next = second;
            prev = first;
        }
        return dummy.next;
    }
}
