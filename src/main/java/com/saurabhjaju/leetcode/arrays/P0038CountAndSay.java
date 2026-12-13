package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 38. Count and Say (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/count-and-say/
 *
 * Approach (original explanation):
 * Start from the first term and repeatedly describe the previous one:
 * walk it once, count each run of the same digit, and append count
 * followed by digit. Each round builds the next term from scratch.
 *
 * Time: O(n * L)
 * Space: O(L)
 */
public class P0038CountAndSay {
    public String countAndSay(int n) {
        String term = "1";
        for (int round = 1; round < n; round++) {
            StringBuilder next = new StringBuilder();
            int i = 0;
            while (i < term.length()) {
                int j = i;
                while (j < term.length() && term.charAt(j) == term.charAt(i)) {
                    j++;
                }
                next.append(j - i).append(term.charAt(i));
                i = j;
            }
            term = next.toString();
        }
        return term;
    }
}
