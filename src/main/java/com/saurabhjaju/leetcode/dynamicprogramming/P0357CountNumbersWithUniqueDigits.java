package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 357. Count Numbers with Unique Digits (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/count-numbers-with-unique-digits/
 *
 * Approach (original explanation):
 * Count by length: one-digit numbers give 10 options including zero.
 * For each extra digit, the first digit has 9 choices and every
 * following position has one fewer unused digit than the last.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0357CountNumbersWithUniqueDigits {
    public int countNumbersWithUniqueDigits(int n) {
        if (n == 0) {
            return 1;
        }
        int total = 10;
        int currentLengthCount = 9;
        int availableDigits = 9;
        for (int length = 2; length <= n && availableDigits > 0; length++) {
            currentLengthCount *= availableDigits;
            availableDigits--;
            total += currentLengthCount;
        }
        return total;
    }
}
