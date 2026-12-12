package com.saurabhjaju.leetcode.backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 131. Palindrome Partitioning (Medium) - Backtracking
 * Problem: https://leetcode.com/problems/palindrome-partitioning/
 *
 * Approach (original explanation):
 * Choose the next cut only where the slice up to it reads the same both ways, then recurse
 * on the remainder. Reaching the end of the string means the collected slices form a valid
 * partition.
 *
 * Time: O(n * 2^n)
 * Space: O(n)
 */
public class P0131PalindromePartitioning {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        search(s, 0, new ArrayList<>(), result);
        return result;
    }

    private void search(String s, int start, List<String> current,
                        List<List<String>> result) {
        if (start == s.length()) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int end = start + 1; end <= s.length(); end++) {
            if (isPalindrome(s, start, end - 1)) {
                current.add(s.substring(start, end));
                search(s, end, current, result);
                current.remove(current.size() - 1);
            }
        }
    }

    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) {
                return false;
            }
        }
        return true;
    }
}
