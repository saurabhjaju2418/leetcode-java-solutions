package com.saurabhjaju.leetcode.greedy;

import java.util.Arrays;

/**
 * LeetCode 179. Largest Number (Medium) - Greedy
 * Problem: https://leetcode.com/problems/largest-number/
 *
 * Approach (original explanation):
 * Order the decimal strings by which concatenation wins: a before b when
 * a+b is lexicographically larger than b+a. If the largest piece is zero,
 * the whole answer is a single zero.
 *
 * Time: O(n log n * k)
 * Space: O(n * k)
 */
public class P0179LargestNumber {
    public String largestNumber(int[] nums) {
        String[] parts = new String[nums.length];
        for (int i = 0; i < nums.length; i++) {
            parts[i] = Integer.toString(nums[i]);
        }
        Arrays.sort(parts, (a, b) -> (b + a).compareTo(a + b));
        if (parts[0].equals("0")) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            sb.append(part);
        }
        return sb.toString();
    }
}
