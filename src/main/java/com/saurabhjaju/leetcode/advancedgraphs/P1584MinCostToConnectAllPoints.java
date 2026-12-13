package com.saurabhjaju.leetcode.advancedgraphs;

/**
 * LeetCode 1584. Min Cost to Connect All Points (Medium) - Advanced Graphs
 * Problem: https://leetcode.com/problems/min-cost-to-connect-all-points/
 *
 * Approach (original explanation):
 * Prim's algorithm without explicitly building every edge: keep, for each
 * point outside the tree, the cheapest Manhattan distance to any point
 * inside it. Repeatedly add the cheapest outside point and refresh the
 * distances from it; the sum of the chosen edges is the minimum cost.
 *
 * Time: O(n^2)
 * Space: O(n)
 */
import java.util.Arrays;

public class P1584MinCostToConnectAllPoints {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        int[] cheapest = new int[n];
        Arrays.fill(cheapest, Integer.MAX_VALUE);
        boolean[] inTree = new boolean[n];
        cheapest[0] = 0;
        int total = 0;
        for (int added = 0; added < n; added++) {
            int pick = -1;
            for (int i = 0; i < n; i++) {
                if (!inTree[i] && (pick == -1 || cheapest[i] < cheapest[pick])) {
                    pick = i;
                }
            }
            inTree[pick] = true;
            total += cheapest[pick];
            for (int i = 0; i < n; i++) {
                if (!inTree[i]) {
                    int d = Math.abs(points[pick][0] - points[i][0])
                            + Math.abs(points[pick][1] - points[i][1]);
                    cheapest[i] = Math.min(cheapest[i], d);
                }
            }
        }
        return total;
    }
}
