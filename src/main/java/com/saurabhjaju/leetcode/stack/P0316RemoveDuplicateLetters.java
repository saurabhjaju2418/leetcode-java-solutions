package com.saurabhjaju.leetcode.stack;

/**
 * LeetCode 316. Remove Duplicate Letters (Medium) - Stack
 * Problem: https://leetcode.com/problems/remove-duplicate-letters/
 *
 * Approach (original explanation):
 * Greedy monotonic stack: pop a larger previous letter only when
 * it still occurs later, and never push a letter already kept.
 * This yields the smallest lexicographic result with each letter once.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0316RemoveDuplicateLetters {

    public String removeDuplicateLetters(String s) {
        int[] remaining = new int[26];
        for (char c : s.toCharArray()) {
            remaining[c - 'a']++;
        }
        boolean[] kept = new boolean[26];
        StringBuilder stack = new StringBuilder();
        for (char c : s.toCharArray()) {
            remaining[c - 'a']--;
            if (kept[c - 'a']) {
                continue;
            }
            while (!stack.isEmpty()) {
                char top = stack.charAt(stack.length() - 1);
                if (top < c || remaining[top - 'a'] == 0) {
                    break;
                }
                stack.deleteCharAt(stack.length() - 1);
                kept[top - 'a'] = false;
            }
            stack.append(c);
            kept[c - 'a'] = true;
        }
        return stack.toString();
    }
}
