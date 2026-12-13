package com.saurabhjaju.leetcode.graphs;

/**
 * LeetCode 684. Redundant Connection (Medium) - Graphs
 * Problem: https://leetcode.com/problems/redundant-connection/
 *
 * Approach (original explanation):
 * Feed the edges into a union-find one at a time. The first edge whose
 * endpoints are already in the same component is the one that closes a
 * cycle, and because we scan in input order it is also the last such edge
 * the problem asks for.
 *
 * Time: O(n * alpha(n))
 * Space: O(n)
 */
public class P0684RedundantConnection {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        int[] parent = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            parent[i] = i;
        }
        for (int[] edge : edges) {
            int rootA = find(parent, edge[0]);
            int rootB = find(parent, edge[1]);
            if (rootA == rootB) {
                return edge;
            }
            parent[rootA] = rootB;
        }
        return new int[0];
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
