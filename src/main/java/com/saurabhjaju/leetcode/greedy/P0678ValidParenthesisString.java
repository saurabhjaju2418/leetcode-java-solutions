package com.saurabhjaju.leetcode.greedy;

/**
 * LeetCode 678. Valid Parenthesis String (Medium) - Greedy
 * Problem: https://leetcode.com/problems/valid-parenthesis-string/
 *
 * Approach (original explanation):
 * A wildcard can act as an opening bracket, a closing bracket, or nothing,
 * so instead of one balance track the whole range of balances still
 * possible: the lowest and highest open counts. A closing bracket lowers
 * both, an opening raises both, and a wildcard widens the range. The
 * string works if zero is still inside the range at the end.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0678ValidParenthesisString {
    public boolean checkValidString(String s) {
        int low = 0;
        int high = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                low++;
                high++;
            } else if (c == ')') {
                low = Math.max(0, low - 1);
                high--;
            } else {
                low = Math.max(0, low - 1);
                high++;
            }
            if (high < 0) {
                return false;
            }
        }
        return low == 0;
    }
}
