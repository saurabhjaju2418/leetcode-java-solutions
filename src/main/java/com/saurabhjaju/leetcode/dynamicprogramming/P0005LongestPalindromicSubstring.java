package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 5. Longest Palindromic Substring (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/longest-palindromic-substring/
 *
 * Approach (original explanation):
 * Every palindrome grows around a centre, either a single character or the gap between
 * two. Expanding around all centres and keeping the widest span found gives the longest
 * palindromic substring.
 *
 * Time: O(n^2)
 * Space: O(1)
 */
public class P0005LongestPalindromicSubstring {
    public String longestPalindrome(String s) {
        int bestStart = 0;
        int bestLength = 1;
        for (int centre = 0; centre < s.length(); centre++) {
            int odd = expand(s, centre, centre);
            int even = expand(s, centre, centre + 1);
            int length = Math.max(odd, even);
            if (length > bestLength) {
                bestLength = length;
                bestStart = centre - (length - 1) / 2;
            }
        }
        return s.substring(bestStart, bestStart + bestLength);
    }

    private int expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }
}
