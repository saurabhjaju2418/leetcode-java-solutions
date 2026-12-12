package com.saurabhjaju.leetcode.batch2;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.bitmanipulation.P0190ReverseBits;
import com.saurabhjaju.leetcode.bitmanipulation.P0191NumberOf1Bits;
import com.saurabhjaju.leetcode.bitmanipulation.P0268MissingNumber;
import com.saurabhjaju.leetcode.bitmanipulation.P0338CountingBits;
import com.saurabhjaju.leetcode.bitmanipulation.P0371SumOfTwoIntegers;
import com.saurabhjaju.leetcode.dynamicprogramming.P0005LongestPalindromicSubstring;
import com.saurabhjaju.leetcode.dynamicprogramming.P0053MaximumSubarray;
import com.saurabhjaju.leetcode.dynamicprogramming.P0062UniquePaths;
import com.saurabhjaju.leetcode.dynamicprogramming.P0091DecodeWays;
import com.saurabhjaju.leetcode.dynamicprogramming.P0139WordBreak;
import com.saurabhjaju.leetcode.dynamicprogramming.P0152MaximumProductSubarray;
import com.saurabhjaju.leetcode.dynamicprogramming.P0213HouseRobberII;
import com.saurabhjaju.leetcode.dynamicprogramming.P0377CombinationSumIV;
import com.saurabhjaju.leetcode.dynamicprogramming.P0647PalindromicSubstrings;
import com.saurabhjaju.leetcode.greedy.P0055JumpGame;
import java.util.List;
import org.junit.jupiter.api.Test;

class DpBitGreedyBatch2Test {

    @Test
    void maximumSubarray() {
        P0053MaximumSubarray s = new P0053MaximumSubarray();
        assertEquals(6, s.maxSubArray(new int[] {-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        assertEquals(1, s.maxSubArray(new int[] {1}));
        assertEquals(23, s.maxSubArray(new int[] {5, 4, -1, 7, 8}));
        assertEquals(-1, s.maxSubArray(new int[] {-3, -1, -2}));
    }

    @Test
    void maximumProductSubarray() {
        P0152MaximumProductSubarray s = new P0152MaximumProductSubarray();
        assertEquals(6, s.maxProduct(new int[] {2, 3, -2, 4}));
        assertEquals(0, s.maxProduct(new int[] {-2, 0, -1}));
        assertEquals(24, s.maxProduct(new int[] {-2, 3, -4}));
    }

    @Test
    void jumpGame() {
        P0055JumpGame s = new P0055JumpGame();
        assertTrue(s.canJump(new int[] {2, 3, 1, 1, 4}));
        assertFalse(s.canJump(new int[] {3, 2, 1, 0, 4}));
        assertTrue(s.canJump(new int[] {0}));
    }

    @Test
    void sumOfTwoIntegers() {
        P0371SumOfTwoIntegers s = new P0371SumOfTwoIntegers();
        assertEquals(3, s.getSum(1, 2));
        assertEquals(1, s.getSum(-2, 3));
        assertEquals(-12, s.getSum(-5, -7));
        assertEquals(0, s.getSum(0, 0));
    }

    @Test
    void numberOf1Bits() {
        P0191NumberOf1Bits s = new P0191NumberOf1Bits();
        assertEquals(3, s.hammingWeight(11));
        assertEquals(1, s.hammingWeight(128));
        assertEquals(0, s.hammingWeight(0));
        assertEquals(32, s.hammingWeight(-1));
    }

    @Test
    void countingBits() {
        P0338CountingBits s = new P0338CountingBits();
        assertArrayEquals(new int[] {0, 1, 1}, s.countBits(2));
        assertArrayEquals(new int[] {0, 1, 1, 2, 1, 2}, s.countBits(5));
        assertArrayEquals(new int[] {0}, s.countBits(0));
    }

    @Test
    void missingNumber() {
        P0268MissingNumber s = new P0268MissingNumber();
        assertEquals(2, s.missingNumber(new int[] {3, 0, 1}));
        assertEquals(2, s.missingNumber(new int[] {0, 1}));
        assertEquals(8, s.missingNumber(new int[] {9, 6, 4, 2, 3, 5, 7, 0, 1}));
        assertEquals(0, s.missingNumber(new int[] {1}));
    }

    @Test
    void reverseBits() {
        P0190ReverseBits s = new P0190ReverseBits();
        assertEquals(964176192, s.reverseBits(43261596));
        assertEquals(Integer.MIN_VALUE, s.reverseBits(1));
        assertEquals(0, s.reverseBits(0));
        assertEquals(-1, s.reverseBits(-1));
    }

    @Test
    void wordBreak() {
        P0139WordBreak s = new P0139WordBreak();
        assertTrue(s.wordBreak("leetcode", List.of("leet", "code")));
        assertTrue(s.wordBreak("applepenapple", List.of("apple", "pen")));
        assertFalse(s.wordBreak("catsandog", List.of("cats", "dog", "sand", "and", "cat")));
    }

    @Test
    void combinationSumIV() {
        P0377CombinationSumIV s = new P0377CombinationSumIV();
        assertEquals(7, s.combinationSum4(new int[] {1, 2, 3}, 4));
        assertEquals(0, s.combinationSum4(new int[] {9}, 3));
    }

    @Test
    void houseRobberII() {
        P0213HouseRobberII s = new P0213HouseRobberII();
        assertEquals(3, s.rob(new int[] {2, 3, 2}));
        assertEquals(4, s.rob(new int[] {1, 2, 3, 1}));
        assertEquals(1, s.rob(new int[] {1}));
        assertEquals(3, s.rob(new int[] {1, 2, 3}));
    }

    @Test
    void decodeWays() {
        P0091DecodeWays s = new P0091DecodeWays();
        assertEquals(2, s.numDecodings("12"));
        assertEquals(3, s.numDecodings("226"));
        assertEquals(0, s.numDecodings("06"));
        assertEquals(1, s.numDecodings("10"));
        assertEquals(0, s.numDecodings("0"));
    }

    @Test
    void uniquePaths() {
        P0062UniquePaths s = new P0062UniquePaths();
        assertEquals(28, s.uniquePaths(3, 7));
        assertEquals(3, s.uniquePaths(3, 2));
        assertEquals(1, s.uniquePaths(1, 1));
    }

    @Test
    void longestPalindromicSubstring() {
        P0005LongestPalindromicSubstring s = new P0005LongestPalindromicSubstring();
        assertEquals("bab", s.longestPalindrome("babad"));
        assertEquals("bb", s.longestPalindrome("cbbd"));
        assertEquals("a", s.longestPalindrome("a"));
    }

    @Test
    void palindromicSubstrings() {
        P0647PalindromicSubstrings s = new P0647PalindromicSubstrings();
        assertEquals(3, s.countSubstrings("abc"));
        assertEquals(6, s.countSubstrings("aaa"));
        assertEquals(1, s.countSubstrings("a"));
    }
}
