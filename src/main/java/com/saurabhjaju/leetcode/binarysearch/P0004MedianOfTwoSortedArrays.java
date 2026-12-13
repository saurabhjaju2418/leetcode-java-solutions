package com.saurabhjaju.leetcode.binarysearch;

/**
 * LeetCode 4. Median of Two Sorted Arrays (Hard) - Binary Search
 * Problem: https://leetcode.com/problems/median-of-two-sorted-arrays/
 *
 * Approach (original explanation):
 * Binary-search a cut in the shorter array; the matching cut in the other array
 * is forced by taking half of all elements on the left. The right cut is the one
 * where every left element is at most every right element, and the median then
 * comes from the four border values.
 *
 * Time: O(log(min(m, n)))
 * Space: O(1)
 */
public class P0004MedianOfTwoSortedArrays {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }
        int m = nums1.length;
        int n = nums2.length;
        int half = (m + n + 1) / 2;
        int lo = 0;
        int hi = m;
        while (lo <= hi) {
            int cut1 = (lo + hi) / 2;
            int cut2 = half - cut1;
            int left1 = cut1 == 0 ? Integer.MIN_VALUE : nums1[cut1 - 1];
            int right1 = cut1 == m ? Integer.MAX_VALUE : nums1[cut1];
            int left2 = cut2 == 0 ? Integer.MIN_VALUE : nums2[cut2 - 1];
            int right2 = cut2 == n ? Integer.MAX_VALUE : nums2[cut2];
            if (left1 <= right2 && left2 <= right1) {
                int maxLeft = Math.max(left1, left2);
                if ((m + n) % 2 == 1) {
                    return maxLeft;
                }
                return (maxLeft + Math.min(right1, right2)) / 2.0;
            } else if (left1 > right2) {
                hi = cut1 - 1;
            } else {
                lo = cut1 + 1;
            }
        }
        throw new IllegalArgumentException("inputs must be sorted");
    }
}
