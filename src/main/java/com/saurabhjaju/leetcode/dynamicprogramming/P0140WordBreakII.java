package com.saurabhjaju.leetcode.dynamicprogramming;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode 140. Word Break II (Hard) - Dynamic Programming
 * Problem: https://leetcode.com/problems/word-break-ii/
 *
 * Approach (original explanation):
 * Solve from a starting index and memoise the list of completions for that
 * suffix. Every dictionary word matching at the start is combined with each
 * completion of the rest, so shared suffixes are built only once.
 *
 * Time: O(n^2 + output)
 * Space: O(n^2 + output)
 */
public class P0140WordBreakII {
    public List<String> wordBreak(String s, List<String> wordDict) {
        Set<String> words = new HashSet<>(wordDict);
        int maxLen = 0;
        for (String w : words) {
            maxLen = Math.max(maxLen, w.length());
        }
        return solve(s, 0, words, maxLen, new HashMap<>());
    }

    private List<String> solve(String s, int start, Set<String> words, int maxLen,
                               Map<Integer, List<String>> memo) {
        if (memo.containsKey(start)) {
            return memo.get(start);
        }
        List<String> result = new ArrayList<>();
        if (start == s.length()) {
            result.add("");
            memo.put(start, result);
            return result;
        }
        for (int end = start + 1; end <= Math.min(s.length(), start + maxLen); end++) {
            String word = s.substring(start, end);
            if (!words.contains(word)) {
                continue;
            }
            for (String rest : solve(s, end, words, maxLen, memo)) {
                result.add(rest.isEmpty() ? word : word + " " + rest);
            }
        }
        memo.put(start, result);
        return result;
    }
}
