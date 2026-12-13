package com.saurabhjaju.leetcode.backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 216. Combination Sum III (Medium) - Backtracking
 * Problem: https://leetcode.com/problems/combination-sum-iii/
 *
 * Approach (original explanation):
 * Backtrack over digits 1..9 in increasing order, choosing exactly k of them
 * summing to n. Prune when the remaining sum cannot be reached with the
 * digits left, so each combination is generated once.
 *
 * Time: O(C(9, k))
 * Space: O(k)
 */
public class P0216CombinationSumIII {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(k, n, 1, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int k, int remaining, int start,
            List<Integer> path, List<List<Integer>> result) {
        if (path.size() == k) {
            if (remaining == 0) {
                result.add(new ArrayList<>(path));
            }
            return;
        }
        for (int digit = start; digit <= 9; digit++) {
            if (digit > remaining) {
                break;
            }
            path.add(digit);
            backtrack(k, remaining - digit, digit + 1, path, result);
            path.remove(path.size() - 1);
        }
    }
}
