package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 242. Valid Anagram (Easy) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/valid-anagram/
 *
 * Approach (original explanation):
 * Equal-length strings are anagrams exactly when every letter occurs the same number of
 * times in both. Count letters up for the first string and down for the second in a fixed
 * 26-slot table, then require every slot to return to zero.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0242ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }
        return true;
    }
}
