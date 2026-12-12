package com.saurabhjaju.leetcode.graphs;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 417. Pacific Atlantic Water Flow (Medium) - Graphs
 * Problem: https://leetcode.com/problems/pacific-atlantic-water-flow/
 *
 * Approach (original explanation):
 * Instead of flowing downhill from every cell, walk uphill from each ocean's border: water
 * can reach that ocean from exactly the cells this reverse walk visits. Cells visited from
 * both oceans are the answer.
 *
 * Time: O(m * n)
 * Space: O(m * n)
 */
public class P0417PacificAtlanticWaterFlow {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;
        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];
        for (int c = 0; c < cols; c++) {
            flow(heights, 0, c, pacific);
            flow(heights, rows - 1, c, atlantic);
        }
        for (int r = 0; r < rows; r++) {
            flow(heights, r, 0, pacific);
            flow(heights, r, cols - 1, atlantic);
        }
        List<List<Integer>> result = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (pacific[r][c] && atlantic[r][c]) {
                    result.add(List.of(r, c));
                }
            }
        }
        return result;
    }

    private void flow(int[][] heights, int r, int c, boolean[][] seen) {
        seen[r][c] = true;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int[] d : dirs) {
            int nr = r + d[0];
            int nc = c + d[1];
            if (nr < 0 || nc < 0 || nr >= heights.length || nc >= heights[0].length) {
                continue;
            }
            if (!seen[nr][nc] && heights[nr][nc] >= heights[r][c]) {
                flow(heights, nr, nc, seen);
            }
        }
    }
}
