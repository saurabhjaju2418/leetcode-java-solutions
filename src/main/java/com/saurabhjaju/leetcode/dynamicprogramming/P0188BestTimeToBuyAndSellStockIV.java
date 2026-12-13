package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 188. Best Time to Buy and Sell Stock IV (Hard) - Dynamic Programming
 * Problem: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/
 *
 * Approach (original explanation):
 * Generalise the two-transaction state machine: for each allowed
 * transaction keep the best cash while holding and while flat, updating
 * from the highest transaction downwards so a day is never reused.
 * When k covers every up-move, simply sum all positive differences.
 *
 * Time: O(k * n)
 * Space: O(k)
 */
public class P0188BestTimeToBuyAndSellStockIV {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        if (k == 0 || n == 0) {
            return 0;
        }
        if (k >= n / 2) {
            int total = 0;
            for (int i = 1; i < n; i++) {
                total += Math.max(0, prices[i] - prices[i - 1]);
            }
            return total;
        }
        int[] buy = new int[k + 1];
        int[] sell = new int[k + 1];
        java.util.Arrays.fill(buy, Integer.MIN_VALUE);
        for (int price : prices) {
            for (int t = 1; t <= k; t++) {
                buy[t] = Math.max(buy[t], sell[t - 1] - price);
                sell[t] = Math.max(sell[t], buy[t] + price);
            }
        }
        return sell[k];
    }
}
