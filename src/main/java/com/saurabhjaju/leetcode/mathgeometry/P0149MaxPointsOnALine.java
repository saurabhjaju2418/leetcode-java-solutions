package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 149. Max Points on a Line (Hard) - Math & Geometry
 * Problem: https://leetcode.com/problems/max-points-on-a-line/
 *
 * Approach (original explanation):
 * Fix each point as an anchor and group the others by the reduced
 * slope (dx, dy) divided by their gcd, with a fixed sign convention.
 * The largest group plus the anchor is the best line through it.
 *
 * Time: O(n^2)
 * Space: O(n)
 */
public class P0149MaxPointsOnALine {
    public int maxPoints(int[][] points) {
        int n = points.length;
        if (n <= 2) {
            return n;
        }
        int best = 0;
        for (int i = 0; i < n; i++) {
            java.util.Map<Long, Integer> slopes = new java.util.HashMap<>();
            int localBest = 0;
            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];
                int g = gcd(Math.abs(dx), Math.abs(dy));
                dx /= g;
                dy /= g;
                if (dx < 0 || (dx == 0 && dy < 0)) {
                    dx = -dx;
                    dy = -dy;
                }
                long key = ((long) dx << 32) ^ (dy & 0xffffffffL);
                int count = slopes.merge(key, 1, Integer::sum);
                localBest = Math.max(localBest, count);
            }
            best = Math.max(best, localBest + 1);
        }
        return best;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
