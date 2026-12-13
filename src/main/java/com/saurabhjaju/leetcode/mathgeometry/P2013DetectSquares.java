package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 2013. Detect Squares (Medium) - Math & Geometry
 * Problem: https://leetcode.com/problems/detect-squares/
 *
 * Approach (original explanation):
 * Keep every added point plus a frequency map. For a query, each stored
 * point that could be the opposite corner of an axis-aligned square
 * determines the other two corners; multiplying their frequencies counts
 * duplicates correctly.
 *
 * Time: O(n) per count
 * Space: O(n)
 */
public class P2013DetectSquares {
    private final java.util.Map<Long, Integer> counts = new java.util.HashMap<>();
    private final java.util.List<int[]> points = new java.util.ArrayList<>();

    private long key(int x, int y) {
        return ((long) x << 32) | (y & 0xffffffffL);
    }

    public void add(int[] point) {
        points.add(point);
        counts.merge(key(point[0], point[1]), 1, Integer::sum);
    }

    public int count(int[] point) {
        int x = point[0];
        int y = point[1];
        int total = 0;
        for (int[] p : points) {
            int dx = p[0] - x;
            int dy = p[1] - y;
            if (dx == 0 || Math.abs(dx) != Math.abs(dy)) {
                continue;
            }
            total += counts.getOrDefault(key(x + dx, y), 0)
                    * counts.getOrDefault(key(x, y + dy), 0);
        }
        return total;
    }
}
