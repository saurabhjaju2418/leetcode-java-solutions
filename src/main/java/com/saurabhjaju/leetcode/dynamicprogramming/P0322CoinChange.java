package com.saurabhjaju.leetcode.dynamicprogramming;

import java.util.Arrays;

/**
 * LeetCode 322. Coin Change (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/coin-change/
 *
 * Approach (original explanation):
 * Build up the fewest coins for every amount from zero to the target. Each amount tries
 * every coin that fits and extends the best answer for the remainder, with an unreachable
 * sentinel marking amounts that cannot be formed.
 *
 * Time: O(amount * coins)
 * Space: O(amount)
 */
public class P0322CoinChange {
    public int coinChange(int[] coins, int amount) {
        int unreachable = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, unreachable);
        dp[0] = 0;
        for (int value = 1; value <= amount; value++) {
            for (int coin : coins) {
                if (coin <= value) {
                    dp[value] = Math.min(dp[value], dp[value - coin] + 1);
                }
            }
        }
        return dp[amount] == unreachable ? -1 : dp[amount];
    }
}
