package com.saurabhjaju.leetcode.trees;

/**
 * LeetCode 117. Populating Next Right Pointers in Each Node II (Medium) - Trees
 * Problem: https://leetcode.com/problems/populating-next-right-pointers-in-each-node-ii/
 *
 * Approach (original explanation):
 * Walk level by level using the next pointers already set on the
 * current level. A dummy node anchors the chain being built for the
 * level below, so children are linked left to right with no queue.
 *
 * Time: O(n)
 * Space: O(1) extra
 */
public class P0117PopulatingNextRightPointersInEachNodeII {

    /** Node shape with a next pointer, as this problem requires. */
    public static class Node {
        public int val;
        public Node left;
        public Node right;
        public Node next;

        public Node(int val) {
            this.val = val;
        }
    }

    public Node connect(Node root) {
        Node levelStart = root;
        while (levelStart != null) {
            Node dummy = new Node(0);
            Node tail = dummy;
            for (Node current = levelStart; current != null; current = current.next) {
                if (current.left != null) {
                    tail.next = current.left;
                    tail = tail.next;
                }
                if (current.right != null) {
                    tail.next = current.right;
                    tail = tail.next;
                }
            }
            levelStart = dummy.next;
        }
        return root;
    }
}
