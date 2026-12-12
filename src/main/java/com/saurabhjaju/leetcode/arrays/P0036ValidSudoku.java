package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 36. Valid Sudoku (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/valid-sudoku/
 *
 * Approach (original explanation):
 * Track which digits have been seen in each row, column, and 3x3 box using three sets of
 * bitmasks. A filled cell is valid only if its digit bit is clear in all three masks;
 * setting the bits as we go makes any repeat fail immediately.
 *
 * Time: O(81)
 * Space: O(81)
 */
public class P0036ValidSudoku {
    public boolean isValidSudoku(char[][] board) {
        int[] rows = new int[9];
        int[] cols = new int[9];
        int[] boxes = new int[9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char ch = board[r][c];
                if (ch == '.') {
                    continue;
                }
                int bit = 1 << (ch - '1');
                int box = (r / 3) * 3 + (c / 3);
                if ((rows[r] & bit) != 0 || (cols[c] & bit) != 0 || (boxes[box] & bit) != 0) {
                    return false;
                }
                rows[r] |= bit;
                cols[c] |= bit;
                boxes[box] |= bit;
            }
        }
        return true;
    }
}
