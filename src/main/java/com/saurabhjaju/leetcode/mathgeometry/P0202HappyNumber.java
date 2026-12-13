package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 202. Happy Number (Easy) - Math & Geometry
 * Problem: https://leetcode.com/problems/happy-number/
 *
 * Approach (original explanation):
 * Repeatedly replace the number by the sum of the squares of its digits.
 * The sequence either reaches 1 or falls into a cycle that never includes
 * 1, so run two pointers through it at different speeds: if they meet
 * anywhere other than 1, a cycle exists and the answer is no.
 *
 * Time: O(log n) per step
 * Space: O(1)
 */
public class P0202HappyNumber {
    public boolean isHappy(int n) {
        int slow = n;
        int fast = next(n);
        while (fast != 1 && slow != fast) {
            slow = next(slow);
            fast = next(next(fast));
        }
        return fast == 1;
    }

    private int next(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }
        return sum;
    }
}
