package com.saurabhjaju.leetcode.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 90. Subsets II (Medium) - Backtracking
 * Problem: https://leetcode.com/problems/subsets-ii/
 *
 * Approach (original explanation):
 * After sorting, extend subsets one element at a time and record every prefix as a subset.
 * Skipping a value equal to the previous choice at the same depth keeps duplicate subsets
 * out.
 *
 * Time: O(n * 2^n)
 * Space: O(n)
 */
public class P0090SubsetsII {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        search(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private void search(int[] nums, int start, List<Integer> current,
                        List<List<Integer>> result) {
        result.add(new ArrayList<>(current));
        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }
            current.add(nums[i]);
            search(nums, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }
}
