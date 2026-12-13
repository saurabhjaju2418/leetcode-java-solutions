package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 142. Linked List Cycle II (Medium) - Linked List
 * Problem: https://leetcode.com/problems/linked-list-cycle-ii/
 *
 * Approach (original explanation):
 * Move one pointer twice as fast as another; if they meet, a cycle exists.
 * Restart one pointer at the head and advance both one step at a time - the
 * distance arithmetic of the meeting point makes them meet again exactly at
 * the first node of the cycle.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0142LinkedListCycleII {
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                ListNode fromHead = head;
                while (fromHead != slow) {
                    fromHead = fromHead.next;
                    slow = slow.next;
                }
                return fromHead;
            }
        }
        return null;
    }
}
