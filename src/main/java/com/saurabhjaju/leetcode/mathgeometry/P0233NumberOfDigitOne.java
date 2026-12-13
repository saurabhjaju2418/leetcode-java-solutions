package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 233. Number of Digit One (Hard) - Math & Geometry
 * Problem: https://leetcode.com/problems/number-of-digit-one/
 *
 * Approach (original explanation):
 * Count ones one decimal position at a time. For each place value, the\n * higher part gives whole cycles of ones, the current digit decides\n * whether a partial cycle contributes, and the lower part sizes that\n * partial contribution.
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0233NumberOfDigitOne {
    public int countDigitOne(int n) {
        long count = 0;
        for (long place = 1; place <= n; place *= 10) {
            long higher = n / (place * 10);
            long current = (n / place) % 10;
            long lower = n % place;
            count += higher * place;
            if (current == 1) {
                count += lower + 1;
            } else if (current > 1) {
                count += place;
            }
        }
        return (int) count;
    }
}
