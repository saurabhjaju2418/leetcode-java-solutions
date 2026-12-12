package com.saurabhjaju.leetcode.bitmanipulation;

/**
 * LeetCode 338. Counting Bits (Easy) - Bit Manipulation
 * Problem: https://leetcode.com/problems/counting-bits/
 *
 * Approach (original explanation):
 * Dropping the lowest bit of i gives a smaller number whose count is already known; the
 * dropped bit adds one only when it was set. That recurrence fills the whole table in one
 * pass.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0338CountingBits {
    public int[] countBits(int n) {
        int[] ans = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            ans[i] = ans[i >> 1] + (i & 1);
        }
        return ans;
    }
}
