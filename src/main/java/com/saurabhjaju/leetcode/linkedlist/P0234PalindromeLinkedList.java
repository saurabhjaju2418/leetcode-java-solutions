package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 234. Palindrome Linked List (Easy) - Linked List
 * Problem: https://leetcode.com/problems/palindrome-linked-list/
 *
 * Approach (original explanation):
 * Find the middle with slow/fast pointers, reverse the second half in
 * place, then walk both halves together comparing values. The list is
 * restored before returning so callers see it unchanged.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0234PalindromeLinkedList {
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode second = reverse(slow.next);
        ListNode a = head;
        ListNode b = second;
        boolean ok = true;
        while (b != null) {
            if (a.val != b.val) {
                ok = false;
                break;
            }
            a = a.next;
            b = b.next;
        }
        slow.next = reverse(second);
        return ok;
    }

    private ListNode reverse(ListNode node) {
        ListNode prev = null;
        while (node != null) {
            ListNode next = node.next;
            node.next = prev;
            prev = node;
            node = next;
        }
        return prev;
    }
}
