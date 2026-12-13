package com.saurabhjaju.leetcode.slidingwindow;

/**
 * LeetCode 30. Substring with Concatenation of All Words (Hard) - Sliding Window
 * Problem: https://leetcode.com/problems/substring-with-concatenation-of-all-words/
 *
 * Approach (original explanation):
 * Try each starting offset within one word length, then slide a
 * window one whole word at a time. Keep counts of words currently
 * in the window; when a word is overused, drop words from the left
 * until it fits again. A window holding every required word marks
 * a valid starting index.
 *
 * Time: O(n * w)
 * Space: O(k)
 */
public class P0030SubstringWithConcatenationOfAllWords {
    public java.util.List<Integer> findSubstring(String s, String[] words) {
        java.util.List<Integer> answer = new java.util.ArrayList<>();
        if (words.length == 0) {
            return answer;
        }
        int w = words[0].length();
        int total = w * words.length;
        if (s.length() < total) {
            return answer;
        }
        java.util.Map<String, Integer> need = new java.util.HashMap<>();
        for (String word : words) {
            need.merge(word, 1, Integer::sum);
        }
        for (int offset = 0; offset < w; offset++) {
            java.util.Map<String, Integer> have = new java.util.HashMap<>();
            int count = 0;
            int left = offset;
            for (int right = offset; right + w <= s.length(); right += w) {
                String word = s.substring(right, right + w);
                if (!need.containsKey(word)) {
                    have.clear();
                    count = 0;
                    left = right + w;
                    continue;
                }
                have.merge(word, 1, Integer::sum);
                count++;
                while (have.get(word) > need.get(word)) {
                    String drop = s.substring(left, left + w);
                    have.merge(drop, -1, Integer::sum);
                    count--;
                    left += w;
                }
                if (count == words.length) {
                    answer.add(left);
                }
            }
        }
        return answer;
    }
}
