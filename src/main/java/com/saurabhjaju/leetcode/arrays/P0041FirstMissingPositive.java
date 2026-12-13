package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 41. First Missing Positive (Hard) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/first-missing-positive/
 *
 * Approach (original explanation):
 * The answer must lie between 1 and n+1, so use the array itself as
 * the checklist: swap each value v in range into slot v-1 until every
 * slot holds its own number or an out-of-range value. The first slot
 * that does not match is the answer.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0041FirstMissingPositive {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] >= 1 && nums[i] <= n
                    && nums[nums[i] - 1] != nums[i]) {
                int target = nums[i] - 1;
                int tmp = nums[i];
                nums[i] = nums[target];
                nums[target] = tmp;
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        return n + 1;
    }
}
