package com.saurabhjaju.leetcode.slidingwindow;

/**
 * LeetCode 121. Best Time to Buy and Sell Stock (Easy) - Sliding Window
 * Problem: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 *
 * Approach (original explanation):
 * Track the cheapest price seen so far as the best possible buy day. Each later price
 * offers a candidate profit against that minimum, and the largest candidate over the
 * single scan is the answer.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0121BestTimeToBuyAndSellStock {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int best = 0;
        for (int price : prices) {
            minPrice = Math.min(minPrice, price);
            best = Math.max(best, price - minPrice);
        }
        return best;
    }
}
