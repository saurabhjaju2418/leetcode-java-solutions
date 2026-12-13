package com.saurabhjaju.leetcode.matrix;

/**
 * LeetCode 289. Game of Life (Medium) - Matrix
 * Problem: https://leetcode.com/problems/game-of-life/
 *
 * Approach (original explanation):
 * Encode the next state into the cell itself: 2 means was alive and
 * dies, 3 means was dead and is born. Neighbour counts read the
 * original state from values 1 and 2, then a second pass keeps only
 * the next state, so no copy of the board is needed.
 *
 * Time: O(m * n)
 * Space: O(1) extra
 */
public class P0289GameOfLife {
    public void gameOfLife(int[][] board) {
        int rows = board.length;
        int cols = board[0].length;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int live = 0;
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        if (dr == 0 && dc == 0) {
                            continue;
                        }
                        int nr = r + dr;
                        int nc = c + dc;
                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                                && (board[nr][nc] == 1 || board[nr][nc] == 2)) {
                            live++;
                        }
                    }
                }
                if (board[r][c] == 1 && (live < 2 || live > 3)) {
                    board[r][c] = 2;
                } else if (board[r][c] == 0 && live == 3) {
                    board[r][c] = 3;
                }
            }
        }
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                board[r][c] = board[r][c] == 1 || board[r][c] == 3 ? 1 : 0;
            }
        }
    }
}
