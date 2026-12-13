package com.saurabhjaju.leetcode.graphs;

/**
 * LeetCode 127. Word Ladder (Hard) - Graphs
 * Problem: https://leetcode.com/problems/word-ladder/
 *
 * Approach (original explanation):
 * Treat each word as a node and each one-letter change as an edge, then
 * breadth-first search from the start word. Grouping dictionary words by
 * wildcard patterns (one position blanked out) finds neighbours without
 * comparing every pair of words.
 *
 * Time: O(n * L^2)
 * Space: O(n * L)
 */
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class P0127WordLadder {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> words = new HashSet<>(wordList);
        if (!words.contains(endWord)) {
            return 0;
        }
        Map<String, List<String>> patterns = new HashMap<>();
        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                String pattern = word.substring(0, i) + "*" + word.substring(i + 1);
                patterns.computeIfAbsent(pattern, k -> new ArrayList<>()).add(word);
            }
        }
        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        queue.offer(beginWord);
        visited.add(beginWord);
        int length = 1;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String word = queue.poll();
                if (word.equals(endWord)) {
                    return length;
                }
                for (int j = 0; j < word.length(); j++) {
                    String pattern = word.substring(0, j) + "*" + word.substring(j + 1);
                    for (String next : patterns.getOrDefault(pattern, List.of())) {
                        if (visited.add(next)) {
                            queue.offer(next);
                        }
                    }
                }
            }
            length++;
        }
        return 0;
    }
}
