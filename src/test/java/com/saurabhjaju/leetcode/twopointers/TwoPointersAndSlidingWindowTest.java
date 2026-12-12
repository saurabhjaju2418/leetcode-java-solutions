
package com.saurabhjaju.leetcode.twopointers;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.slidingwindow.P0003LongestSubstringWithoutRepeatingCharacters;
import com.saurabhjaju.leetcode.slidingwindow.P0076MinimumWindowSubstring;
import com.saurabhjaju.leetcode.slidingwindow.P0121BestTimeToBuyAndSellStock;
import com.saurabhjaju.leetcode.slidingwindow.P0424LongestRepeatingCharacterReplacement;
import java.util.List;
import org.junit.jupiter.api.Test;

class TwoPointersAndSlidingWindowTest {

    @Test
    void validPalindromeSkipsNonAlphanumeric() {
        P0125ValidPalindrome solution = new P0125ValidPalindrome();
        assertTrue(solution.isPalindrome("A man, a plan, a canal: Panama"));
        assertFalse(solution.isPalindrome("race a car"));
        assertTrue(solution.isPalindrome(" "));
    }

    @Test
    void twoSumIIUsesOneBasedIndices() {
        assertArrayEquals(new int[] {1, 2},
                new P0167TwoSumII().twoSum(new int[] {2, 7, 11, 15}, 9));
        assertArrayEquals(new int[] {1, 3},
                new P0167TwoSumII().twoSum(new int[] {2, 3, 4}, 6));
    }

    @Test
    void threeSumFindsUniqueTriplets() {
        assertEquals(List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)),
                new P0015ThreeSum().threeSum(new int[] {-1, 0, 1, 2, -1, -4}));
        assertEquals(List.of(), new P0015ThreeSum().threeSum(new int[] {0, 1, 1}));
        assertEquals(List.of(List.of(0, 0, 0)), new P0015ThreeSum().threeSum(new int[] {0, 0, 0}));
    }

    @Test
    void containerAndRainWater() {
        assertEquals(49, new P0011ContainerWithMostWater()
                .maxArea(new int[] {1, 8, 6, 2, 5, 4, 8, 3, 7}));
        assertEquals(6, new P0042TrappingRainWater()
                .trap(new int[] {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));
        assertEquals(9, new P0042TrappingRainWater()
                .trap(new int[] {4, 2, 0, 3, 2, 5}));
        assertEquals(0, new P0042TrappingRainWater().trap(new int[] {1, 2, 3}));
    }

    @Test
    void stockProfitNeverNegative() {
        P0121BestTimeToBuyAndSellStock solution = new P0121BestTimeToBuyAndSellStock();
        assertEquals(5, solution.maxProfit(new int[] {7, 1, 5, 3, 6, 4}));
        assertEquals(0, solution.maxProfit(new int[] {7, 6, 4, 3, 1}));
    }

    @Test
    void slidingWindowBasics() {
        P0003LongestSubstringWithoutRepeatingCharacters longest =
                new P0003LongestSubstringWithoutRepeatingCharacters();
        assertEquals(3, longest.lengthOfLongestSubstring("abcabcbb"));
        assertEquals(1, longest.lengthOfLongestSubstring("bbbbb"));
        assertEquals(3, longest.lengthOfLongestSubstring("pwwkew"));
        assertEquals(0, longest.lengthOfLongestSubstring(""));

        P0424LongestRepeatingCharacterReplacement replacement =
                new P0424LongestRepeatingCharacterReplacement();
        assertEquals(4, replacement.characterReplacement("ABAB", 2));
        assertEquals(4, replacement.characterReplacement("AABABBA", 1));
    }

    @Test
    void minimumWindowSubstring() {
        P0076MinimumWindowSubstring solution = new P0076MinimumWindowSubstring();
        assertEquals("BANC", solution.minWindow("ADOBECODEBANC", "ABC"));
        assertEquals("a", solution.minWindow("a", "a"));
        assertEquals("", solution.minWindow("a", "aa"));
        assertEquals("ba", solution.minWindow("bba", "ab"));
    }
}
