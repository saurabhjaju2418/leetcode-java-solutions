package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 13. Roman to Integer (Easy) - Math & Geometry
 * Problem: https://leetcode.com/problems/roman-to-integer/
 *
 * Approach (original explanation):
 * Read the symbols left to right; a symbol worth less than the one after it
 * is being subtracted, everything else is added.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0013RomanToInteger {
    public int romanToInt(String s) {
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            int cur = value(s.charAt(i));
            int next = i + 1 < s.length() ? value(s.charAt(i + 1)) : 0;
            total += cur < next ? -cur : cur;
        }
        return total;
    }

    private int value(char c) {
        return switch (c) {
            case 'I' -> 1;
            case 'V' -> 5;
            case 'X' -> 10;
            case 'L' -> 50;
            case 'C' -> 100;
            case 'D' -> 500;
            default -> 1000;
        };
    }
}
