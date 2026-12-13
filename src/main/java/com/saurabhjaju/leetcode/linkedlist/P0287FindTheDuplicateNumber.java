package com.saurabhjaju.leetcode.linkedlist;

/**
 * LeetCode 287. Find the Duplicate Number (Medium) - Linked List
 * Problem: https://leetcode.com/problems/find-the-duplicate-number/
 *
 * Approach (original explanation):
 * Treat each value as a pointer to the next index. With one value repeated the
 * walk must eventually cycle, and Floyd's tortoise-and-hare finds the cycle
 * entrance, which is exactly the repeated value. Nothing is modified.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0287FindTheDuplicateNumber {
    public int findDuplicate(int[] nums) {
        int slow = nums[0];
        int fast = nums[0];
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }
}
