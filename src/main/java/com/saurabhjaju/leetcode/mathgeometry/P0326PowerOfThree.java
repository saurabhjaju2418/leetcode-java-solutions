package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 326. Power of Three (Easy) - Math & Geometry
 * Problem: https://leetcode.com/problems/power-of-three/
 *
 * Approach (original explanation):
 * Keep dividing by three while the value stays divisible. A power of
 * three reduces exactly to one; anything else gets stuck above one
 * or is not positive to begin with.
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0326PowerOfThree {

    public boolean isPowerOfThree(int n) {
        if (n <= 0) {
            return false;
        }
        while (n % 3 == 0) {
            n /= 3;
        }
        return n == 1;
    }
}
