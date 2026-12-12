package com.saurabhjaju.leetcode.trie;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 212. Word Search II (Hard) - Trie
 * Problem: https://leetcode.com/problems/word-search-ii/
 *
 * Approach (original explanation):
 * Load every target word into a trie, then walk the board once, following trie links so
 * paths that cannot complete any word are pruned immediately. Reaching a node that stores
 * a word records it and clears the marker to avoid duplicates.
 *
 * Time: O(m * n * 4^L)
 * Space: O(total characters)
 */
public class P0212WordSearchII {
    private static class TrieNode {
        private final TrieNode[] children = new TrieNode[26];
        private String word;
    }

    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = new TrieNode();
        for (String word : words) {
            TrieNode node = root;
            for (char ch : word.toCharArray()) {
                int i = ch - 'a';
                if (node.children[i] == null) {
                    node.children[i] = new TrieNode();
                }
                node = node.children[i];
            }
            node.word = word;
        }
        List<String> result = new ArrayList<>();
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                walk(board, r, c, root, result);
            }
        }
        return result;
    }

    private void walk(char[][] board, int r, int c, TrieNode node, List<String> result) {
        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length) {
            return;
        }
        char ch = board[r][c];
        if (ch == '#' || node.children[ch - 'a'] == null) {
            return;
        }
        TrieNode next = node.children[ch - 'a'];
        if (next.word != null) {
            result.add(next.word);
            next.word = null;
        }
        board[r][c] = '#';
        walk(board, r + 1, c, next, result);
        walk(board, r - 1, c, next, result);
        walk(board, r, c + 1, next, result);
        walk(board, r, c - 1, next, result);
        board[r][c] = ch;
    }
}
