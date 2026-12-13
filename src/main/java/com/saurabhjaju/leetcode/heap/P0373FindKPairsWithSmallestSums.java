package com.saurabhjaju.leetcode.heap;

/**
 * LeetCode 373. Find K Pairs with Smallest Sums (Medium) - Heap / Priority Queue
 * Problem: https://leetcode.com/problems/find-k-pairs-with-smallest-sums/
 *
 * Approach (original explanation):
 * Seed a min-heap with the first element of one array paired against the start
 * of the other, then repeatedly take the smallest pair and advance the second
 * index. Because both arrays are sorted, the heap always holds the next
 * candidate sums in order.
 *
 * Time: O(k log k)
 * Space: O(k)
 */
public class P0373FindKPairsWithSmallestSums {
    public java.util.List<java.util.List<Integer>> kSmallestPairs(
            int[] nums1, int[] nums2, int k) {
        java.util.List<java.util.List<Integer>> result =
                new java.util.ArrayList<>();
        if (nums1.length == 0 || nums2.length == 0 || k == 0) {
            return result;
        }
        java.util.PriorityQueue<int[]> heap = new java.util.PriorityQueue<>(
                (a, b) -> Integer.compare(
                        nums1[a[0]] + nums2[a[1]],
                        nums1[b[0]] + nums2[b[1]]));
        for (int i = 0; i < Math.min(nums1.length, k); i++) {
            heap.offer(new int[] {i, 0});
        }
        while (result.size() < k && !heap.isEmpty()) {
            int[] pair = heap.poll();
            result.add(java.util.List.of(nums1[pair[0]], nums2[pair[1]]));
            if (pair[1] + 1 < nums2.length) {
                heap.offer(new int[] {pair[0], pair[1] + 1});
            }
        }
        return result;
    }
}
