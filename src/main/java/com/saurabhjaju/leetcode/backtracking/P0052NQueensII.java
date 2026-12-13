package com.saurabhjaju.leetcode.backtracking;

/**
 * LeetCode 52. N-Queens II (Hard) - Backtracking
 * Problem: https://leetcode.com/problems/n-queens-ii/
 *
 * Approach (original explanation):
 * Place one queen per row and remember which columns and both kinds
 * of diagonals are already attacked, so a square is safe exactly when
 * none of its three markers is set. Counting the complete placements
 * reached this way gives the number of solutions without storing boards.
 *
 * Time: O(n!)
 * Space: O(n)
 */
public class P0052NQueensII {
    private int count;

    public int totalNQueens(int n) {
        count = 0;
        place(0, n, new boolean[n], new boolean[2 * n],
                new boolean[2 * n]);
        return count;
    }

    private void place(int row, int n, boolean[] columns,
            boolean[] diagDown, boolean[] diagUp) {
        if (row == n) {
            count++;
            return;
        }
        for (int col = 0; col < n; col++) {
            int down = row - col + n;
            int up = row + col;
            if (!columns[col] && !diagDown[down] && !diagUp[up]) {
                columns[col] = diagDown[down] = diagUp[up] = true;
                place(row + 1, n, columns, diagDown, diagUp);
                columns[col] = diagDown[down] = diagUp[up] = false;
            }
        }
    }
}
