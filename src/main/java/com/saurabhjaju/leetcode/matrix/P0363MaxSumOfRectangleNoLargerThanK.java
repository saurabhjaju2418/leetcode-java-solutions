package com.saurabhjaju.leetcode.matrix;

import java.util.TreeSet;

/**
 * LeetCode 363. Max Sum of Rectangle No Larger Than K (Hard) - Matrix
 * Problem: https://leetcode.com/problems/max-sum-of-rectangle-no-larger-than-k/
 *
 * Approach (original explanation):
 * Fix a pair of left and right column borders and compress each row
 * into one running sum, turning the rectangle hunt into a subarray
 * problem. A sorted set of prefix sums finds, for each new prefix,
 * the smallest earlier prefix that keeps the difference within k.
 *
 * Time: O(c^2 * r log r)
 * Space: O(r)
 */
public class P0363MaxSumOfRectangleNoLargerThanK {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int best = Integer.MIN_VALUE;
        for (int left = 0; left < cols; left++) {
            int[] rowSums = new int[rows];
            for (int right = left; right < cols; right++) {
                for (int r = 0; r < rows; r++) {
                    rowSums[r] += matrix[r][right];
                }
                TreeSet<Integer> prefixes = new TreeSet<>();
                prefixes.add(0);
                int prefix = 0;
                for (int sum : rowSums) {
                    prefix += sum;
                    Integer candidate = prefixes.ceiling(prefix - k);
                    if (candidate != null) {
                        best = Math.max(best, prefix - candidate);
                    }
                    prefixes.add(prefix);
                }
            }
        }
        return best;
    }
}
