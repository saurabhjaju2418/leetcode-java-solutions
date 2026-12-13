package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 307. Range Sum Query - Mutable (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/range-sum-query-mutable/
 *
 * Approach (original explanation):
 * A Fenwick (binary indexed) tree stores partial sums so both a
 * point update and a prefix sum touch only O(log n) cells; a range
 * sum is the difference of two prefix sums.
 *
 * Time: O(log n) per operation
 * Space: O(n)
 */
public class P0307RangeSumQueryMutable {

    private final int[] bit;
    private final int[] values;

    public P0307RangeSumQueryMutable(int[] nums) {
        values = nums.clone();
        bit = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            add(i, nums[i]);
        }
    }

    private void add(int index, int delta) {
        for (int i = index + 1; i < bit.length; i += i & -i) {
            bit[i] += delta;
        }
    }

    private int prefix(int index) {
        int sum = 0;
        for (int i = index + 1; i > 0; i -= i & -i) {
            sum += bit[i];
        }
        return sum;
    }

    public void update(int index, int val) {
        add(index, val - values[index]);
        values[index] = val;
    }

    public int sumRange(int left, int right) {
        return prefix(right) - (left == 0 ? 0 : prefix(left - 1));
    }
}
