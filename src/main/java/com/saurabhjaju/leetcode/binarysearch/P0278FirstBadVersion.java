package com.saurabhjaju.leetcode.binarysearch;

import java.util.function.IntPredicate;

/**
 * LeetCode 278. First Bad Version (Easy) - Binary Search
 * Problem: https://leetcode.com/problems/first-bad-version/
 *
 * Approach (original explanation):
 * Once a version is bad every later version is bad too, so the
 * versions form a run of good followed by a run of bad. Binary-search
 * for the boundary: if mid is bad the first bad version is at or
 * before mid, otherwise it is strictly after mid. The bad-version
 * check is injected as a predicate so the class stays testable
 * outside the judge's provided API.
 *
 * Time: O(log n)
 * Space: O(1)
 */
public class P0278FirstBadVersion {

    private final IntPredicate isBadVersion;

    public P0278FirstBadVersion(IntPredicate isBadVersion) {
        this.isBadVersion = isBadVersion;
    }

    public int firstBadVersion(int n) {
        int lo = 1;
        int hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (isBadVersion.test(mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
