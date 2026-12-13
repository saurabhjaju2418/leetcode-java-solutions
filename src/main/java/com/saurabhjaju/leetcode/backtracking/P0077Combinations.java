package com.saurabhjaju.leetcode.backtracking;

import java.util.ArrayList;
import java.util.List;


/**
 * LeetCode 77. Combinations (Medium) - Backtracking
 * Problem: https://leetcode.com/problems/combinations/
 *
 * Approach (original explanation):
 * Build each combination left to right, always choosing the next
 * number larger than the previous one so every set is generated once
 * in increasing order. Stop extending a branch when too few numbers
 * remain to reach the required size.
 *
 * Time: O(k * C(n, k))
 * Space: O(k)
 */
public class P0077Combinations {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(n, k, 1, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int n, int k, int start,
            List<Integer> current, List<List<Integer>> result) {
        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }
        int stillNeeded = k - current.size();
        for (int value = start; value <= n - stillNeeded + 1; value++) {
            current.add(value);
            backtrack(n, k, value + 1, current, result);
            current.remove(current.size() - 1);
        }
    }
}
