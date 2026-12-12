package com.saurabhjaju.leetcode.arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 49. Group Anagrams (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/group-anagrams/
 *
 * Approach (original explanation):
 * Anagrams share the same letter-frequency signature, so build a compact count key for
 * each word and bucket words by that key in a hash map. The map values are exactly the
 * groups, with no sorting of individual words needed.
 *
 * Time: O(n * k)
 * Space: O(n * k)
 */
public class P0049GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String word : strs) {
            int[] count = new int[26];
            for (char c : word.toCharArray()) {
                count[c - 'a']++;
            }
            StringBuilder key = new StringBuilder();
            for (int c : count) {
                key.append(c).append('#');
            }
            groups.computeIfAbsent(key.toString(), k -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }
}
