package com.saurabhjaju.leetcode.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 47. Permutations II (Medium) - Backtracking
 * Problem: https://leetcode.com/problems/permutations-ii/
 *
 * Approach (original explanation):
 * Sort first so equal values sit side by side. While building an ordering position by
 * position, skip a value that equals its left neighbour when that neighbour is not
 * currently used: that branch would only recreate orderings already produced.
 *
 * Time: O(n * n!)
 * Space: O(n)
 */
public class P0047PermutationsII {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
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
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) {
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
