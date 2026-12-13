package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;

/**
 * LeetCode 25. Reverse Nodes in k-Group (Hard) - Linked List
 * Problem: https://leetcode.com/problems/reverse-nodes-in-k-group/
 *
 * Approach (original explanation):
 * First check that a full group of k nodes remains; only then reverse it in
 * place and stitch it between the previous group's tail and the untouched
 * remainder. A short final group is left exactly as it was.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0025ReverseNodesInKGroup {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0, head);
        ListNode groupPrev = dummy;
        while (true) {
            ListNode kth = groupPrev;
            for (int i = 0; i < k && kth != null; i++) {
                kth = kth.next;
            }
            if (kth == null) {
                break;
            }
            ListNode groupNext = kth.next;
            ListNode prev = groupNext;
            ListNode cur = groupPrev.next;
            while (cur != groupNext) {
                ListNode next = cur.next;
                cur.next = prev;
                prev = cur;
                cur = next;
            }
            ListNode oldHead = groupPrev.next;
            groupPrev.next = kth;
            groupPrev = oldHead;
        }
        return dummy.next;
    }
}
