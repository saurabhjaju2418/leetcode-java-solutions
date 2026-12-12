package com.saurabhjaju.leetcode.backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 17. Letter Combinations of a Phone Number (Medium) - Backtracking
 * Problem: https://leetcode.com/problems/letter-combinations-of-a-phone-number/
 *
 * Approach (original explanation):
 * Each digit contributes a small set of letters; a depth-first walk picks one letter per
 * digit and records the string once every digit is covered. Empty input correctly yields
 * no combinations.
 *
 * Time: O(4^n)
 * Space: O(n)
 */
public class P0017LetterCombinationsOfAPhoneNumber {
    private static final String[] KEYS = {
        "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (!digits.isEmpty()) {
            build(digits, 0, new StringBuilder(), result);
        }
        return result;
    }

    private void build(String digits, int index, StringBuilder current,
                       List<String> result) {
        if (index == digits.length()) {
            result.add(current.toString());
            return;
        }
        for (char letter : KEYS[digits.charAt(index) - '0'].toCharArray()) {
            current.append(letter);
            build(digits, index + 1, current, result);
            current.deleteCharAt(current.length() - 1);
        }
    }
}
