package com.saurabhjaju.leetcode.heap;

/**
 * LeetCode 502. IPO (Hard) - Heap / Priority Queue
 * Problem: https://leetcode.com/problems/ipo/
 *
 * Approach (original explanation):
 * Sort projects by the capital they require and sweep a pointer adding every
 * newly affordable project to a max-heap keyed by profit. Each round takes the
 * most profitable affordable project, which grows the capital and may unlock
 * more projects.
 *
 * Time: O(n log n)
 * Space: O(n)
 */
public class P0502IPO {
    public int findMaximizedCapital(
            int k, int w, int[] profits, int[] capital) {
        int n = profits.length;
        int[][] projects = new int[n][2];
        for (int i = 0; i < n; i++) {
            projects[i][0] = capital[i];
            projects[i][1] = profits[i];
        }
        java.util.Arrays.sort(projects,
                (a, b) -> Integer.compare(a[0], b[0]));
        java.util.PriorityQueue<Integer> heap = new java.util.PriorityQueue<>(
                java.util.Collections.reverseOrder());
        int idx = 0;
        for (int round = 0; round < k; round++) {
            while (idx < n && projects[idx][0] <= w) {
                heap.offer(projects[idx][1]);
                idx++;
            }
            if (heap.isEmpty()) {
                break;
            }
            w += heap.poll();
        }
        return w;
    }
}
