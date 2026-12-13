package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 164. Maximum Gap (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/maximum-gap/
 *
 * Approach (original explanation):
 * Bucket sort idea: with n values spread over the range, some neighbouring
 * pair in sorted order must differ by at least range/(n-1). Make buckets of
 * that width and keep only each bucket's minimum and maximum - the largest
 * gap then always sits between consecutive non-empty buckets.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0164MaximumGap {
    public int maximumGap(int[] nums) {
        int n = nums.length;
        if (n < 2) {
            return 0;
        }
        int min = nums[0];
        int max = nums[0];
        for (int x : nums) {
            min = Math.min(min, x);
            max = Math.max(max, x);
        }
        if (min == max) {
            return 0;
        }
        int bucketSize = Math.max(1, (max - min) / (n - 1));
        int bucketCount = (max - min) / bucketSize + 1;
        int[] bucketMin = new int[bucketCount];
        int[] bucketMax = new int[bucketCount];
        boolean[] used = new boolean[bucketCount];
        for (int x : nums) {
            int idx = (x - min) / bucketSize;
            if (!used[idx]) {
                used[idx] = true;
                bucketMin[idx] = x;
                bucketMax[idx] = x;
            } else {
                bucketMin[idx] = Math.min(bucketMin[idx], x);
                bucketMax[idx] = Math.max(bucketMax[idx], x);
            }
        }
        int best = 0;
        int prevMax = min;
        for (int i = 0; i < bucketCount; i++) {
            if (!used[i]) {
                continue;
            }
            best = Math.max(best, bucketMin[i] - prevMax);
            prevMax = bucketMax[i];
        }
        return best;
    }
}
