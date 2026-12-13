package com.saurabhjaju.leetcode.backtracking;

/**
 * LeetCode 37. Sudoku Solver (Hard) - Backtracking
 * Problem: https://leetcode.com/problems/sudoku-solver/
 *
 * Approach (original explanation):
 * Track which digits each row, column, and 3x3 box already uses. Fill
 * empty cells one by one, trying only digits absent from all three
 * sets, and undo the choice when a later cell gets stuck. The first
 * complete board is the answer, written back in place.
 *
 * Time: O(9^k)
 * Space: O(81)
 */
public class P0037SudokuSolver {
    private final boolean[][] rows = new boolean[9][10];
    private final boolean[][] cols = new boolean[9][10];
    private final boolean[][] boxes = new boolean[9][10];

    public void solveSudoku(char[][] board) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') {
                    place(r, c, board[r][c] - '0', true);
                }
            }
        }
        solve(board, 0);
    }

    private boolean solve(char[][] board, int pos) {
        if (pos == 81) {
            return true;
        }
        int r = pos / 9;
        int c = pos % 9;
        if (board[r][c] != '.') {
            return solve(board, pos + 1);
        }
        for (int d = 1; d <= 9; d++) {
            if (!rows[r][d] && !cols[c][d] && !boxes[box(r, c)][d]) {
                board[r][c] = (char) ('0' + d);
                place(r, c, d, true);
                if (solve(board, pos + 1)) {
                    return true;
                }
                place(r, c, d, false);
                board[r][c] = '.';
            }
        }
        return false;
    }

    private void place(int r, int c, int d, boolean used) {
        rows[r][d] = used;
        cols[c][d] = used;
        boxes[box(r, c)][d] = used;
    }

    private int box(int r, int c) {
        return (r / 3) * 3 + c / 3;
    }
}
