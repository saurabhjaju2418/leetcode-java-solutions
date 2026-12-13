package com.saurabhjaju.leetcode.slidingwindow;

/**
 * LeetCode 567. Permutation in String (Medium) - Sliding Window
 * Problem: https://leetcode.com/problems/permutation-in-string/
 *
 * Approach (original explanation):
 * Keep letter counts for the pattern and for a same-length window sliding over
 * the text. A running tally of how many of the 26 counts currently agree lets
 * each slide update the answer in constant time instead of comparing arrays.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0567PermutationInString {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }
        int[] need = new int[26];
        int[] window = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            need[s1.charAt(i) - 'a']++;
            window[s2.charAt(i) - 'a']++;
        }
        int matches = 0;
        for (int c = 0; c < 26; c++) {
            if (need[c] == window[c]) {
                matches++;
            }
        }
        for (int right = s1.length(); right < s2.length(); right++) {
            if (matches == 26) {
                return true;
            }
            int add = s2.charAt(right) - 'a';
            int remove = s2.charAt(right - s1.length()) - 'a';
            if (window[add] == need[add]) {
                matches--;
            }
            window[add]++;
            if (window[add] == need[add]) {
                matches++;
            }
            if (window[remove] == need[remove]) {
                matches--;
            }
            window[remove]--;
            if (window[remove] == need[remove]) {
                matches++;
            }
        }
        return matches == 26;
    }
}
