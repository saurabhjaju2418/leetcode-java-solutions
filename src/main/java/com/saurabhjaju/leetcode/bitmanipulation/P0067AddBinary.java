package com.saurabhjaju.leetcode.bitmanipulation;

/**
 * LeetCode 67. Add Binary (Easy) - Bit Manipulation
 * Problem: https://leetcode.com/problems/add-binary/
 *
 * Approach (original explanation):
 * Add the two strings column by column from the right, carrying one whenever a
 * column sums to two or more, exactly like pencil-and-paper binary addition.
 * The collected bits are reversed at the end.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0067AddBinary {
    public String addBinary(String a, String b) {
        StringBuilder out = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) {
                sum += a.charAt(i--) - '0';
            }
            if (j >= 0) {
                sum += b.charAt(j--) - '0';
            }
            out.append((char) ('0' + (sum % 2)));
            carry = sum / 2;
        }
        return out.reverse().toString();
    }
}
