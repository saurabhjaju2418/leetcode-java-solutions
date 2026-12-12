package com.saurabhjaju.leetcode.slidingwindow;

/**
 * LeetCode 424. Longest Repeating Character Replacement (Medium) - Sliding Window
 * Problem: https://leetcode.com/problems/longest-repeating-character-replacement/
 *
 * Approach (original explanation):
 * Maintain a window and the count of its most frequent letter. The window is feasible when
 * the non-majority characters fit within the replacement budget; if not, slide the left
 * edge forward until it is feasible again.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0424LongestRepeatingCharacterReplacement {
    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int left = 0;
        int maxFreq = 0;
        int best = 0;
        for (int right = 0; right < s.length(); right++) {
            maxFreq = Math.max(maxFreq, ++count[s.charAt(right) - 'A']);
            while ((right - left + 1) - maxFreq > k) {
                count[s.charAt(left) - 'A']--;
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
