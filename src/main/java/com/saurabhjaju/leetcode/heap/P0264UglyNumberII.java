package com.saurabhjaju.leetcode.heap;

import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

/**
 * LeetCode 264. Ugly Number II (Medium) - Heap / Priority Queue
 * Problem: https://leetcode.com/problems/ugly-number-ii/
 *
 * Approach (original explanation):
 * Grow the sequence from 1: repeatedly take the smallest candidate
 * from a min-heap and push its multiples by 2, 3, and 5, skipping
 * values already seen. The nth value popped is the answer.
 *
 * Time: O(n log n)
 * Space: O(n)
 */
public class P0264UglyNumberII {
    public int nthUglyNumber(int n) {
        PriorityQueue<Long> heap = new PriorityQueue<>();
        Set<Long> seen = new HashSet<>();
        heap.offer(1L);
        seen.add(1L);
        long current = 1;
        for (int i = 0; i < n; i++) {
            current = heap.poll();
            for (long p : new long[] {2, 3, 5}) {
                long next = current * p;
                if (seen.add(next)) {
                    heap.offer(next);
                }
            }
        }
        return (int) current;
    }
}
