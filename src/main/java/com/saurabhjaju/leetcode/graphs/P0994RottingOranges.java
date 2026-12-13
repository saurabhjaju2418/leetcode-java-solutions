package com.saurabhjaju.leetcode.graphs;

/**
 * LeetCode 994. Rotting Oranges (Medium) - Graphs
 * Problem: https://leetcode.com/problems/rotting-oranges/
 *
 * Approach (original explanation):
 * Start a breadth-first wave from every rotten orange at once, so each
 * minute expands the frontier by one cell in four directions. Counting the
 * fresh oranges up front tells us whether the wave ever reached all of
 * them; if some remain, the answer is impossible.
 *
 * Time: O(m * n)
 * Space: O(m * n)
 */
import java.util.ArrayDeque;
import java.util.Queue;

public class P0994RottingOranges {
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        int fresh = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    queue.offer(new int[] {r, c});
                } else if (grid[r][c] == 1) {
                    fresh++;
                }
            }
        }
        int minutes = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!queue.isEmpty() && fresh > 0) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] cell = queue.poll();
                for (int[] d : dirs) {
                    int nr = cell[0] + d[0];
                    int nc = cell[1] + d[1];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2;
                        fresh--;
                        queue.offer(new int[] {nr, nc});
                    }
                }
            }
            minutes++;
        }
        return fresh == 0 ? minutes : -1;
    }
}
