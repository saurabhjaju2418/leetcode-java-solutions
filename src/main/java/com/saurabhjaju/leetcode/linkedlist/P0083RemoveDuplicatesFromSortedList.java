package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 83. Remove Duplicates from Sorted List (Easy) - Linked List
 * Problem: https://leetcode.com/problems/remove-duplicates-from-sorted-list/
 *
 * Approach (original explanation):
 * Because the list is sorted, duplicates are neighbours. Walk once: when the next
 * node repeats the current value, bypass it; otherwise advance.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0083RemoveDuplicatesFromSortedList {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode current = head;
        while (current != null && current.next != null) {
            if (current.next.val == current.val) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }
}
