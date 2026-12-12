package com.saurabhjaju.leetcode.backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 22. Generate Parentheses (Medium) - Backtracking
 * Problem: https://leetcode.com/problems/generate-parentheses/
 *
 * Approach (original explanation):
 * Build the string left to right, adding an opening bracket while any remain and a closing
 * one only when it would not outnumber the openings. That single balance rule prunes every
 * invalid prefix.
 *
 * Time: O(4^n / sqrt(n))
 * Space: O(n)
 */
public class P0022GenerateParentheses {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        build(n, 0, 0, new StringBuilder(), result);
        return result;
    }

    private void build(int n, int open, int close, StringBuilder current,
                       List<String> result) {
        if (current.length() == 2 * n) {
            result.add(current.toString());
            return;
        }
        if (open < n) {
            current.append('(');
            build(n, open + 1, close, current, result);
            current.deleteCharAt(current.length() - 1);
        }
        if (close < open) {
            current.append(')');
            build(n, open, close + 1, current, result);
            current.deleteCharAt(current.length() - 1);
        }
    }
}
