package com.saurabhjaju.leetcode.graphs;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * LeetCode 200. Number of Islands (Medium) - Graphs
 * Problem: https://leetcode.com/problems/number-of-islands/
 *
 * Approach (original explanation):
 * Scan the grid and whenever an unvisited land cell appears, count one island and flood-
 * fill its connected land, marking cells as water so they are not counted again. Each cell
 * is processed a constant number of times.
 *
 * Time: O(m * n)
 * Space: O(m * n)
 */
public class P0200NumberOfIslands {
    public int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int islands = 0;
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] != '1') {
                    continue;
                }
                islands++;
                Queue<int[]> queue = new ArrayDeque<>();
                queue.offer(new int[] {r, c});
                grid[r][c] = '0';
                while (!queue.isEmpty()) {
                    int[] cell = queue.poll();
                    for (int[] d : directions) {
                        int nr = cell[0] + d[0];
                        int nc = cell[1] + d[1];
                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                                && grid[nr][nc] == '1') {
                            grid[nr][nc] = '0';
                            queue.offer(new int[] {nr, nc});
                        }
                    }
                }
            }
        }
        return islands;
    }
}
