package com.saurabhjaju.leetcode.stack;

/**
 * LeetCode 331. Verify Preorder Serialization of a Binary Tree (Medium) - Stack
 * Problem: https://leetcode.com/problems/verify-preorder-serialization-of-a-binary-tree/
 *
 * Approach (original explanation):
 * Count open slots instead of building the tree. Start with one slot
 * for the root. Each token fills one slot; a real node then opens two
 * new slots for its children, a null marker opens none. The string is
 * valid when slots never go negative mid-way and end at exactly zero.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0331VerifyPreorderSerializationOfABinaryTree {

    public boolean isValidSerialization(String preorder) {
        int slots = 1;
        for (String token : preorder.split(",")) {
            if (slots == 0) {
                return false;
            }
            slots--;
            if (!token.equals("#")) {
                slots += 2;
            }
        }
        return slots == 0;
    }
}
