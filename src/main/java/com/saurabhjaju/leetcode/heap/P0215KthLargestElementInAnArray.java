package com.saurabhjaju.leetcode.heap;

import java.util.PriorityQueue;

/**
 * LeetCode 215. Kth Largest Element in an Array (Medium) - Heap / Priority Queue
 * Problem: https://leetcode.com/problems/kth-largest-element-in-an-array/
 *
 * Approach (original explanation):
 * Keep only the k largest values seen so far in a min-heap; anything smaller than the heap
 * top cannot matter once the heap is full. At the end the top is the kth largest overall.
 *
 * Time: O(n log k)
 * Space: O(k)
 */
public class P0215KthLargestElementInAnArray {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int value : nums) {
            heap.offer(value);
            if (heap.size() > k) {
                heap.poll();
            }
        }
        return heap.peek();
    }
}
