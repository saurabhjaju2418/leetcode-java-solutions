package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 141. Linked List Cycle (Easy) - Linked List
 * Problem: https://leetcode.com/problems/linked-list-cycle/
 *
 * Approach (original explanation):
 * Advance two pointers at different speeds through the list. On an acyclic list the fast
 * pointer reaches the end, while on a cyclic list it eventually laps the slow pointer and
 * they meet.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0141LinkedListCycle {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }
}
