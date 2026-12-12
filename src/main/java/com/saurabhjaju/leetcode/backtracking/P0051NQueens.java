package com.saurabhjaju.leetcode.backtracking;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * LeetCode 51. N-Queens (Hard) - Backtracking
 * Problem: https://leetcode.com/problems/n-queens/
 *
 * Approach (original explanation):
 * Place one queen per row, tracking occupied columns and both diagonal families in sets so
 * a square is safe exactly when none of its three lines is taken. Undoing each placement
 * on backtrack explores every arrangement.
 *
 * Time: O(n!)
 * Space: O(n^2)
 */
public class P0051NQueens {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        int[] columns = new int[n];
        place(n, 0, columns, new HashSet<>(), new HashSet<>(), new HashSet<>(), result);
        return result;
    }

    private void place(int n, int row, int[] columns, Set<Integer> usedCols,
                       Set<Integer> diagDown, Set<Integer> diagUp,
                       List<List<String>> result) {
        if (row == n) {
            List<String> board = new ArrayList<>();
            for (int r = 0; r < n; r++) {
                char[] line = new char[n];
                java.util.Arrays.fill(line, '.');
                line[columns[r]] = 'Q';
                board.add(new String(line));
            }
            result.add(board);
            return;
        }
        for (int col = 0; col < n; col++) {
            if (usedCols.contains(col) || diagDown.contains(row - col)
                    || diagUp.contains(row + col)) {
                continue;
            }
            columns[row] = col;
            usedCols.add(col);
            diagDown.add(row - col);
            diagUp.add(row + col);
            place(n, row + 1, columns, usedCols, diagDown, diagUp, result);
            usedCols.remove(col);
            diagDown.remove(row - col);
            diagUp.remove(row + col);
        }
    }
}
