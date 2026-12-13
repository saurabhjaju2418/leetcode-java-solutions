package com.saurabhjaju.leetcode.greedy;

/**
 * LeetCode 135. Candy (Hard) - Greedy
 * Problem: https://leetcode.com/problems/candy/
 *
 * Approach (original explanation):
 * Give everyone one, then sweep left to right raising a child above a
 * lower-rated left neighbour, and right to left doing the same for the right
 * neighbour. Each sweep only ever raises counts, so both neighbour rules
 * hold at the end with no wasted candy.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0135Candy {
    public int candy(int[] ratings) {
        int n = ratings.length;
        int[] give = new int[n];
        java.util.Arrays.fill(give, 1);
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                give[i] = give[i - 1] + 1;
            }
        }
        int total = give[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                give[i] = Math.max(give[i], give[i + 1] + 1);
            }
            total += give[i];
        }
        return total;
    }
}
