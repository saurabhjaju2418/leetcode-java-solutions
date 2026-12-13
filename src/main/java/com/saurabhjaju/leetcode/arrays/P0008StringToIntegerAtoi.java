package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 8. String to Integer (atoi) (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/string-to-integer-atoi/
 *
 * Approach (original explanation):
 * Walk the string once: skip leading spaces, read an optional sign,
 * then accumulate digits, clamping to the 32-bit range as soon as the
 * next digit would overflow. Stop at the first non-digit.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0008StringToIntegerAtoi {
    public int myAtoi(String s) {
        int i = 0;
        int n = s.length();
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }
        int sign = 1;
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            sign = s.charAt(i) == '-' ? -1 : 1;
            i++;
        }
        long value = 0;
        while (i < n && Character.isDigit(s.charAt(i))) {
            value = value * 10 + (s.charAt(i) - '0');
            if (sign * value > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if (sign * value < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
            i++;
        }
        return (int) (sign * value);
    }
}
