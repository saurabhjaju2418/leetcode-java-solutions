package com.saurabhjaju.leetcode.advancedgraphs;

/**
 * LeetCode 778. Swim in Rising Water (Hard) - Advanced Graphs
 * Problem: https://leetcode.com/problems/swim-in-rising-water/
 *
 * Approach (original explanation):
 * Dijkstra where the cost of a path is the highest cell on it instead of a
 * sum: always expand the reachable cell with the smallest maximum-so-far.
 * The first time the bottom-right corner is settled, its value is the
 * earliest time a swim across is possible.
 *
 * Time: O(n^2 log n)
 * Space: O(n^2)
 */
import java.util.PriorityQueue;

public class P0778SwimInWater {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        boolean[][] visited = new boolean[n][n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[2] - b[2]);
        pq.offer(new int[] {0, 0, grid[0][0]});
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int r = cur[0];
            int c = cur[1];
            if (visited[r][c]) {
                continue;
            }
            visited[r][c] = true;
            if (r == n - 1 && c == n - 1) {
                return cur[2];
            }
            for (int[] d : dirs) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr >= 0 && nr < n && nc >= 0 && nc < n && !visited[nr][nc]) {
                    pq.offer(new int[] {nr, nc, Math.max(cur[2], grid[nr][nc])});
                }
            }
        }
        return -1;
    }
}
