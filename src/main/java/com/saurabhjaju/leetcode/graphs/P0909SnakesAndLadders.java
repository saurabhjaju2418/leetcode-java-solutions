package com.saurabhjaju.leetcode.graphs;

import java.util.ArrayDeque;
import java.util.Queue;


/**
 * LeetCode 909. Snakes and Ladders (Medium) - Graphs
 * Problem: https://leetcode.com/problems/snakes-and-ladders/
 *
 * Approach (original explanation):
 * Model every square as a graph node and each dice roll as an edge to
 * the next six squares, following a snake or ladder when one starts
 * there. Breadth-first search from square 1 gives the fewest rolls;
 * labels are converted to board coordinates accounting for the
 * alternating row direction.
 *
 * Time: O(n^2)
 * Space: O(n^2)
 */
public class P0909SnakesAndLadders {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        int target = n * n;
        boolean[] seen = new boolean[target + 1];
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(1);
        seen[1] = true;
        int rolls = 0;
        while (!queue.isEmpty()) {
            for (int size = queue.size(); size > 0; size--) {
                int square = queue.poll();
                if (square == target) {
                    return rolls;
                }
                for (int next = square + 1;
                        next <= Math.min(square + 6, target); next++) {
                    int dest = destination(board, next);
                    if (!seen[dest]) {
                        seen[dest] = true;
                        queue.add(dest);
                    }
                }
            }
            rolls++;
        }
        return -1;
    }

    private int destination(int[][] board, int label) {
        int n = board.length;
        int rowFromBottom = (label - 1) / n;
        int row = n - 1 - rowFromBottom;
        int offset = (label - 1) % n;
        int col = rowFromBottom % 2 == 0 ? offset : n - 1 - offset;
        return board[row][col] == -1 ? label : board[row][col];
    }
}
