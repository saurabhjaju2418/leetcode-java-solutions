package com.saurabhjaju.leetcode.backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 46. Permutations (Medium) - Backtracking
 * Problem: https://leetcode.com/problems/permutations/
 *
 * Approach (original explanation):
 * Fill positions one at a time, choosing any element not already used in the current
 * arrangement. A used-flag array marks choices on the way down and clears them on the way
 * back, enumerating every ordering exactly once.
 *
 * Time: O(n * n!)
 * Space: O(n)
 */
public class P0046Permutations {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, boolean[] used, List<Integer> current,
                           List<List<Integer>> result) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }
            used[i] = true;
            current.add(nums[i]);
            backtrack(nums, used, current, result);
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }
}
