package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 2. Add Two Numbers (Medium) - Linked List
 * Problem: https://leetcode.com/problems/add-two-numbers/
 *
 * Approach (original explanation):
 * Digits are stored least-significant first, which matches ordinary column addition. Walk
 * both lists together carrying the overflow to the next column, and continue until both
 * lists and any final carry are exhausted.
 *
 * Time: O(max(n, m))
 * Space: O(max(n, m))
 */
public class P0002AddTwoNumbers {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        int carry = 0;
        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }
            carry = sum / 10;
            tail.next = new ListNode(sum % 10);
            tail = tail.next;
        }
        return dummy.next;
    }
}
