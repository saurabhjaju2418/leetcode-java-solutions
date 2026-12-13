package com.saurabhjaju.leetcode.twopointers;

/**
 * LeetCode 344. Reverse String (Easy) - Two Pointers
 * Problem: https://leetcode.com/problems/reverse-string/
 *
 * Approach (original explanation):
 * Walk one pointer in from each end, swapping the characters they
 * point at, until the pointers meet in the middle.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0344ReverseString {
    public void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;
        while (left < right) {
            char tmp = s[left];
            s[left++] = s[right];
            s[right--] = tmp;
        }
    }
}
