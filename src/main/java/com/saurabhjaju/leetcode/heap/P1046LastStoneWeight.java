package com.saurabhjaju.leetcode.heap;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * LeetCode 1046. Last Stone Weight (Easy) - Heap / Priority Queue
 * Problem: https://leetcode.com/problems/last-stone-weight/
 *
 * Approach (original explanation):
 * A max-heap always exposes the two heaviest stones. Repeatedly remove both, and if they
 * differ, return the leftover weight to the heap, until at most one stone remains.
 *
 * Time: O(n log n)
 * Space: O(n)
 */
public class P1046LastStoneWeight {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for (int stone : stones) {
            heap.offer(stone);
        }
        while (heap.size() > 1) {
            int heaviest = heap.poll();
            int second = heap.poll();
            if (heaviest != second) {
                heap.offer(heaviest - second);
            }
        }
        return heap.isEmpty() ? 0 : heap.peek();
    }
}
