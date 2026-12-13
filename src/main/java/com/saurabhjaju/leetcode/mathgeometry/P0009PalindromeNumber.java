package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 9. Palindrome Number (Easy) - Math & Geometry
 * Problem: https://leetcode.com/problems/palindrome-number/
 *
 * Approach (original explanation):
 * Reverse only the second half of the digits and compare it with the first
 * half, which avoids overflow and extra storage. Negatives and numbers ending
 * in zero (other than zero itself) can never read the same both ways.
 *
 * Time: O(d)
 * Space: O(1)
 */
public class P0009PalindromeNumber {
    public boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }
        int reversedHalf = 0;
        while (x > reversedHalf) {
            reversedHalf = reversedHalf * 10 + x % 10;
            x /= 10;
        }
        return x == reversedHalf || x == reversedHalf / 10;
    }
}
