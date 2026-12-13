package com.saurabhjaju.leetcode.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 224. Basic Calculator (Hard) - Stack
 * Problem: https://leetcode.com/problems/basic-calculator/
 *
 * Approach (original explanation):
 * Scan once keeping a running total and the sign that applies to the
 * next number. Opening a parenthesis pushes the current total and sign
 * onto a stack and starts a fresh subtotal; closing one folds the
 * subtotal back into the saved context with its saved sign.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0224BasicCalculator {
    public int calculate(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        int result = 0;
        int sign = 1;
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                int number = 0;
                while (i < s.length() && Character.isDigit(s.charAt(i))) {
                    number = number * 10 + (s.charAt(i) - '0');
                    i++;
                }
                result += sign * number;
                continue;
            } else if (c == '+') {
                sign = 1;
            } else if (c == '-') {
                sign = -1;
            } else if (c == '(') {
                stack.push(result);
                stack.push(sign);
                result = 0;
                sign = 1;
            } else if (c == ')') {
                int savedSign = stack.pop();
                int savedResult = stack.pop();
                result = savedResult + savedSign * result;
            }
            i++;
        }
        return result;
    }
}
