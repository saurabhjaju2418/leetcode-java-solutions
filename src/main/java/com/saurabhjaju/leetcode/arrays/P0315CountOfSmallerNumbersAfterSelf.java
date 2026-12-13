package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 315. Count of Smaller Numbers After Self (Hard) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/count-of-smaller-numbers-after-self/
 *
 * Approach (original explanation):
 * Scan from right to left, coordinate-compress the values, and keep
 * a Fenwick tree of values already seen; the count for each element
 * is how many seen values are strictly smaller.
 *
 * Time: O(n log n)
 * Space: O(n)
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P0315CountOfSmallerNumbersAfterSelf {

    public List<Integer> countSmaller(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int[] bit = new int[nums.length + 2];
        Integer[] ans = new Integer[nums.length];
        for (int i = nums.length - 1; i >= 0; i--) {
            int rank = lowerBound(sorted, nums[i]) + 1;
            ans[i] = query(bit, rank - 1);
            update(bit, rank);
        }
        return new ArrayList<>(Arrays.asList(ans));
    }

    private int lowerBound(int[] a, int target) {
        int lo = 0;
        int hi = a.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (a[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }

    private int query(int[] bit, int i) {
        int sum = 0;
        while (i > 0) {
            sum += bit[i];
            i -= i & -i;
        }
        return sum;
    }

    private void update(int[] bit, int i) {
        while (i < bit.length) {
            bit[i]++;
            i += i & -i;
        }
    }
}
