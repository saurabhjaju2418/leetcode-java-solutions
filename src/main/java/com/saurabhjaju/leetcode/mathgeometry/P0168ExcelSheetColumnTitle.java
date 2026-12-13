package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 168. Excel Sheet Column Title (Easy) - Math & Geometry
 * Problem: https://leetcode.com/problems/excel-sheet-column-title/
 *
 * Approach (original explanation):
 * Spreadsheet titles are base 26 with no zero digit, so subtract one before
 * each remainder step; that shifts A..Z onto 0..25 cleanly. Collect letters
 * least-significant first, then reverse.
 *
 * Time: O(log26 n)
 * Space: O(log26 n)
 */
public class P0168ExcelSheetColumnTitle {
    public String convertToTitle(int columnNumber) {
        StringBuilder sb = new StringBuilder();
        int n = columnNumber;
        while (n > 0) {
            n--;
            sb.append((char) ('A' + n % 26));
            n /= 26;
        }
        return sb.reverse().toString();
    }
}
