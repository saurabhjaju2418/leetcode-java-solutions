package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 87. Scramble String (Hard) - Dynamic Programming
 * Problem: https://leetcode.com/problems/scramble-string/
 *
 * Approach (original explanation):
 * Memoised recursion over (start in s1, start in s2, length). A pair of substrings
 * can only match when their letter counts agree; then try every split point, both
 * keeping the two halves in order and swapping them.
 *
 * Time: O(n^4)
 * Space: O(n^3)
 */
public class P0087ScrambleString {
    public boolean isScramble(String s1, String s2) {
        int n = s1.length();
        if (n != s2.length()) {
            return false;
        }
        Boolean[][][] memo = new Boolean[n][n][n + 1];
        return solve(s1, s2, 0, 0, n, memo);
    }

    private boolean solve(String s1, String s2, int i, int j, int length,
                          Boolean[][][] memo) {
        if (memo[i][j][length] != null) {
            return memo[i][j][length];
        }
        boolean result = compute(s1, s2, i, j, length, memo);
        memo[i][j][length] = result;
        return result;
    }

    private boolean compute(String s1, String s2, int i, int j, int length,
                            Boolean[][][] memo) {
        if (s1.regionMatches(i, s2, j, length)) {
            return true;
        }
        int[] counts = new int[26];
        for (int t = 0; t < length; t++) {
            counts[s1.charAt(i + t) - 'a']++;
            counts[s2.charAt(j + t) - 'a']--;
        }
        for (int count : counts) {
            if (count != 0) {
                return false;
            }
        }
        for (int split = 1; split < length; split++) {
            boolean straight = solve(s1, s2, i, j, split, memo)
                    && solve(s1, s2, i + split, j + split, length - split, memo);
            boolean swapped = solve(s1, s2, i, j + length - split, split, memo)
                    && solve(s1, s2, i + split, j, length - split, memo);
            if (straight || swapped) {
                return true;
            }
        }
        return false;
    }
}
