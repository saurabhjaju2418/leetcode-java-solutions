package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 319. Bulb Switcher (Medium) - Math & Geometry
 * Problem: https://leetcode.com/problems/bulb-switcher/
 *
 * Approach (original explanation):
 * A bulb ends on exactly when it is toggled an odd number of
 * times, which happens only for perfect squares (their divisor
 * count is odd). So the answer is the integer square root of n.
 *
 * Time: O(1)
 * Space: O(1)
 */
public class P0319BulbSwitcher {

    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}
