package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 21. Merge Two Sorted Lists (Easy) - Linked List
 * Problem: https://leetcode.com/problems/merge-two-sorted-lists/
 *
 * Approach (original explanation):
 * Build the merged list behind a dummy head, repeatedly attaching whichever current node
 * is smaller. When one list runs out, attach the remainder of the other in one step.
 *
 * Time: O(n + m)
 * Space: O(1)
 */
public class P0021MergeTwoSortedLists {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;
        }
        tail.next = list1 != null ? list1 : list2;
        return dummy.next;
    }
}
