package com.saurabhjaju.leetcode.twopointers;

/**
 * LeetCode 167. Two Sum II - Input Array Is Sorted (Medium) - Two Pointers
 * Problem: https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
 *
 * Approach (original explanation):
 * Because the array is sorted, start with pointers at both ends. If the pair sum is too
 * small only moving the left pointer up can increase it, and if it is too large only
 * moving the right pointer down can decrease it, so the search narrows in one pass.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0167TwoSumII {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                return new int[] {left + 1, right + 1};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[0];
    }
}
