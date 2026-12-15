package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 7. Reverse Integer (Medium) - Math & Geometry
 * Problem: https://leetcode.com/problems/reverse-integer/
 *
 * Approach (original explanation):
 * Peel digits off the right and append them to an int accumulator, which
 * naturally preserves the sign. Before each multiply-add, check against
 * Integer.MAX_VALUE / 10 and Integer.MIN_VALUE / 10 (with the final-digit
 * bounds 7 and -8) so overflow is detected without any 64-bit type.
 * If the reversed value would fall outside the 32-bit range, return zero.
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0007ReverseInteger {
    public int reverse(int x) {
        int result = 0;
        while (x != 0) {
            int digit = x % 10;
            x /= 10;
            if (result > Integer.MAX_VALUE / 10
                    || (result == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }
            if (result < Integer.MIN_VALUE / 10
                    || (result == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }
            result = result * 10 + digit;
        }
        return result;
    }
}
