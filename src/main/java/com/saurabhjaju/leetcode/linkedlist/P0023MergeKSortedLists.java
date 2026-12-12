package com.saurabhjaju.leetcode.linkedlist;

import com.saurabhjaju.leetcode.model.ListNode;
import java.util.PriorityQueue;

/**
 * LeetCode 23. Merge k Sorted Lists (Hard) - Linked List
 * Problem: https://leetcode.com/problems/merge-k-sorted-lists/
 *
 * Approach (original explanation):
 * A min-heap holding the current head of each list always exposes the smallest remaining
 * value. Pop it onto the result, then push that node's successor so the heap again covers
 * every unfinished list.
 *
 * Time: O(N log k)
 * Space: O(k)
 */
public class P0023MergeKSortedLists {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> heap =
                new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));
        for (ListNode head : lists) {
            if (head != null) {
                heap.offer(head);
            }
        }
        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        while (!heap.isEmpty()) {
            ListNode node = heap.poll();
            tail.next = node;
            tail = node;
            if (node.next != null) {
                heap.offer(node.next);
            }
        }
        return dummy.next;
    }
}
