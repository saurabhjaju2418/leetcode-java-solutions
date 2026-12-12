package com.saurabhjaju.leetcode.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 20. Valid Parentheses (Easy) - Stack
 * Problem: https://leetcode.com/problems/valid-parentheses/
 *
 * Approach (original explanation):
 * Push each opening bracket onto a stack. A closing bracket is valid only when it matches
 * the most recent unmatched opener on top of the stack, and the string is valid only if
 * nothing is left unmatched at the end.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0020ValidParentheses {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char open = stack.pop();
                boolean matches = (open == '(' && c == ')')
                        || (open == '[' && c == ']')
                        || (open == '{' && c == '}');
                if (!matches) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
