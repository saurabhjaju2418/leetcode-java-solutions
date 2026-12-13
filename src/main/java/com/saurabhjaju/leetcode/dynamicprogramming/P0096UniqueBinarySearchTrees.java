package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 96. Unique Binary Search Trees (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/unique-binary-search-trees/
 *
 * Approach (original explanation):
 * Choosing the root splits the remaining keys into a left group and a right group
 * whose sizes depend only on the root's rank. Multiply the counts for the two sides
 * and sum over every root choice, reusing counts for smaller sizes.
 *
 * Time: O(n^2)
 * Space: O(n)
 */
public class P0096UniqueBinarySearchTrees {
    public int numTrees(int n) {
        int[] count = new int[n + 1];
        count[0] = 1;
        count[1] = 1;
        for (int size = 2; size <= n; size++) {
            for (int rootRank = 1; rootRank <= size; rootRank++) {
                count[size] += count[rootRank - 1] * count[size - rootRank];
            }
        }
        return count[n];
    }
}
