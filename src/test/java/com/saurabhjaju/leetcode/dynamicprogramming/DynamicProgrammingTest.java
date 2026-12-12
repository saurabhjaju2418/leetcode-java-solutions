
package com.saurabhjaju.leetcode.dynamicprogramming;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DynamicProgrammingTest {

    @Test
    void climbingStairs() {
        P0070ClimbingStairs solution = new P0070ClimbingStairs();
        assertEquals(2, solution.climbStairs(2));
        assertEquals(3, solution.climbStairs(3));
        assertEquals(8, solution.climbStairs(5));
    }

    @Test
    void houseRobber() {
        P0198HouseRobber solution = new P0198HouseRobber();
        assertEquals(4, solution.rob(new int[] {1, 2, 3, 1}));
        assertEquals(12, solution.rob(new int[] {2, 7, 9, 3, 1}));
        assertEquals(0, solution.rob(new int[] {}));
    }

    @Test
    void coinChange() {
        P0322CoinChange solution = new P0322CoinChange();
        assertEquals(3, solution.coinChange(new int[] {1, 2, 5}, 11));
        assertEquals(-1, solution.coinChange(new int[] {2}, 3));
        assertEquals(0, solution.coinChange(new int[] {1}, 0));
        assertEquals(2, solution.coinChange(new int[] {1, 2, 5}, 10));
    }

    @Test
    void longestIncreasingSubsequence() {
        P0300LongestIncreasingSubsequence solution = new P0300LongestIncreasingSubsequence();
        assertEquals(4, solution.lengthOfLIS(new int[] {10, 9, 2, 5, 3, 7, 101, 18}));
        assertEquals(4, solution.lengthOfLIS(new int[] {0, 1, 0, 3, 2, 3}));
        assertEquals(1, solution.lengthOfLIS(new int[] {7, 7, 7, 7}));
    }

    @Test
    void longestCommonSubsequence() {
        P1143LongestCommonSubsequence solution = new P1143LongestCommonSubsequence();
        assertEquals(3, solution.longestCommonSubsequence("abcde", "ace"));
        assertEquals(3, solution.longestCommonSubsequence("abc", "abc"));
        assertEquals(0, solution.longestCommonSubsequence("abc", "def"));
        assertEquals(0, solution.longestCommonSubsequence("", "abc"));
    }
}
