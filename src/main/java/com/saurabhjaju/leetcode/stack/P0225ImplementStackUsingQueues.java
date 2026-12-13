package com.saurabhjaju.leetcode.stack;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * LeetCode 225. Implement Stack using Queues (Easy) - Stack
 * Problem: https://leetcode.com/problems/implement-stack-using-queues/
 *
 * Approach (original explanation):
 * Use one queue and rotate it on every push: after enqueueing the new\n * element, move all older elements behind it, so the queue front is always\n * the stack top and pop/top stay constant time.
 *
 * Time: O(n) push, O(1) pop/top
 * Space: O(n)
 */
public class P0225ImplementStackUsingQueues {
    private final Queue<Integer> queue = new ArrayDeque<>();

    public void push(int x) {
        queue.offer(x);
        for (int i = 0; i < queue.size() - 1; i++) {
            queue.offer(queue.poll());
        }
    }

    public int pop() {
        return queue.poll();
    }

    public int top() {
        return queue.peek();
    }

    public boolean empty() {
        return queue.isEmpty();
    }
}
