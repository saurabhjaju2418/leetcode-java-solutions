package com.saurabhjaju.leetcode.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 150. Evaluate Reverse Polish Notation (Medium) - Stack
 * Problem: https://leetcode.com/problems/evaluate-reverse-polish-notation/
 *
 * Approach (original explanation):
 * Read tokens left to right, pushing numbers onto a stack. An operator pops the two most
 * recent values, applies itself in the original order, and pushes the result back, so one
 * value remains at the end.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0150EvaluateReversePolishNotation {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : tokens) {
            switch (token) {
                case "+", "-", "*", "/" -> {
                    int b = stack.pop();
                    int a = stack.pop();
                    int result = switch (token) {
                        case "+" -> a + b;
                        case "-" -> a - b;
                        case "*" -> a * b;
                        default -> a / b;
                    };
                    stack.push(result);
                }
                default -> stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }
}
