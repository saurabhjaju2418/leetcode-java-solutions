package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 12. Integer to Roman (Medium) - Math & Geometry
 * Problem: https://leetcode.com/problems/integer-to-roman/
 *
 * Approach (original explanation):
 * Walk a table of values from largest to smallest, including the six
 * subtractive pairs, appending each symbol as many times as it fits in what
 * remains of the number.
 *
 * Time: O(1)
 * Space: O(1)
 */
public class P0012IntegerToRoman {
    public String intToRoman(int num) {
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL",
                "X", "IX", "V", "IV", "I"};
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            while (num >= values[i]) {
                out.append(symbols[i]);
                num -= values[i];
            }
        }
        return out.toString();
    }
}
