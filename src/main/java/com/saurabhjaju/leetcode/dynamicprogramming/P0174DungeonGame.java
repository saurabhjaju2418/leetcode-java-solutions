package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 174. Dungeon Game (Hard) - Dynamic Programming
 * Problem: https://leetcode.com/problems/dungeon-game/
 *
 * Approach (original explanation):
 * Work backwards from the destination: each cell must keep health at least 1
 * after its own delta and enough to enter the cheaper of its right and down
 * neighbours. One rolling row holds the needed health from below.
 *
 * Time: O(m * n)
 * Space: O(n)
 */
public class P0174DungeonGame {
    public int calculateMinimumHP(int[][] dungeon) {
        int m = dungeon.length;
        int n = dungeon[0].length;
        int[] need = new int[n + 1];
        java.util.Arrays.fill(need, Integer.MAX_VALUE);
        need[n - 1] = 1;
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                int best = Math.min(need[j], need[j + 1]);
                if (i == m - 1 && j == n - 1) {
                    best = 1;
                }
                need[j] = Math.max(1, best - dungeon[i][j]);
            }
            need[n] = Integer.MAX_VALUE;
        }
        return need[0];
    }
}
