package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 91. Decode Ways (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/decode-ways/
 *
 * Approach (original explanation):
 * Scan left to right keeping the ways for the previous two prefix lengths. A single
 * non-zero digit extends the previous count, and a valid two-digit pair from ten to
 * twenty-six extends the one before that.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0091DecodeWays {
    public int numDecodings(String s) {
        int prev2 = 1;
        int prev1 = s.charAt(0) == '0' ? 0 : 1;
        for (int i = 2; i <= s.length(); i++) {
            int current = 0;
            if (s.charAt(i - 1) != '0') {
                current += prev1;
            }
            int pair = Integer.parseInt(s.substring(i - 2, i));
            if (pair >= 10 && pair <= 26) {
                current += prev2;
            }
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }
}
