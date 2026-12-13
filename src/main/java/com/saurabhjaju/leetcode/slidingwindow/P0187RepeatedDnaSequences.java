package com.saurabhjaju.leetcode.slidingwindow;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * LeetCode 187. Repeated DNA Sequences (Medium) - Sliding Window
 * Problem: https://leetcode.com/problems/repeated-dna-sequences/
 *
 * Approach (original explanation):
 * Slide a ten-letter window across the string, remembering every window
 * seen. The second time a window appears, add it to the answer set so each
 * repeated sequence is reported once.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0187RepeatedDnaSequences {
    public List<String> findRepeatedDnaSequences(String s) {
        Set<String> seen = new HashSet<>();
        Set<String> repeated = new HashSet<>();
        for (int i = 0; i + 10 <= s.length(); i++) {
            String window = s.substring(i, i + 10);
            if (!seen.add(window)) {
                repeated.add(window);
            }
        }
        return new ArrayList<>(repeated);
    }
}
