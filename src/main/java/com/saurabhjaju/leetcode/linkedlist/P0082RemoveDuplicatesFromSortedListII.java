package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 82. Remove Duplicates from Sorted List II (Medium) - Linked List
 * Problem: https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/
 *
 * Approach (original explanation):
 * Walk behind a dummy head. Whenever the next two values match, skip
 * the whole run of that value instead of keeping one copy; otherwise
 * advance. The dummy makes removing a duplicated head uniform.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0082RemoveDuplicatesFromSortedListII {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;
        while (prev.next != null && prev.next.next != null) {
            if (prev.next.val == prev.next.next.val) {
                int duplicate = prev.next.val;
                while (prev.next != null && prev.next.val == duplicate) {
                    prev.next = prev.next.next;
                }
            } else {
                prev = prev.next;
            }
        }
        return dummy.next;
    }
}
