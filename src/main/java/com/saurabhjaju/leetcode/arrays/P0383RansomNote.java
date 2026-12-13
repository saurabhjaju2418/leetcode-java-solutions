package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 383. Ransom Note (Easy) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/ransom-note/
 *
 * Approach (original explanation):
 * Count how many of each lowercase letter the magazine offers, then
 * spend those counts on the note. Running out of any letter means
 * the note cannot be built.
 *
 * Time: O(n + m)
 * Space: O(1)
 */
public class P0383RansomNote {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] counts = new int[26];
        for (char ch : magazine.toCharArray()) {
            counts[ch - 'a']++;
        }
        for (char ch : ransomNote.toCharArray()) {
            if (--counts[ch - 'a'] < 0) {
                return false;
            }
        }
        return true;
    }
}
