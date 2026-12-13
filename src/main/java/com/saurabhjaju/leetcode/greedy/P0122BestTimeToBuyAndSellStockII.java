package com.saurabhjaju.leetcode.greedy;

/**
 * LeetCode 122. Best Time to Buy and Sell Stock II (Medium) - Greedy
 * Problem: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/
 *
 * Approach (original explanation):
 * Every upward step between neighbouring days can be captured by buying before
 * it and selling after it, and those small gains add up to the best possible
 * total. So scan once and add each positive day-to-day difference.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0122BestTimeToBuyAndSellStockII {
    public int maxProfit(int[] prices) {
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                profit += prices[i] - prices[i - 1];
            }
        }
        return profit;
    }
}
