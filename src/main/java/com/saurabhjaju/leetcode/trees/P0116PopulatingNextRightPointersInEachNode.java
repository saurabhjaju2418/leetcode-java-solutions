package com.saurabhjaju.leetcode.trees;

/**
 * LeetCode 116. Populating Next Right Pointers in Each Node (Medium) - Trees
 * Problem: https://leetcode.com/problems/populating-next-right-pointers-in-each-node/
 *
 * Approach (original explanation):
 * The tree is perfect, so link each left child to its right sibling
 * and each right child to the left child of the parent's next node,
 * then move down one level using the links just made.
 *
 * Time: O(n)
 * Space: O(1) extra
 */
public class P0116PopulatingNextRightPointersInEachNode {

    /** Node shape with a next pointer, as this problem needs. */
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
        while (levelStart != null && levelStart.left != null) {
            Node node = levelStart;
            while (node != null) {
                node.left.next = node.right;
                if (node.next != null) {
                    node.right.next = node.next.left;
                }
                node = node.next;
            }
            levelStart = levelStart.left;
        }
        return root;
    }
}
