package com.saurabhjaju.leetcode.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 155. Min Stack (Medium) - Stack
 * Problem: https://leetcode.com/problems/min-stack/
 *
 * Approach (original explanation):
 * Keep a second stack alongside the values that stores the minimum of everything up to
 * each depth. Pushing and popping both stacks together means the top of the minimum stack
 * is always the current minimum in constant time. This class itself is the stack:
 * construct it, then call push, pop, top, and getMin.
 *
 * Time: O(1) per op
 * Space: O(n)
 */
public class P0155MinStack {
    private final Deque<Integer> values = new ArrayDeque<>();
    private final Deque<Integer> minimums = new ArrayDeque<>();

    public P0155MinStack() {
    }

    public void push(int val) {
        values.push(val);
        int currentMin = minimums.isEmpty() ? val : Math.min(val, minimums.peek());
        minimums.push(currentMin);
    }

    public void pop() {
        values.pop();
        minimums.pop();
    }

    public int top() {
        return values.peek();
    }

    public int getMin() {
        return minimums.peek();
    }
}
