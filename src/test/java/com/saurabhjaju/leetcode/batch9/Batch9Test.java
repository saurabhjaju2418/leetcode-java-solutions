package com.saurabhjaju.leetcode.batch9;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.arrays.P0205IsomorphicStrings;
import com.saurabhjaju.leetcode.arrays.P0290WordPattern;
import com.saurabhjaju.leetcode.arrays.P0383RansomNote;
import com.saurabhjaju.leetcode.intervals.P0228SummaryRanges;
import com.saurabhjaju.leetcode.intervals.P0452MinimumNumberOfArrowsToBurstBalloons;
import com.saurabhjaju.leetcode.matrix.P0289GameOfLife;
import com.saurabhjaju.leetcode.slidingwindow.P0030SubstringWithConcatenationOfAllWords;
import com.saurabhjaju.leetcode.slidingwindow.P0209MinimumSizeSubarraySum;
import com.saurabhjaju.leetcode.stack.P0071SimplifyPath;
import com.saurabhjaju.leetcode.twopointers.P0392IsSubsequence;
import java.util.List;
import org.junit.jupiter.api.Test;

class Batch9Test {

    @Test
    void isSubsequence() {
        P0392IsSubsequence s = new P0392IsSubsequence();
        assertTrue(s.isSubsequence("abc", "ahbgdc"));
        assertFalse(s.isSubsequence("axc", "ahbgdc"));
        assertTrue(s.isSubsequence("", "anything"));
    }

    @Test
    void minimumSizeSubarraySum() {
        P0209MinimumSizeSubarraySum s = new P0209MinimumSizeSubarraySum();
        assertEquals(2, s.minSubArrayLen(7, new int[] {2, 3, 1, 2, 4, 3}));
        assertEquals(1, s.minSubArrayLen(4, new int[] {1, 4, 4}));
        assertEquals(0, s.minSubArrayLen(11, new int[] {1, 1, 1, 1}));
    }

    @Test
    void substringWithConcatenation() {
        P0030SubstringWithConcatenationOfAllWords s =
                new P0030SubstringWithConcatenationOfAllWords();
        assertEquals(List.of(0, 9),
                s.findSubstring("barfoothefoobarman", new String[] {"foo", "bar"}));
        assertEquals(List.of(),
                s.findSubstring("wordgoodgoodgoodbestword",
                        new String[] {"word", "good", "best", "word"}));
        assertEquals(List.of(6, 9, 12),
                s.findSubstring("barfoofoobarthefoobarman",
                        new String[] {"bar", "foo", "the"}));
    }

    @Test
    void gameOfLife() {
        int[][] board = {{0, 1, 0}, {0, 0, 1}, {1, 1, 1}, {0, 0, 0}};
        new P0289GameOfLife().gameOfLife(board);
        assertArrayEquals(new int[] {0, 0, 0}, board[0]);
        assertArrayEquals(new int[] {1, 0, 1}, board[1]);
        assertArrayEquals(new int[] {0, 1, 1}, board[2]);
        assertArrayEquals(new int[] {0, 1, 0}, board[3]);
    }

    @Test
    void ransomNote() {
        P0383RansomNote s = new P0383RansomNote();
        assertFalse(s.canConstruct("a", "b"));
        assertFalse(s.canConstruct("aa", "ab"));
        assertTrue(s.canConstruct("aa", "aab"));
    }

    @Test
    void isomorphicStrings() {
        P0205IsomorphicStrings s = new P0205IsomorphicStrings();
        assertTrue(s.isIsomorphic("egg", "add"));
        assertFalse(s.isIsomorphic("foo", "bar"));
        assertTrue(s.isIsomorphic("paper", "title"));
        assertFalse(s.isIsomorphic("badc", "baba"));
    }

    @Test
    void wordPattern() {
        P0290WordPattern s = new P0290WordPattern();
        assertTrue(s.wordPattern("abba", "dog cat cat dog"));
        assertFalse(s.wordPattern("abba", "dog cat cat fish"));
        assertFalse(s.wordPattern("aaaa", "dog cat cat dog"));
        assertFalse(s.wordPattern("abba", "dog dog dog dog"));
    }

    @Test
    void summaryRanges() {
        P0228SummaryRanges s = new P0228SummaryRanges();
        assertEquals(List.of("0->2", "4->5", "7"),
                s.summaryRanges(new int[] {0, 1, 2, 4, 5, 7}));
        assertEquals(List.of("0", "2->4", "6", "8->9"),
                s.summaryRanges(new int[] {0, 2, 3, 4, 6, 8, 9}));
        assertEquals(List.of(), s.summaryRanges(new int[] {}));
    }

    @Test
    void minimumArrows() {
        P0452MinimumNumberOfArrowsToBurstBalloons s =
                new P0452MinimumNumberOfArrowsToBurstBalloons();
        assertEquals(2, s.findMinArrowShots(
                new int[][] {{10, 16}, {2, 8}, {1, 6}, {7, 12}}));
        assertEquals(4, s.findMinArrowShots(
                new int[][] {{1, 2}, {3, 4}, {5, 6}, {7, 8}}));
        assertEquals(2, s.findMinArrowShots(
                new int[][] {{1, 2}, {2, 3}, {3, 4}, {4, 5}}));
    }

    @Test
    void simplifyPath() {
        P0071SimplifyPath s = new P0071SimplifyPath();
        assertEquals("/home", s.simplifyPath("/home/"));
        assertEquals("/home/foo", s.simplifyPath("/home//foo/"));
        assertEquals("/home/user/Pictures",
                s.simplifyPath("/home/user/Documents/../Pictures"));
        assertEquals("/", s.simplifyPath("/../"));
        assertEquals("/.../b/d", s.simplifyPath("/.../a/../b/c/../d/./"));
    }
}
