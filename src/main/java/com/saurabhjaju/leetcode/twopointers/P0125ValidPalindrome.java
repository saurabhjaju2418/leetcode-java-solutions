package com.saurabhjaju.leetcode.twopointers;

/**
 * LeetCode 125. Valid Palindrome (Easy) - Two Pointers
 * Problem: https://leetcode.com/problems/valid-palindrome/
 *
 * Approach (original explanation):
 * Move one pointer from each end toward the middle, skipping characters that are not
 * letters or digits. Compare the remaining characters case-insensitively; any mismatch
 * breaks the palindrome, and meeting in the middle confirms it.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0125ValidPalindrome {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
