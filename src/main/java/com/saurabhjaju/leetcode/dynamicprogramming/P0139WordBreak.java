package com.saurabhjaju.leetcode.dynamicprogramming;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * LeetCode 139. Word Break (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/word-break/
 *
 * Approach (original explanation):
 * Mark every prefix length that can be segmented; a prefix is reachable when some earlier
 * reachable cut is followed by a dictionary word. Checking cuts against a hash set keeps
 * each lookup cheap.
 *
 * Time: O(n^2)
 * Space: O(n)
 */
public class P0139WordBreak {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> words = new HashSet<>(wordDict);
        boolean[] reachable = new boolean[s.length() + 1];
        reachable[0] = true;
        for (int end = 1; end <= s.length(); end++) {
            for (int start = 0; start < end; start++) {
                if (reachable[start] && words.contains(s.substring(start, end))) {
                    reachable[end] = true;
                    break;
                }
            }
        }
        return reachable[s.length()];
    }
}
