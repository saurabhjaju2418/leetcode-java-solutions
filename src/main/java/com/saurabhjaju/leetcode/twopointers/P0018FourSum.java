package com.saurabhjaju.leetcode.twopointers;

/**
 * LeetCode 18. 4Sum (Medium) - Two Pointers
 * Problem: https://leetcode.com/problems/4sum/
 *
 * Approach (original explanation):
 * Sort, fix the first two values with loops that skip duplicates, then
 * find the remaining pair with two pointers. Sums use long so large
 * values cannot overflow, and duplicate skipping keeps each quadruplet
 * unique.
 *
 * Time: O(n^3)
 * Space: O(1) extra
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P0018FourSum {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> out = new ArrayList<>();
        int n = nums.length;
        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }
                int lo = j + 1;
                int hi = n - 1;
                while (lo < hi) {
                    long sum = (long) nums[i] + nums[j] + nums[lo] + nums[hi];
                    if (sum == target) {
                        out.add(List.of(nums[i], nums[j], nums[lo], nums[hi]));
                        lo++;
                        hi--;
                        while (lo < hi && nums[lo] == nums[lo - 1]) {
                            lo++;
                        }
                        while (lo < hi && nums[hi] == nums[hi + 1]) {
                            hi--;
                        }
                    } else if (sum < target) {
                        lo++;
                    } else {
                        hi--;
                    }
                }
            }
        }
        return out;
    }
}
