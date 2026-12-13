package com.saurabhjaju.leetcode.stack;

/**
 * LeetCode 321. Create Maximum Number (Hard) - Stack
 * Problem: https://leetcode.com/problems/create-maximum-number/
 *
 * Approach (original explanation):
 * Split k between the two arrays in every possible way. For each
 * split, take the lexicographically largest subsequence of that
 * length from each array with a monotonic stack, merge the two
 * subsequences greedily, and keep the best overall result.
 *
 * Time: O(k * (m + n))
 * Space: O(m + n)
 */
public class P0321CreateMaximumNumber {

    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int[] best = new int[k];
        for (int take = Math.max(0, k - nums2.length);
                take <= Math.min(k, nums1.length); take++) {
            int[] merged = merge(maxSubsequence(nums1, take),
                    maxSubsequence(nums2, k - take));
            if (compare(merged, 0, best, 0) > 0) {
                best = merged;
            }
        }
        return best;
    }

    private int[] maxSubsequence(int[] nums, int keep) {
        int[] stack = new int[keep];
        int top = 0;
        int drop = nums.length - keep;
        for (int x : nums) {
            while (drop > 0 && top > 0 && stack[top - 1] < x) {
                top--;
                drop--;
            }
            if (top < keep) {
                stack[top++] = x;
            } else {
                drop--;
            }
        }
        return stack;
    }

    private int[] merge(int[] a, int[] b) {
        int[] out = new int[a.length + b.length];
        int i = 0;
        int j = 0;
        int t = 0;
        while (t < out.length) {
            out[t++] = compare(a, i, b, j) >= 0 ? a[i++] : b[j++];
        }
        return out;
    }

    private int compare(int[] a, int i, int[] b, int j) {
        while (i < a.length && j < b.length && a[i] == b[j]) {
            i++;
            j++;
        }
        if (i == a.length) {
            return -1;
        }
        if (j == b.length) {
            return 1;
        }
        return a[i] - b[j];
    }
}
