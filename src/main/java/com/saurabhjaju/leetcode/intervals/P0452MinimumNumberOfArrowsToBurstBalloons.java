package com.saurabhjaju.leetcode.intervals;

/**
 * LeetCode 452. Minimum Number of Arrows to Burst Balloons (Medium) - Intervals
 * Problem: https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/
 *
 * Approach (original explanation):
 * Sort balloons by their right edge and shoot at that edge: the
 * arrow bursts every balloon that starts at or before it. The
 * first balloon it misses forces the next arrow, which is optimal
 * because shooting any earlier can only burst fewer balloons.
 *
 * Time: O(n log n)
 * Space: O(1) extra
 */
public class P0452MinimumNumberOfArrowsToBurstBalloons {
    public int findMinArrowShots(int[][] points) {
        if (points.length == 0) {
            return 0;
        }
        java.util.Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));
        int arrows = 1;
        int shot = points[0][1];
        for (int i = 1; i < points.length; i++) {
            if (points[i][0] > shot) {
                arrows++;
                shot = points[i][1];
            }
        }
        return arrows;
    }
}
