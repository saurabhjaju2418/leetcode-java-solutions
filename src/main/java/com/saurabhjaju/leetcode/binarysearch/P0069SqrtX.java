package com.saurabhjaju.leetcode.binarysearch;

/**
 * LeetCode 69. Sqrt(x) (Easy) - Binary Search
 * Problem: https://leetcode.com/problems/sqrtx/
 *
 * Approach (original explanation):
 * Binary-search the answer itself: if mid squared fits within x it is
 * a candidate root and the search moves right, otherwise it moves
 * left. Compare with division to avoid overflow when squaring.
 *
 * Time: O(log x)
 * Space: O(1)
 */
public class P0069SqrtX {
    public int mySqrt(int x) {
        if (x < 2) {
            return x;
        }
        int lo = 1;
        int hi = x / 2;
        int ans = 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (mid <= x / mid) {
                ans = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return ans;
    }
}
