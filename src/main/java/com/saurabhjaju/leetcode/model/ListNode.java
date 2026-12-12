package com.saurabhjaju.leetcode.model;

/**
 * Singly linked list node shared by the linked-list solutions.
 * Mirrors the node shape LeetCode uses, defined here so the
 * solutions compile and can be unit tested outside LeetCode.
 */
public class ListNode {
    public int val;
    public ListNode next;

    public ListNode() {
    }

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}
