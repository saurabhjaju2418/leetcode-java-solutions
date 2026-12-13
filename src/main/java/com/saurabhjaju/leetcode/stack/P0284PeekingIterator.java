package com.saurabhjaju.leetcode.stack;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * LeetCode 284. Peeking Iterator (Medium) - Stack
 * Problem: https://leetcode.com/problems/peeking-iterator/
 *
 * Approach (original explanation):
 * Wrap the underlying iterator with a one-element lookahead buffer.
 * peek() fills the buffer if it is empty and returns it without
 * consuming; next() drains the buffer first and only pulls from the
 * wrapped iterator when no buffered element is waiting.
 *
 * Time: O(1) amortized per operation
 * Space: O(1)
 */
public class P0284PeekingIterator<T> implements Iterator<T> {

    private final Iterator<T> inner;
    private T buffered;
    private boolean hasBuffered;

    public P0284PeekingIterator(Iterator<T> iterator) {
        this.inner = iterator;
    }

    public T peek() {
        if (!hasBuffered) {
            if (!inner.hasNext()) {
                throw new NoSuchElementException();
            }
            buffered = inner.next();
            hasBuffered = true;
        }
        return buffered;
    }

    @Override
    public T next() {
        if (hasBuffered) {
            T value = buffered;
            buffered = null;
            hasBuffered = false;
            return value;
        }
        return inner.next();
    }

    @Override
    public boolean hasNext() {
        return hasBuffered || inner.hasNext();
    }
}
