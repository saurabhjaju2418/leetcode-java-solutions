package com.saurabhjaju.leetcode.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 232. Implement Queue using Stacks (Easy) - Stack
 * Problem: https://leetcode.com/problems/implement-queue-using-stacks/
 *
 * Approach (original explanation):
 * Push onto an inbox stack and pop from an outbox stack. Only when the\n * outbox is empty, pour the whole inbox into it, reversing the order so\n * the oldest element lands on top; each element moves at most twice.
 *
 * Time: O(1) amortised
 * Space: O(n)
 */
public class P0232ImplementQueueUsingStacks {
    private final Deque<Integer> inbox = new ArrayDeque<>();
    private final Deque<Integer> outbox = new ArrayDeque<>();

    public void push(int x) {
        inbox.push(x);
    }

    public int pop() {
        refill();
        return outbox.pop();
    }

    public int peek() {
        refill();
        return outbox.peek();
    }

    public boolean empty() {
        return inbox.isEmpty() && outbox.isEmpty();
    }

    private void refill() {
        if (outbox.isEmpty()) {
            while (!inbox.isEmpty()) {
                outbox.push(inbox.pop());
            }
        }
    }
}
