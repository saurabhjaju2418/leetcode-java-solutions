package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 223. Rectangle Area (Medium) - Math & Geometry
 * Problem: https://leetcode.com/problems/rectangle-area/
 *
 * Approach (original explanation):
 * Add both rectangle areas, then subtract the overlap once. The overlap's\n * width and height come from clamping the inner edges; when the rectangles\n * are disjoint one of those lengths is negative and clamps to zero.
 *
 * Time: O(1)
 * Space: O(1)
 */
public class P0223RectangleArea {
    public int computeArea(int ax1, int ay1, int ax2, int ay2,
            int bx1, int by1, int bx2, int by2) {
        long areaA = (long) (ax2 - ax1) * (ay2 - ay1);
        long areaB = (long) (bx2 - bx1) * (by2 - by1);
        long overlapWidth = Math.max(0L,
                (long) Math.min(ax2, bx2) - Math.max(ax1, bx1));
        long overlapHeight = Math.max(0L,
                (long) Math.min(ay2, by2) - Math.max(ay1, by1));
        return (int) (areaA + areaB - overlapWidth * overlapHeight);
    }
}
