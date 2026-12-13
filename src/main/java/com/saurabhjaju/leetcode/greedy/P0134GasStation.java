package com.saurabhjaju.leetcode.greedy;

/**
 * LeetCode 134. Gas Station (Medium) - Greedy
 * Problem: https://leetcode.com/problems/gas-station/
 *
 * Approach (original explanation):
 * If total fuel is at least total cost a valid start exists. Scanning once,
 * whenever the running tank goes negative every station up to here is ruled
 * out as a start (starting later inside the failed stretch cannot help), so
 * the candidate start moves to the next station and the tank resets.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0134GasStation {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total = 0;
        int tank = 0;
        int start = 0;
        for (int i = 0; i < gas.length; i++) {
            int delta = gas[i] - cost[i];
            total += delta;
            tank += delta;
            if (tank < 0) {
                start = i + 1;
                tank = 0;
            }
        }
        return total >= 0 ? start : -1;
    }
}
