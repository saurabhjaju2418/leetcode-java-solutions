package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 290. Word Pattern (Easy) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/word-pattern/
 *
 * Approach (original explanation):
 * Split the sentence into words and require a two-way mapping:
 * each pattern letter always stands for the same word, and no word
 * is claimed by two different letters.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0290WordPattern {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (words.length != pattern.length()) {
            return false;
        }
        java.util.Map<Character, String> byLetter = new java.util.HashMap<>();
        java.util.Map<String, Character> byWord = new java.util.HashMap<>();
        for (int i = 0; i < pattern.length(); i++) {
            char letter = pattern.charAt(i);
            String word = words[i];
            if (byLetter.containsKey(letter) && !byLetter.get(letter).equals(word)) {
                return false;
            }
            if (byWord.containsKey(word) && byWord.get(word) != letter) {
                return false;
            }
            byLetter.put(letter, word);
            byWord.put(word, letter);
        }
        return true;
    }
}
