package com.saurabhjaju.leetcode.backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 93. Restore IP Addresses (Medium) - Backtracking
 * Problem: https://leetcode.com/problems/restore-ip-addresses/
 *
 * Approach (original explanation):
 * Choose the four segments one at a time, each one to three digits long. A segment
 * is legal when it has no leading zero (unless it is exactly zero) and its value is
 * at most 255; prune when the remaining digits cannot fill the remaining segments.
 *
 * Time: O(1)
 * Space: O(1)
 */
public class P0093RestoreIpAddresses {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        backtrack(s, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(String s, int start, List<String> segments,
                           List<String> result) {
        if (segments.size() == 4) {
            if (start == s.length()) {
                result.add(String.join(".", segments));
            }
            return;
        }
        int remainingSegments = 4 - segments.size();
        int remainingDigits = s.length() - start;
        if (remainingDigits < remainingSegments
                || remainingDigits > remainingSegments * 3) {
            return;
        }
        for (int length = 1; length <= 3 && start + length <= s.length(); length++) {
            String segment = s.substring(start, start + length);
            if (length > 1 && segment.charAt(0) == '0') {
                break;
            }
            if (Integer.parseInt(segment) > 255) {
                break;
            }
            segments.add(segment);
            backtrack(s, start + length, segments, result);
            segments.remove(segments.size() - 1);
        }
    }
}
