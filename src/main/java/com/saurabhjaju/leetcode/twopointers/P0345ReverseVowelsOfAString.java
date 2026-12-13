package com.saurabhjaju.leetcode.twopointers;

/**
 * LeetCode 345. Reverse Vowels of a String (Easy) - Two Pointers
 * Problem: https://leetcode.com/problems/reverse-vowels-of-a-string/
 *
 * Approach (original explanation):
 * Two pointers scan inward, each skipping consonants; when both rest
 * on vowels, swap them and keep moving. Consonants never move.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0345ReverseVowelsOfAString {
    public String reverseVowels(String s) {
        char[] chars = s.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        while (left < right) {
            while (left < right && !isVowel(chars[left])) {
                left++;
            }
            while (left < right && !isVowel(chars[right])) {
                right--;
            }
            char tmp = chars[left];
            chars[left++] = chars[right];
            chars[right--] = tmp;
        }
        return new String(chars);
    }

    private boolean isVowel(char c) {
        return "aeiouAEIOU".indexOf(c) >= 0;
    }
}
