package com.saurabhjaju.leetcode.dynamicprogramming;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 119. Pascal's Triangle II (Easy) - Dynamic Programming
 * Problem: https://leetcode.com/problems/pascals-triangle-ii/
 *
 * Approach (original explanation):
 * Build the requested row in place from right to left: each entry becomes the sum
 * of itself and its left neighbour from the previous row, which right-to-left
 * order preserves until it has been used.
 *
 * Time: O(n^2)
 * Space: O(n)
 */
public class P0119PascalsTriangleII {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        row.add(1);
        for (int i = 1; i <= rowIndex; i++) {
            row.add(1);
            for (int j = i - 1; j >= 1; j--) {
                row.set(j, row.get(j) + row.get(j - 1));
            }
        }
        return row;
    }
}
