package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 518. Coin Change II (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/coin-change-ii/
 *
 * Approach (original explanation):
 * Count combinations rather than permutations by deciding coin types one at
 * a time: for each coin, add the ways to make every amount that uses one
 * more of that coin. The outer loop over coins is what stops the same set
 * of coins being counted in different orders.
 *
 * Time: O(amount * coins)
 * Space: O(amount)
 */
public class P0518CoinChangeII {
    public int change(int amount, int[] coins) {
        int[] ways = new int[amount + 1];
        ways[0] = 1;
        for (int coin : coins) {
            for (int a = coin; a <= amount; a++) {
                ways[a] += ways[a - coin];
            }
        }
        return ways[amount];
    }
}
