package com.saurabhjaju.leetcode.stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * LeetCode 341. Flatten Nested List Iterator (Medium) - Stack
 * Problem: https://leetcode.com/problems/flatten-nested-list-iterator/
 *
 * Approach (original explanation):
 * Keep pending items on a stack, pushed in reverse order so the next
 * item is always on top. Before answering, expand any nested list on
 * top into its children (again reversed) until a plain integer shows.
 *
 * Time: O(1) amortized per next
 * Space: O(depth + width)
 */
public class P0341FlattenNestedListIterator {

    /** Mirrors the nested-integer shape LeetCode provides. */
    public interface NestedInteger {
        boolean isInteger();

        Integer getInteger();

        List<NestedInteger> getList();
    }

    private final Deque<NestedInteger> stack = new ArrayDeque<>();

    public P0341FlattenNestedListIterator(List<NestedInteger> nestedList) {
        pushAll(nestedList);
    }

    public Integer next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return stack.pop().getInteger();
    }

    public boolean hasNext() {
        while (!stack.isEmpty() && !stack.peek().isInteger()) {
            pushAll(stack.pop().getList());
        }
        return !stack.isEmpty();
    }

    private void pushAll(List<NestedInteger> items) {
        for (int i = items.size() - 1; i >= 0; i--) {
            stack.push(items.get(i));
        }
    }
}
