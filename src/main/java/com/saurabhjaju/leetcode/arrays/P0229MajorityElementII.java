package com.saurabhjaju.leetcode.arrays;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 229. Majority Element II (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/majority-element-ii/
 *
 * Approach (original explanation):
 * At most two values can each appear more than a third of the time, so run\n * Boyer-Moore voting with two candidates and two counters: matching values\n * gain votes, other values cancel one vote from each candidate. A second\n * pass confirms which candidates truly clear the threshold.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0229MajorityElementII {
    public List<Integer> majorityElement(int[] nums) {
        int candidate1 = 0;
        int candidate2 = 0;
        int votes1 = 0;
        int votes2 = 0;
        for (int num : nums) {
            if (num == candidate1) {
                votes1++;
            } else if (num == candidate2) {
                votes2++;
            } else if (votes1 == 0) {
                candidate1 = num;
                votes1 = 1;
            } else if (votes2 == 0) {
                candidate2 = num;
                votes2 = 1;
            } else {
                votes1--;
                votes2--;
            }
        }
        int count1 = 0;
        int count2 = 0;
        for (int num : nums) {
            if (num == candidate1) {
                count1++;
            } else if (num == candidate2) {
                count2++;
            }
        }
        List<Integer> result = new ArrayList<>();
        if (count1 > nums.length / 3) {
            result.add(candidate1);
        }
        if (candidate2 != candidate1 && count2 > nums.length / 3) {
            result.add(candidate2);
        }
        return result;
    }
}
