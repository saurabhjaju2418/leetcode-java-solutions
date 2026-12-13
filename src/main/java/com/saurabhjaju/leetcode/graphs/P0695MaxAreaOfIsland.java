package com.saurabhjaju.leetcode.graphs;

/**
 * LeetCode 695. Max Area of Island (Medium) - Graphs
 * Problem: https://leetcode.com/problems/max-area-of-island/
 *
 * Approach (original explanation):
 * Flood-fill each unvisited land cell with DFS, sinking cells as they are
 * counted so every cell is processed once. The largest flood total seen is
 * the answer; water and already-counted land contribute nothing.
 *
 * Time: O(m * n)
 * Space: O(m * n) worst-case stack
 */
public class P0695MaxAreaOfIsland {
    public int maxAreaOfIsland(int[][] grid) {
        int best = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == 1) {
                    best = Math.max(best, flood(grid, r, c));
                }
            }
        }
        return best;
    }

    private int flood(int[][] grid, int r, int c) {
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length || grid[r][c] != 1) {
            return 0;
        }
        grid[r][c] = 0;
        return 1 + flood(grid, r + 1, c) + flood(grid, r - 1, c)
                + flood(grid, r, c + 1) + flood(grid, r, c - 1);
    }
}
