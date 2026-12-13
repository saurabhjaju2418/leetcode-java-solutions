package com.saurabhjaju.leetcode.batch5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.dynamicprogramming.P0010RegularExpressionMatching;
import com.saurabhjaju.leetcode.dynamicprogramming.P0072EditDistance;
import com.saurabhjaju.leetcode.dynamicprogramming.P0097InterleavingString;
import com.saurabhjaju.leetcode.dynamicprogramming.P0115DistinctSubsequences;
import com.saurabhjaju.leetcode.dynamicprogramming.P0309BestTimeToBuyAndSellStockWithCooldown;
import com.saurabhjaju.leetcode.dynamicprogramming.P0312BurstBalloons;
import com.saurabhjaju.leetcode.dynamicprogramming.P0329LongestIncreasingPathInAMatrix;
import com.saurabhjaju.leetcode.dynamicprogramming.P0416PartitionEqualSubsetSum;
import com.saurabhjaju.leetcode.dynamicprogramming.P0494TargetSum;
import com.saurabhjaju.leetcode.dynamicprogramming.P0518CoinChangeII;
import org.junit.jupiter.api.Test;

class Batch5Test {

    @Test
    void partitionEqualSubsetSum() {
        P0416PartitionEqualSubsetSum s = new P0416PartitionEqualSubsetSum();
        assertTrue(s.canPartition(new int[] {1, 5, 11, 5}));
        assertFalse(s.canPartition(new int[] {1, 2, 3, 5}));
        assertTrue(s.canPartition(new int[] {1, 1}));
        assertFalse(s.canPartition(new int[] {2}));
    }

    @Test
    void stockWithCooldown() {
        P0309BestTimeToBuyAndSellStockWithCooldown s =
                new P0309BestTimeToBuyAndSellStockWithCooldown();
        assertEquals(3, s.maxProfit(new int[] {1, 2, 3, 0, 2}));
        assertEquals(0, s.maxProfit(new int[] {1}));
        assertEquals(3, s.maxProfit(new int[] {2, 1, 4}));
    }

    @Test
    void coinChangeII() {
        P0518CoinChangeII s = new P0518CoinChangeII();
        assertEquals(4, s.change(5, new int[] {1, 2, 5}));
        assertEquals(0, s.change(3, new int[] {2}));
        assertEquals(1, s.change(10, new int[] {10}));
    }

    @Test
    void targetSum() {
        P0494TargetSum s = new P0494TargetSum();
        assertEquals(5, s.findTargetSumWays(new int[] {1, 1, 1, 1, 1}, 3));
        assertEquals(1, s.findTargetSumWays(new int[] {1}, 1));
        assertEquals(0, s.findTargetSumWays(new int[] {1}, 2));
    }

    @Test
    void interleavingString() {
        P0097InterleavingString s = new P0097InterleavingString();
        assertTrue(s.isInterleave("aabcc", "dbbca", "aadbbcbcac"));
        assertFalse(s.isInterleave("aabcc", "dbbca", "aadbbbaccc"));
        assertTrue(s.isInterleave("", "", ""));
    }

    @Test
    void longestIncreasingPath() {
        P0329LongestIncreasingPathInAMatrix s = new P0329LongestIncreasingPathInAMatrix();
        assertEquals(4, s.longestIncreasingPath(
                new int[][] {{9, 9, 4}, {6, 6, 8}, {2, 1, 1}}));
        assertEquals(4, s.longestIncreasingPath(
                new int[][] {{3, 4, 5}, {3, 2, 6}, {2, 2, 1}}));
        assertEquals(1, s.longestIncreasingPath(new int[][] {{1}}));
    }

    @Test
    void distinctSubsequences() {
        P0115DistinctSubsequences s = new P0115DistinctSubsequences();
        assertEquals(3, s.numDistinct("rabbbit", "rabbit"));
        assertEquals(5, s.numDistinct("babgbag", "bag"));
    }

    @Test
    void editDistance() {
        P0072EditDistance s = new P0072EditDistance();
        assertEquals(3, s.minDistance("horse", "ros"));
        assertEquals(5, s.minDistance("intention", "execution"));
        assertEquals(0, s.minDistance("", ""));
    }

    @Test
    void burstBalloons() {
        P0312BurstBalloons s = new P0312BurstBalloons();
        assertEquals(167, s.maxCoins(new int[] {3, 1, 5, 8}));
        assertEquals(10, s.maxCoins(new int[] {1, 5}));
    }

    @Test
    void regularExpressionMatching() {
        P0010RegularExpressionMatching s = new P0010RegularExpressionMatching();
        assertFalse(s.isMatch("aa", "a"));
        assertTrue(s.isMatch("aa", "a*"));
        assertTrue(s.isMatch("ab", ".*"));
        assertTrue(s.isMatch("aab", "c*a*b"));
        assertFalse(s.isMatch("mississippi", "mis*is*p*."));
    }
}
