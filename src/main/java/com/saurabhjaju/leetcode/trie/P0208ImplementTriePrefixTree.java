package com.saurabhjaju.leetcode.trie;

/**
 * LeetCode 208. Implement Trie (Prefix Tree) (Medium) - Trie
 * Problem: https://leetcode.com/problems/implement-trie-prefix-tree/
 *
 * Approach (original explanation):
 * Each node holds links for the twenty-six lowercase letters plus a flag marking word
 * endings. Inserting, searching, and prefix checks all walk one node per character,
 * sharing storage across common prefixes.
 *
 * Time: O(L) per operation
 * Space: O(total characters)
 */
public class P0208ImplementTriePrefixTree {
    private static class TrieNode {
        private final TrieNode[] children = new TrieNode[26];
        private boolean endOfWord;
    }

    private final TrieNode root = new TrieNode();

    public P0208ImplementTriePrefixTree() {
    }

    public void insert(String word) {
        TrieNode node = root;
        for (char ch : word.toCharArray()) {
            int i = ch - 'a';
            if (node.children[i] == null) {
                node.children[i] = new TrieNode();
            }
            node = node.children[i];
        }
        node.endOfWord = true;
    }

    public boolean search(String word) {
        TrieNode node = walk(word);
        return node != null && node.endOfWord;
    }

    public boolean startsWith(String prefix) {
        return walk(prefix) != null;
    }

    private TrieNode walk(String text) {
        TrieNode node = root;
        for (char ch : text.toCharArray()) {
            node = node.children[ch - 'a'];
            if (node == null) {
                return null;
            }
        }
        return node;
    }
}
