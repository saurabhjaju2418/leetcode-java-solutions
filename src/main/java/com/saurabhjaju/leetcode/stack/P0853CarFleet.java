package com.saurabhjaju.leetcode.stack;

import java.util.Arrays;

/**
 * LeetCode 853. Car Fleet (Medium) - Stack
 * Problem: https://leetcode.com/problems/car-fleet/
 *
 * Approach (original explanation):
 * Sort cars by starting position descending and compute each one's arrival time alone. A
 * car joins the fleet ahead when it would arrive no later than that fleet; otherwise it
 * starts a new, slower fleet.
 *
 * Time: O(n log n)
 * Space: O(n)
 */
public class P0853CarFleet {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        int[][] cars = new int[n][2];
        for (int i = 0; i < n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }
        Arrays.sort(cars, (a, b) -> Integer.compare(b[0], a[0]));
        int fleets = 0;
        double slowestArrival = 0;
        for (int[] car : cars) {
            double arrival = (double) (target - car[0]) / car[1];
            if (arrival > slowestArrival) {
                fleets++;
                slowestArrival = arrival;
            }
        }
        return fleets;
    }
}
