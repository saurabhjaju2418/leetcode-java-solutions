package com.saurabhjaju.leetcode.heap;

import java.util.PriorityQueue;

/**
 * LeetCode 973. K Closest Points to Origin (Medium) - Heap / Priority Queue
 * Problem: https://leetcode.com/problems/k-closest-points-to-origin/
 *
 * Approach (original explanation):
 * Compare squared distances to avoid floating-point square roots, since squaring preserves
 * the ordering. A max-heap capped at k entries keeps the closest points seen so far and
 * evicts the farthest whenever it grows too large.
 *
 * Time: O(n log k)
 * Space: O(k)
 */
public class P0973KClosestPointsToOrigin {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> heap = new PriorityQueue<>(
                (a, b) -> Integer.compare(distanceSquared(b), distanceSquared(a)));
        for (int[] point : points) {
            heap.offer(point);
            if (heap.size() > k) {
                heap.poll();
            }
        }
        int[][] result = new int[k][];
        for (int i = 0; i < k; i++) {
            result[i] = heap.poll();
        }
        return result;
    }

    private int distanceSquared(int[] point) {
        return point[0] * point[0] + point[1] * point[1];
    }
}
