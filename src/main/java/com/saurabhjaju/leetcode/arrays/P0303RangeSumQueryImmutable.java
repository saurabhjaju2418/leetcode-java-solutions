package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 303. Range Sum Query - Immutable (Easy) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/range-sum-query-immutable/
 *
 * Approach (original explanation):
 * Precompute prefix sums once in the constructor, where prefix[i]
 * is the sum of the first i elements. Any inclusive range sum is
 * then a single subtraction: prefix[right + 1] - prefix[left].
 *
 * Time: O(1) per query
 * Space: O(n)
 */
public class P0303RangeSumQueryImmutable {

    private final int[] prefix;

    public P0303RangeSumQueryImmutable(int[] nums) {
        prefix = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
    }

    public int sumRange(int left, int right) {
        return prefix[right + 1] - prefix[left];
    }
}
