package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 123. Best Time to Buy and Sell Stock III (Hard) - Dynamic Programming
 * Problem: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/
 *
 * Approach (original explanation):
 * Track four states while scanning prices once: the best cash after
 * buying once, selling once, buying twice, and selling twice. Each
 * state only depends on the previous state and today's price.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0123BestTimeToBuyAndSellStockIII {
    public int maxProfit(int[] prices) {
        int buy1 = Integer.MIN_VALUE;
        int sell1 = 0;
        int buy2 = Integer.MIN_VALUE;
        int sell2 = 0;
        for (int price : prices) {
            buy1 = Math.max(buy1, -price);
            sell1 = Math.max(sell1, buy1 + price);
            buy2 = Math.max(buy2, sell1 - price);
            sell2 = Math.max(sell2, buy2 + price);
        }
        return sell2;
    }
}
