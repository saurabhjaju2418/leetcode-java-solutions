package com.saurabhjaju.leetcode.slidingwindow;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 3. Longest Substring Without Repeating Characters (Medium) - Sliding Window
 * Problem: https://leetcode.com/problems/longest-substring-without-repeating-characters/
 *
 * Approach (original explanation):
 * Grow a window from the left edge to the right, remembering the last position of each
 * character. When a character repeats inside the window, jump the left edge just past its
 * previous occurrence so the window is repeat-free again.
 *
 * Time: O(n)
 * Space: O(min(n, alphabet))
 */
public class P0003LongestSubstringWithoutRepeatingCharacters {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0;
        int best = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            Integer prev = lastSeen.get(c);
            if (prev != null && prev >= left) {
                left = prev + 1;
            }
            lastSeen.put(c, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
