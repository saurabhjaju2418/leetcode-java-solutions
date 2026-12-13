package com.saurabhjaju.leetcode.linkedlist;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 138. Copy List with Random Pointer (Medium) - Linked List
 * Problem: https://leetcode.com/problems/copy-list-with-random-pointer/
 *
 * Approach (original explanation):
 * Two passes with a map from each original node to its copy. The first pass
 * creates every copy so the second pass can wire next and random pointers to
 * copies that already exist, whatever order they point in.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0138CopyListWithRandomPointer {
    public static class Node {
        public int val;
        public Node next;
        public Node random;

        public Node(int val) {
            this.val = val;
        }
    }

    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }
        Map<Node, Node> copies = new HashMap<>();
        for (Node cur = head; cur != null; cur = cur.next) {
            copies.put(cur, new Node(cur.val));
        }
        for (Node cur = head; cur != null; cur = cur.next) {
            Node copy = copies.get(cur);
            copy.next = copies.get(cur.next);
            copy.random = copies.get(cur.random);
        }
        return copies.get(head);
    }
}
