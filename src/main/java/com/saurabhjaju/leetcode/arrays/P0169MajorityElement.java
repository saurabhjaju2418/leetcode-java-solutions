package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 169. Majority Element (Easy) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/majority-element/
 *
 * Approach (original explanation):
 * Boyer-Moore voting: pair each vote for the candidate against a different
 * value. A true majority can never be fully cancelled, so it survives as
 * the candidate.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0169MajorityElement {
    public int majorityElement(int[] nums) {
        int candidate = nums[0];
        int count = 0;
        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }
        return candidate;
    }
}
