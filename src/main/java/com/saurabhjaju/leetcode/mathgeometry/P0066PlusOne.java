package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 66. Plus One (Easy) - Math & Geometry
 * Problem: https://leetcode.com/problems/plus-one/
 *
 * Approach (original explanation):
 * Add one from the least significant digit, walking left while a digit
 * rolls over from 9 to 0. The first digit below 9 simply increments and
 * the job is done; if every digit was 9, the result needs one extra
 * leading 1 followed by zeros.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0066PlusOne {
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }
}
