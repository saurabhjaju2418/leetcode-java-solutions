package com.saurabhjaju.leetcode.advancedgraphs;

/**
 * LeetCode 787. Cheapest Flights Within K Stops (Medium) - Advanced Graphs
 * Problem: https://leetcode.com/problems/cheapest-flights-within-k-stops/
 *
 * Approach (original explanation):
 * Relax every flight k+1 times, but always read prices from a snapshot of
 * the previous round so one round adds at most one flight to any route.
 * After k+1 rounds the destination price is the cheapest route using at
 * most k intermediate stops.
 *
 * Time: O(k * E)
 * Space: O(V)
 */
import java.util.Arrays;

public class P0787CheapestFlightsWithinKStops {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] price = new int[n];
        Arrays.fill(price, Integer.MAX_VALUE);
        price[src] = 0;
        for (int round = 0; round <= k; round++) {
            int[] next = price.clone();
            for (int[] flight : flights) {
                if (price[flight[0]] != Integer.MAX_VALUE) {
                    next[flight[1]] = Math.min(next[flight[1]], price[flight[0]] + flight[2]);
                }
            }
            price = next;
        }
        return price[dst] == Integer.MAX_VALUE ? -1 : price[dst];
    }
}
