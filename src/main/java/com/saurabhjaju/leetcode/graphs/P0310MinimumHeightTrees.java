package com.saurabhjaju.leetcode.graphs;

/**
 * LeetCode 310. Minimum Height Trees (Medium) - Graphs
 * Problem: https://leetcode.com/problems/minimum-height-trees/
 *
 * Approach (original explanation):
 * Peel leaves layer by layer (topological trimming). The last one
 * or two nodes left are the tree centres, which minimise height.
 *
 * Time: O(n)
 * Space: O(n)
 */
import java.util.ArrayList;
import java.util.List;

public class P0310MinimumHeightTrees {

    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if (n == 1) {
            return List.of(0);
        }
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        int[] degree = new int[n];
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
            degree[e[0]]++;
            degree[e[1]]++;
        }
        List<Integer> leaves = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (degree[i] == 1) {
                leaves.add(i);
            }
        }
        int remaining = n;
        while (remaining > 2) {
            remaining -= leaves.size();
            List<Integer> next = new ArrayList<>();
            for (int leaf : leaves) {
                for (int nb : adj.get(leaf)) {
                    if (--degree[nb] == 1) {
                        next.add(nb);
                    }
                }
            }
            leaves = next;
        }
        return leaves;
    }
}
