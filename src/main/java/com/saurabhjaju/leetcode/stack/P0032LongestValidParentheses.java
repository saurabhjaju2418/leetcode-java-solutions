package com.saurabhjaju.leetcode.stack;

/**
 * LeetCode 32. Longest Valid Parentheses (Hard) - Stack
 * Problem: https://leetcode.com/problems/longest-valid-parentheses/
 *
 * Approach (original explanation):
 * Keep a stack of indices, seeded with a sentinel just before the
 * string. Opening brackets push their index; a closing bracket pops
 * its match and the distance to the new stack top is a valid length.
 * An unmatched closing bracket becomes the new sentinel.
 *
 * Time: O(n)
 * Space: O(n)
 */
import java.util.ArrayDeque;
import java.util.Deque;

public class P0032LongestValidParentheses {
    public int longestValidParentheses(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(-1);
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    best = Math.max(best, i - stack.peek());
                }
            }
        }
        return best;
    }
}
