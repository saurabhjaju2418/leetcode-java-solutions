package com.saurabhjaju.leetcode.slidingwindow;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 76. Minimum Window Substring (Hard) - Sliding Window
 * Problem: https://leetcode.com/problems/minimum-window-substring/
 *
 * Approach (original explanation):
 * Expand the right edge until the window contains every required character with enough
 * multiplicity, tracking how many distinct requirements are satisfied. Then shrink from
 * the left as far as possible while still satisfied, recording the smallest valid window
 * seen.
 *
 * Time: O(n + m)
 * Space: O(alphabet)
 */
public class P0076MinimumWindowSubstring {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) {
            return "";
        }
        Map<Character, Integer> need = new HashMap<>();
        for (char c : t.toCharArray()) {
            need.merge(c, 1, Integer::sum);
        }
        Map<Character, Integer> window = new HashMap<>();
        int required = need.size();
        int formed = 0;
        int left = 0;
        int bestLen = Integer.MAX_VALUE;
        int bestLeft = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            window.merge(c, 1, Integer::sum);
            Integer needCount = need.get(c);
            if (needCount != null && window.get(c).equals(needCount)) {
                formed++;
            }
            while (formed == required) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestLeft = left;
                }
                char out = s.charAt(left);
                Integer outNeed = need.get(out);
                if (outNeed != null && window.get(out).equals(outNeed)) {
                    formed--;
                }
                window.merge(out, -1, Integer::sum);
                left++;
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestLeft, bestLeft + bestLen);
    }
}
