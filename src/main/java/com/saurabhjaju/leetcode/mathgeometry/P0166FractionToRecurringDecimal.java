package com.saurabhjaju.leetcode.mathgeometry;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 166. Fraction to Recurring Decimal (Medium) - Math & Geometry
 * Problem: https://leetcode.com/problems/fraction-to-recurring-decimal/
 *
 * Approach (original explanation):
 * Do long division, remembering the output position where each remainder
 * first appeared. A repeated remainder means the digits since that position
 * repeat forever, so wrap them in parentheses. Long arithmetic avoids
 * overflow on the most negative int.
 *
 * Time: O(denominator)
 * Space: O(denominator)
 */
public class P0166FractionToRecurringDecimal {
    public String fractionToDecimal(int numerator, int denominator) {
        if (numerator == 0) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        if ((numerator < 0) != (denominator < 0)) {
            sb.append('-');
        }
        long num = Math.abs((long) numerator);
        long den = Math.abs((long) denominator);
        sb.append(num / den);
        long remainder = num % den;
        if (remainder == 0) {
            return sb.toString();
        }
        sb.append('.');
        Map<Long, Integer> seenAt = new HashMap<>();
        while (remainder != 0) {
            if (seenAt.containsKey(remainder)) {
                sb.insert(seenAt.get(remainder).intValue(), '(');
                sb.append(')');
                break;
            }
            seenAt.put(remainder, sb.length());
            remainder *= 10;
            sb.append(remainder / den);
            remainder %= den;
        }
        return sb.toString();
    }
}
