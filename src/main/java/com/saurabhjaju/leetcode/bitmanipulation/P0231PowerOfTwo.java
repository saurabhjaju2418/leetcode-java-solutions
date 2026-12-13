package com.saurabhjaju.leetcode.bitmanipulation;

/**
 * LeetCode 231. Power of Two (Easy) - Bit Manipulation
 * Problem: https://leetcode.com/problems/power-of-two/
 *
 * Approach (original explanation):
 * A positive power of two has exactly one set bit, so clearing the lowest\n * set bit with n & (n - 1) leaves zero only for those numbers.
 *
 * Time: O(1)
 * Space: O(1)
 */
public class P0231PowerOfTwo {
    public boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }
}
