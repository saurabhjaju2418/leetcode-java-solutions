package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 43. Multiply Strings (Medium) - Math & Geometry
 * Problem: https://leetcode.com/problems/multiply-strings/
 *
 * Approach (original explanation):
 * Grade-school multiplication into a digit array: each pair of digits
 * contributes to one position, with the carry pushed one place left.
 * Leading zeroes are skipped when building the answer.
 *
 * Time: O(m * n)
 * Space: O(m + n)
 */
public class P0043MultiplyStrings {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }
        int m = num1.length();
        int n = num2.length();
        int[] digits = new int[m + n];
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                int product = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
                int sum = product + digits[i + j + 1];
                digits[i + j + 1] = sum % 10;
                digits[i + j] += sum / 10;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int d : digits) {
            if (sb.length() == 0 && d == 0) {
                continue;
            }
            sb.append(d);
        }
        return sb.length() == 0 ? "0" : sb.toString();
    }
}
