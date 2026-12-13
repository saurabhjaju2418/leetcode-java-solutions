package com.saurabhjaju.leetcode.arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 336. Palindrome Pairs (Hard) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/palindrome-pairs/
 *
 * Approach (original explanation):
 * Index every word. For each word and each split point, if one side
 * is a palindrome then the reversed other side is the partner needed
 * on the matching end. Look those partners up in the index instead of
 * comparing all pairs.
 *
 * Time: O(n * k^2)
 * Space: O(n * k)
 */
public class P0336PalindromePairs {

    public List<List<Integer>> palindromePairs(String[] words) {
        Map<String, Integer> index = new HashMap<>();
        for (int i = 0; i < words.length; i++) {
            index.put(words[i], i);
        }
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            for (int cut = 0; cut <= word.length(); cut++) {
                String left = word.substring(0, cut);
                String right = word.substring(cut);
                if (isPalindrome(left)) {
                    Integer partner = index.get(reverse(right));
                    if (partner != null && partner != i) {
                        result.add(List.of(partner, i));
                    }
                }
                if (cut < word.length() && isPalindrome(right)) {
                    Integer partner = index.get(reverse(left));
                    if (partner != null && partner != i) {
                        result.add(List.of(i, partner));
                    }
                }
            }
        }
        return result;
    }

    private boolean isPalindrome(String s) {
        int lo = 0;
        int hi = s.length() - 1;
        while (lo < hi) {
            if (s.charAt(lo++) != s.charAt(hi--)) {
                return false;
            }
        }
        return true;
    }

    private String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }
}
