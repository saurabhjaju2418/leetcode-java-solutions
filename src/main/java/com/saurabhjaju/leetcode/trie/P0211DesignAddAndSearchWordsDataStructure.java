package com.saurabhjaju.leetcode.trie;

/**
 * LeetCode 211. Design Add and Search Words Data Structure (Medium) - Trie
 * Problem: https://leetcode.com/problems/design-add-and-search-words-data-structure/
 *
 * Approach (original explanation):
 * Words live in a trie; a plain letter follows one link, while a dot branches into every
 * existing child. The search succeeds when some branch consumes the whole pattern and
 * lands on a word ending.
 *
 * Time: O(L) add, O(26^dots) search worst case
 * Space: O(total characters)
 */
public class P0211DesignAddAndSearchWordsDataStructure {
    private static class TrieNode {
        private final TrieNode[] children = new TrieNode[26];
        private boolean endOfWord;
    }

    private final TrieNode root = new TrieNode();

    public P0211DesignAddAndSearchWordsDataStructure() {
    }

    public void addWord(String word) {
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
        return searchFrom(root, word, 0);
    }

    private boolean searchFrom(TrieNode node, String word, int index) {
        if (index == word.length()) {
            return node.endOfWord;
        }
        char ch = word.charAt(index);
        if (ch == '.') {
            for (TrieNode child : node.children) {
                if (child != null && searchFrom(child, word, index + 1)) {
                    return true;
                }
            }
            return false;
        }
        TrieNode next = node.children[ch - 'a'];
        return next != null && searchFrom(next, word, index + 1);
    }
}
