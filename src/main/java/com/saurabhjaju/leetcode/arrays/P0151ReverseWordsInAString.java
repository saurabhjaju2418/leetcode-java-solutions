package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 151. Reverse Words in a String (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/reverse-words-in-a-string/
 *
 * Approach (original explanation):
 * Scan from the end, carving out each run of non-space characters and
 * appending the words in that reverse order with single spaces between.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0151ReverseWordsInAString {
    public String reverseWords(String s) {
        StringBuilder out = new StringBuilder();
        int i = s.length() - 1;
        while (i >= 0) {
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }
            if (i < 0) {
                break;
            }
            int end = i;
            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(s, i + 1, end + 1);
        }
        return out.toString();
    }
}
