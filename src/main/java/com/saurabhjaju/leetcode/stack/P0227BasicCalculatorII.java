package com.saurabhjaju.leetcode.stack;

/**
 * LeetCode 227. Basic Calculator II (Medium) - Stack
 * Problem: https://leetcode.com/problems/basic-calculator-ii/
 *
 * Approach (original explanation):
 * Walk the expression keeping the previous operator. Addition and subtraction
 * push a signed value onto a stack, while multiplication and division fold
 * into the value on top, so higher-precedence operations are applied before
 * the final sum.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0227BasicCalculatorII {
    public int calculate(String s) {
        java.util.Deque<Integer> stack = new java.util.ArrayDeque<>();
        char op = '+';
        int num = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            }
            if ((!Character.isDigit(c) && c != ' ') || i == s.length() - 1) {
                switch (op) {
                    case '+' -> stack.push(num);
                    case '-' -> stack.push(-num);
                    case '*' -> stack.push(stack.pop() * num);
                    case '/' -> stack.push(stack.pop() / num);
                    default -> throw new IllegalArgumentException("bad op");
                }
                op = c;
                num = 0;
            }
        }
        int total = 0;
        for (int v : stack) {
            total += v;
        }
        return total;
    }
}
