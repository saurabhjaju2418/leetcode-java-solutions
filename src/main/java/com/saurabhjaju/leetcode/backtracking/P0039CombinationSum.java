package com.saurabhjaju.leetcode.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 39. Combination Sum (Medium) - Backtracking
 * Problem: https://leetcode.com/problems/combination-sum/
 *
 * Approach (original explanation):
 * Sort the candidates so the search can stop extending a branch as soon as the next
 * candidate overshoots the remaining target. Reusing the same index allows a candidate to
 * repeat, while never moving backwards prevents duplicate combinations.
 *
 * Time: O(2^(target/min))
 * Space: O(target/min)
 */
public class P0039CombinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] candidates, int remaining, int start,
                           List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            if (candidates[i] > remaining) {
                break;
            }
            current.add(candidates[i]);
            backtrack(candidates, remaining - candidates[i], i, current, result);
            current.remove(current.size() - 1);
        }
    }
}
