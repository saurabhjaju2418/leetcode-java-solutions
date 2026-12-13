package com.saurabhjaju.leetcode.backtracking;

/**
 * LeetCode 306. Additive Number (Medium) - Backtracking
 * Problem: https://leetcode.com/problems/additive-number/
 *
 * Approach (original explanation):
 * Try every split for the first two numbers (rejecting multi-digit
 * numbers with a leading zero), then walk forward checking that
 * each next chunk equals the sum of the previous two.
 *
 * Time: O(n^3)
 * Space: O(n)
 */
public class P0306AdditiveNumber {

    public boolean isAdditiveNumber(String num) {
        int n = num.length();
        for (int i = 1; i <= n / 2; i++) {
            if (i > 1 && num.charAt(0) == '0') {
                break;
            }
            long first = Long.parseLong(num.substring(0, i));
            for (int j = i + 1; j < n; j++) {
                if (j - i > 1 && num.charAt(i) == '0') {
                    break;
                }
                long second = Long.parseLong(num.substring(i, j));
                if (check(num, j, first, second)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean check(String num, int pos, long a, long b) {
        if (pos == num.length()) {
            return false;
        }
        while (pos < num.length()) {
            long sum = a + b;
            String text = Long.toString(sum);
            if (!num.startsWith(text, pos)) {
                return false;
            }
            pos += text.length();
            a = b;
            b = sum;
        }
        return true;
    }
}
