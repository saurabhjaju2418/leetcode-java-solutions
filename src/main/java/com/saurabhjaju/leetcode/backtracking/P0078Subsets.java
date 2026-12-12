package com.saurabhjaju.leetcode.backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 78. Subsets (Medium) - Backtracking
 * Problem: https://leetcode.com/problems/subsets/
 *
 * Approach (original explanation):
 * Build subsets incrementally: at each index, record the current selection, then try
 * extending it with each later element in turn. Every subset is recorded exactly once
 * because choices are always made in increasing index order.
 *
 * Time: O(n * 2^n)
 * Space: O(n)
 */
public class P0078Subsets {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int start, List<Integer> current,
                           List<List<Integer>> result) {
        result.add(new ArrayList<>(current));
        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);
            backtrack(nums, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }
}
