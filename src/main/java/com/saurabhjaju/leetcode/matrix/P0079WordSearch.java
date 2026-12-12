package com.saurabhjaju.leetcode.matrix;

/**
 * LeetCode 79. Word Search (Medium) - Matrix
 * Problem: https://leetcode.com/problems/word-search/
 *
 * Approach (original explanation):
 * Try every cell as the start of a depth-first walk that must match the next letter at
 * each step. Marking a cell while it is on the current path prevents reuse, and unmarking
 * on the way back restores it for other paths.
 *
 * Time: O(m * n * 4^L)
 * Space: O(L)
 */
public class P0079WordSearch {
    public boolean exist(char[][] board, String word) {
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (search(board, r, c, word, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean search(char[][] board, int r, int c, String word, int index) {
        if (index == word.length()) {
            return true;
        }
        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length
                || board[r][c] != word.charAt(index)) {
            return false;
        }
        char saved = board[r][c];
        board[r][c] = '#';
        boolean found = search(board, r + 1, c, word, index + 1)
                || search(board, r - 1, c, word, index + 1)
                || search(board, r, c + 1, word, index + 1)
                || search(board, r, c - 1, word, index + 1);
        board[r][c] = saved;
        return found;
    }
}
