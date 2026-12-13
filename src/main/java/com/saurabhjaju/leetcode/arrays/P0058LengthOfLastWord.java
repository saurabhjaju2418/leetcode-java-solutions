package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 58. Length of Last Word (Easy) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/length-of-last-word/
 *
 * Approach (original explanation):
 * Skip trailing spaces from the end, then count letters until the next
 * space or the start of the string.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0058LengthOfLastWord {
    public int lengthOfLastWord(String s) {
        int i = s.length() - 1;
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }
        int len = 0;
        while (i >= 0 && s.charAt(i) != ' ') {
            len++;
            i--;
        }
        return len;
    }
}
