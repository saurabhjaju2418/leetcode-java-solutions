package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 214. Shortest Palindrome (Hard) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/shortest-palindrome/
 *
 * Approach (original explanation):
 * Find the longest palindromic prefix with a KMP failure table built on
 * s + '#' + reversed(s); the table's last value is that prefix length.
 * Prepend the reverse of the remaining suffix.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0214ShortestPalindrome {
    public String shortestPalindrome(String s) {
        String reversed = new StringBuilder(s).reverse().toString();
        String combined = s + "#" + reversed;
        int[] fail = new int[combined.length()];
        for (int i = 1; i < combined.length(); i++) {
            int j = fail[i - 1];
            while (j > 0 && combined.charAt(i) != combined.charAt(j)) {
                j = fail[j - 1];
            }
            if (combined.charAt(i) == combined.charAt(j)) {
                j++;
            }
            fail[i] = j;
        }
        int prefix = fail[combined.length() - 1];
        return reversed.substring(0, s.length() - prefix) + s;
    }
}
