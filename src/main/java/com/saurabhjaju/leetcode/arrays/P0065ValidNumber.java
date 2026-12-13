package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 65. Valid Number (Hard) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/valid-number/
 *
 * Approach (original explanation):
 * Scan once tracking what has been seen: a sign is legal only at the start or right
 * after an exponent marker, a dot only before any exponent, and an exponent only
 * after a digit. The string is valid when a digit was seen and any exponent is
 * followed by at least one digit.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0065ValidNumber {
    public boolean isNumber(String s) {
        boolean seenDigit = false;
        boolean seenDot = false;
        boolean seenExponent = false;
        boolean digitAfterExponent = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                seenDigit = true;
                if (seenExponent) {
                    digitAfterExponent = true;
                }
            } else if (c == '+' || c == '-') {
                if (i > 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') {
                    return false;
                }
            } else if (c == '.') {
                if (seenDot || seenExponent) {
                    return false;
                }
                seenDot = true;
            } else if (c == 'e' || c == 'E') {
                if (!seenDigit || seenExponent) {
                    return false;
                }
                seenExponent = true;
            } else {
                return false;
            }
        }
        return seenDigit && (!seenExponent || digitAfterExponent);
    }
}
