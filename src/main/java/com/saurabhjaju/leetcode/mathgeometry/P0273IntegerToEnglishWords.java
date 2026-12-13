package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 273. Integer to English Words (Hard) - Math & Geometry
 * Problem: https://leetcode.com/problems/integer-to-english-words/
 *
 * Approach (original explanation):
 * Split the number into groups of three digits. Each group is spoken
 * with the same under-a-thousand routine (hundreds, tens, ones, with
 * the teens as special words) followed by its scale word - Thousand,
 * Million, or Billion - and empty groups are skipped entirely.
 *
 * Time: O(1)
 * Space: O(1)
 */
public class P0273IntegerToEnglishWords {
    private static final String[] ONES = {
        "", "One", "Two", "Three", "Four", "Five", "Six", "Seven",
        "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen",
        "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen",
        "Nineteen"};
    private static final String[] TENS = {
        "", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty",
        "Seventy", "Eighty", "Ninety"};
    private static final String[] SCALES = {
        "", "Thousand", "Million", "Billion"};

    public String numberToWords(int num) {
        if (num == 0) {
            return "Zero";
        }
        StringBuilder out = new StringBuilder();
        int scale = 0;
        while (num > 0) {
            int group = num % 1000;
            if (group != 0) {
                StringBuilder part = new StringBuilder(underThousand(group));
                if (!SCALES[scale].isEmpty()) {
                    part.append(' ').append(SCALES[scale]);
                }
                if (out.length() > 0) {
                    part.append(' ');
                }
                out.insert(0, part);
            }
            num /= 1000;
            scale++;
        }
        return out.toString();
    }

    private String underThousand(int n) {
        StringBuilder sb = new StringBuilder();
        if (n >= 100) {
            sb.append(ONES[n / 100]).append(" Hundred");
            n %= 100;
            if (n > 0) {
                sb.append(' ');
            }
        }
        if (n >= 20) {
            sb.append(TENS[n / 10]);
            if (n % 10 > 0) {
                sb.append(' ').append(ONES[n % 10]);
            }
        } else if (n > 0) {
            sb.append(ONES[n]);
        }
        return sb.toString();
    }
}
