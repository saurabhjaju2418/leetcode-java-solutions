package com.saurabhjaju.leetcode.dynamicprogramming;

/**
 * LeetCode 309. Best Time to Buy and Sell Stock with Cooldown (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/
 *
 * Approach (original explanation):
 * Track three states per day: holding a share, having just sold (which forces
 * a rest day next), and resting with empty hands. Each state transitions from
 * the previous day's states, and only those three numbers need to be kept.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0309BestTimeToBuyAndSellStockWithCooldown {
    public int maxProfit(int[] prices) {
        int hold = Integer.MIN_VALUE;
        int sold = 0;
        int rest = 0;
        for (int price : prices) {
            int prevSold = sold;
            sold = hold + price;
            hold = Math.max(hold, rest - price);
            rest = Math.max(rest, prevSold);
        }
        return Math.max(sold, rest);
    }
}
