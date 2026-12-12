package com.saurabhjaju.leetcode.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 40. Combination Sum II (Medium) - Backtracking
 * Problem: https://leetcode.com/problems/combination-sum-ii/
 *
 * Approach (original explanation):
 * Sorting groups equal values together, so at each depth a value equal to its predecessor
 * can be skipped to avoid duplicate combinations. Each candidate is used once by advancing
 * the start index past it.
 *
 * Time: O(2^n)
 * Space: O(n)
 */
public class P0040CombinationSumII {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        search(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void search(int[] candidates, int remaining, int start,
                        List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            if (candidates[i] > remaining) {
                break;
            }
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }
            current.add(candidates[i]);
            search(candidates, remaining - candidates[i], i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }
}
