package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 171. Excel Sheet Column Number (Easy) - Math & Geometry
 * Problem: https://leetcode.com/problems/excel-sheet-column-number/
 *
 * Approach (original explanation):
 * Read the title left to right like any positional number system: multiply
 * the running value by 26 and add the letter value A=1 .. Z=26.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0171ExcelSheetColumnNumber {
    public int titleToNumber(String columnTitle) {
        int result = 0;
        for (int i = 0; i < columnTitle.length(); i++) {
            result = result * 26 + (columnTitle.charAt(i) - 'A' + 1);
        }
        return result;
    }
}
