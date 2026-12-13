package com.saurabhjaju.leetcode.slidingwindow;

import java.util.TreeSet;

/**
 * LeetCode 220. Contains Duplicate III (Hard) - Sliding Window
 * Problem: https://leetcode.com/problems/contains-duplicate-iii/
 *
 * Approach (original explanation):
 * Keep the last indexDiff values in a balanced search tree. For each new\n * value only the nearest neighbours in sorted order can be within\n * valueDiff, so check the floor and ceiling, then slide the window.\n * Long arithmetic avoids overflow at the int extremes.
 *
 * Time: O(n log k)
 * Space: O(k)
 */
public class P0220ContainsDuplicateIII {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff,
            int valueDiff) {
        TreeSet<Long> window = new TreeSet<>();
        for (int i = 0; i < nums.length; i++) {
            long value = nums[i];
            Long floor = window.floor(value);
            if (floor != null && value - floor <= valueDiff) {
                return true;
            }
            Long ceiling = window.ceiling(value);
            if (ceiling != null && ceiling - value <= valueDiff) {
                return true;
            }
            window.add(value);
            if (window.size() > indexDiff) {
                window.remove((long) nums[i - indexDiff]);
            }
        }
        return false;
    }
}
