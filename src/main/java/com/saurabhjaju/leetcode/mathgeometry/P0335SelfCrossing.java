package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 335. Self Crossing (Hard) - Math & Geometry
 * Problem: https://leetcode.com/problems/self-crossing/
 *
 * Approach (original explanation):
 * The path spirals north, west, south, east. A crossing can only
 * involve the newest segment against the segment three, four, or
 * five steps back, so compare those lengths with the three classic
 * overlap shapes and report any hit.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0335SelfCrossing {

    public boolean isSelfCrossing(int[] distance) {
        int n = distance.length;
        for (int i = 3; i < n; i++) {
            if (distance[i] >= distance[i - 2]
                    && distance[i - 1] <= distance[i - 3]) {
                return true;
            }
            if (i >= 4 && distance[i - 1] == distance[i - 3]
                    && distance[i] + distance[i - 4] >= distance[i - 2]) {
                return true;
            }
            if (i >= 5 && distance[i - 2] >= distance[i - 4]
                    && distance[i] + distance[i - 4] >= distance[i - 2]
                    && distance[i - 1] <= distance[i - 3]
                    && distance[i - 1] + distance[i - 5] >= distance[i - 3]) {
                return true;
            }
        }
        return false;
    }
}
