package com.saurabhjaju.leetcode.twopointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 15. 3Sum (Medium) - Two Pointers
 * Problem: https://leetcode.com/problems/3sum/
 *
 * Approach (original explanation):
 * Sort the array, then fix each value in turn and look for a complementary pair in the
 * remainder with two pointers. Skipping equal neighbours at every level prevents duplicate
 * triplets while the sorted order lets the pointers move with certainty.
 *
 * Time: O(n^2)
 * Space: O(1) extra
 */
public class P0015ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(List.of(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }
}
