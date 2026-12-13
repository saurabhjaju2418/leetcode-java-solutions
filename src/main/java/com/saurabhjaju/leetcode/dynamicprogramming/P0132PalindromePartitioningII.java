package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 132. Palindrome Partitioning II (Hard) - Dynamic Programming
 * Problem: https://leetcode.com/problems/palindrome-partitioning-ii/
 *
 * Approach (original explanation):
 * Precompute which substrings are palindromes by expanding around centres. Then
 * cuts[i] is the fewest cuts for the prefix ending at i: zero when the whole
 * prefix is a palindrome, otherwise one plus the best cut before a palindromic
 * suffix.
 *
 * Time: O(n^2)
 * Space: O(n^2)
 */
public class P0132PalindromePartitioningII {
    public int minCut(String s) {
        int n = s.length();
        if (n <= 1) {
            return 0;
        }
        boolean[][] palindrome = new boolean[n][n];
        for (int centre = 0; centre < n; centre++) {
            expand(s, centre, centre, palindrome);
            expand(s, centre, centre + 1, palindrome);
        }
        int[] cuts = new int[n];
        for (int end = 0; end < n; end++) {
            if (palindrome[0][end]) {
                cuts[end] = 0;
                continue;
            }
            cuts[end] = end;
            for (int start = 1; start <= end; start++) {
                if (palindrome[start][end]) {
                    cuts[end] = Math.min(cuts[end], cuts[start - 1] + 1);
                }
            }
        }
        return cuts[n - 1];
    }

    private void expand(String s, int left, int right, boolean[][] palindrome) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            palindrome[left][right] = true;
            left--;
            right++;
        }
    }
}
