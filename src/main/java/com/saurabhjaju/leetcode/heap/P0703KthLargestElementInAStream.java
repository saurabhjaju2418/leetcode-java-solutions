package com.saurabhjaju.leetcode.heap;

import java.util.PriorityQueue;

/**
 * LeetCode 703. Kth Largest Element in a Stream (Easy) - Heap / Priority Queue
 * Problem: https://leetcode.com/problems/kth-largest-element-in-a-stream/
 *
 * Approach (original explanation):
 * Keep a min-heap holding only the k largest values seen so far, so its smallest element
 * is exactly the k-th largest. Each new value enters the heap and any excess smallest
 * value is evicted, keeping the heap size at k. This class itself is the stream structure:
 * construct it with k and the initial values, then call add.
 *
 * Time: O(log k) per add
 * Space: O(k)
 */
public class P0703KthLargestElementInAStream {
    private final int k;
    private final PriorityQueue<Integer> heap = new PriorityQueue<>();

    public P0703KthLargestElementInAStream(int k, int[] nums) {
        this.k = k;
        for (int n : nums) {
            add(n);
        }
    }

    public int add(int val) {
        heap.offer(val);
        if (heap.size() > k) {
            heap.poll();
        }
        return heap.peek();
    }
}
