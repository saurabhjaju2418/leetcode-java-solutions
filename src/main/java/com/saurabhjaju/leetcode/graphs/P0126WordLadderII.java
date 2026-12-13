package com.saurabhjaju.leetcode.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * LeetCode 126. Word Ladder II (Hard) - Graphs
 * Problem: https://leetcode.com/problems/word-ladder-ii/
 *
 * Approach (original explanation):
 * Breadth-first search from the start word records, for every reached word, which
 * words on the previous level can precede it, stopping once the target level is
 * found. A depth-first walk back through those parents then enumerates exactly
 * the shortest ladders.
 *
 * Time: O(n * L^2)
 * Space: O(n * L)
 */
public class P0126WordLadderII {
    public List<List<String>> findLadders(String beginWord, String endWord,
                                          List<String> wordList) {
        List<List<String>> result = new ArrayList<>();
        Set<String> dictionary = new HashSet<>(wordList);
        if (!dictionary.contains(endWord)) {
            return result;
        }
        Map<String, List<String>> parents = new HashMap<>();
        Map<String, Integer> distance = new HashMap<>();
        Queue<String> queue = new ArrayDeque<>();
        queue.offer(beginWord);
        distance.put(beginWord, 0);
        boolean found = false;
        while (!queue.isEmpty() && !found) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String word = queue.poll();
                int nextDistance = distance.get(word) + 1;
                for (String next : neighbours(word, dictionary)) {
                    if (next.equals(endWord)) {
                        found = true;
                    }
                    if (!distance.containsKey(next)) {
                        distance.put(next, nextDistance);
                        queue.offer(next);
                        parents.computeIfAbsent(next, k -> new ArrayList<>()).add(word);
                    } else if (distance.get(next) == nextDistance) {
                        parents.computeIfAbsent(next, k -> new ArrayList<>()).add(word);
                    }
                }
            }
        }
        if (found) {
            List<String> path = new ArrayList<>(List.of(endWord));
            buildPaths(endWord, beginWord, parents, path, result);
        }
        return result;
    }

    private List<String> neighbours(String word, Set<String> dictionary) {
        List<String> result = new ArrayList<>();
        char[] chars = word.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            char original = chars[i];
            for (char c = 'a'; c <= 'z'; c++) {
                if (c == original) {
                    continue;
                }
                chars[i] = c;
                String candidate = new String(chars);
                if (dictionary.contains(candidate)) {
                    result.add(candidate);
                }
            }
            chars[i] = original;
        }
        return result;
    }

    private void buildPaths(String word, String beginWord,
                            Map<String, List<String>> parents,
                            List<String> path, List<List<String>> result) {
        if (word.equals(beginWord)) {
            List<String> ladder = new ArrayList<>(path);
            Collections.reverse(ladder);
            result.add(ladder);
            return;
        }
        for (String parent : parents.getOrDefault(word, List.of())) {
            path.add(parent);
            buildPaths(parent, beginWord, parents, path, result);
            path.remove(path.size() - 1);
        }
    }
}
