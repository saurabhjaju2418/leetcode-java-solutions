package com.saurabhjaju.leetcode.heap;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * LeetCode 295. Find Median from Data Stream (Hard) - Heap / Priority Queue
 * Problem: https://leetcode.com/problems/find-median-from-data-stream/
 *
 * Approach (original explanation):
 * Split the stream into a lower half kept in a max-heap and an upper half in a min-heap,
 * with sizes differing by at most one. The median is then a heap top, or the average of
 * both tops for an even count.
 *
 * Time: O(log n) per add
 * Space: O(n)
 */
public class P0295FindMedianFromDataStream {
    private final PriorityQueue<Integer> lower =
            new PriorityQueue<>(Collections.reverseOrder());
    private final PriorityQueue<Integer> upper = new PriorityQueue<>();

    public P0295FindMedianFromDataStream() {
    }

    public void addNum(int num) {
        lower.offer(num);
        upper.offer(lower.poll());
        if (upper.size() > lower.size()) {
            lower.offer(upper.poll());
        }
    }

    public double findMedian() {
        if (lower.size() > upper.size()) {
            return lower.peek();
        }
        return (lower.peek() + upper.peek()) / 2.0;
    }
}
