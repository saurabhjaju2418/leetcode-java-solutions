package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 44. Wildcard Matching (Hard) - Dynamic Programming
 * Problem: https://leetcode.com/problems/wildcard-matching/
 *
 * Approach (original explanation):
 * Greedy scan with backtracking to the last star: question marks and
 * equal letters advance both pointers, a star is remembered and first
 * matched against nothing, and on a mismatch the star is retried
 * consuming one more character. Trailing stars can match the empty
 * remainder.
 *
 * Time: O(n * m)
 * Space: O(1)
 */
public class P0044WildcardMatching {
    public boolean isMatch(String s, String p) {
        int si = 0;
        int pi = 0;
        int star = -1;
        int starMatch = 0;
        while (si < s.length()) {
            if (pi < p.length()
                    && (p.charAt(pi) == '?' || p.charAt(pi) == s.charAt(si))) {
                si++;
                pi++;
            } else if (pi < p.length() && p.charAt(pi) == '*') {
                star = pi++;
                starMatch = si;
            } else if (star != -1) {
                pi = star + 1;
                si = ++starMatch;
            } else {
                return false;
            }
        }
        while (pi < p.length() && p.charAt(pi) == '*') {
            pi++;
        }
        return pi == p.length();
    }
}
