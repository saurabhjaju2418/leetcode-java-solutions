package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 647. Palindromic Substrings (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/palindromic-substrings/
 *
 * Approach (original explanation):
 * Expanding around each possible centre visits every palindromic substring exactly once,
 * counting one for each successful widening step. Odd and even centres together cover all
 * lengths.
 *
 * Time: O(n^2)
 * Space: O(1)
 */
public class P0647PalindromicSubstrings {
    public int countSubstrings(String s) {
        int total = 0;
        for (int centre = 0; centre < s.length(); centre++) {
            total += expand(s, centre, centre);
            total += expand(s, centre, centre + 1);
        }
        return total;
    }

    private int expand(String s, int left, int right) {
        int count = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            count++;
            left--;
            right++;
        }
        return count;
    }
}
