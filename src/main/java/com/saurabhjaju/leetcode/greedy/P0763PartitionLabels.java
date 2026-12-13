package com.saurabhjaju.leetcode.greedy;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 763. Partition Labels (Medium) - Greedy
 * Problem: https://leetcode.com/problems/partition-labels/
 *
 * Approach (original explanation):
 * Record the last occurrence of every letter. Scanning left to right, the
 * current piece must stretch at least to the last occurrence of every
 * letter seen inside it; the moment the scan reaches that furthest point,
 * no letter crosses the boundary, so the piece can be cut there.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0763PartitionLabels {
    public List<Integer> partitionLabels(String s) {
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }
        List<Integer> sizes = new ArrayList<>();
        int start = 0;
        int end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, last[s.charAt(i) - 'a']);
            if (i == end) {
                sizes.add(end - start + 1);
                start = i + 1;
            }
        }
        return sizes;
    }
}
