package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 160. Intersection of Two Linked Lists (Easy) - Linked List
 * Problem: https://leetcode.com/problems/intersection-of-two-linked-lists/
 *
 * Approach (original explanation):
 * Walk both lists at the same speed, switching each pointer to the other
 * list's head when it runs out. Both pointers then travel the same total
 * distance, so they arrive together at the shared node, or both reach null
 * together when there is none.
 *
 * Time: O(m + n)
 * Space: O(1)
 */
public class P0160IntersectionOfTwoLinkedLists {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA;
        ListNode b = headB;
        while (a != b) {
            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }
        return a;
    }
}
