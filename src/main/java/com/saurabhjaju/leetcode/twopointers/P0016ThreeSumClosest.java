package com.saurabhjaju.leetcode.twopointers;

/**
 * LeetCode 16. 3Sum Closest (Medium) - Two Pointers
 * Problem: https://leetcode.com/problems/3sum-closest/
 *
 * Approach (original explanation):
 * Sort first. Fix one value, then sweep two pointers inward from both
 * ends of the rest; each sum tells us which pointer to move, and we
 * remember the sum closest to the target seen so far.
 *
 * Time: O(n^2)
 * Space: O(1) extra
 */
import java.util.Arrays;

public class P0016ThreeSumClosest {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int best = nums[0] + nums[1] + nums[2];
        for (int i = 0; i < nums.length - 2; i++) {
            int lo = i + 1;
            int hi = nums.length - 1;
            while (lo < hi) {
                int sum = nums[i] + nums[lo] + nums[hi];
                if (Math.abs(sum - target) < Math.abs(best - target)) {
                    best = sum;
                }
                if (sum < target) {
                    lo++;
                } else if (sum > target) {
                    hi--;
                } else {
                    return sum;
                }
            }
        }
        return best;
    }
}
