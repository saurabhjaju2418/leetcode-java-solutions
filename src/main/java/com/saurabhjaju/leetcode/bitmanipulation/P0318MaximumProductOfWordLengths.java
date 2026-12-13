package com.saurabhjaju.leetcode.bitmanipulation;

/**
 * LeetCode 318. Maximum Product of Word Lengths (Medium) - Bit Manipulation
 * Problem: https://leetcode.com/problems/maximum-product-of-word-lengths/
 *
 * Approach (original explanation):
 * Represent each word's letter set as a 26-bit mask. Two words
 * share no letter exactly when their masks AND to zero, so compare
 * every pair of masks and keep the best length product.
 *
 * Time: O(n^2 + total length)
 * Space: O(n)
 */
public class P0318MaximumProductOfWordLengths {

    public int maxProduct(String[] words) {
        int n = words.length;
        int[] masks = new int[n];
        for (int i = 0; i < n; i++) {
            for (char c : words[i].toCharArray()) {
                masks[i] |= 1 << (c - 'a');
            }
        }
        int best = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if ((masks[i] & masks[j]) == 0) {
                    best = Math.max(best, words[i].length() * words[j].length());
                }
            }
        }
        return best;
    }
}
