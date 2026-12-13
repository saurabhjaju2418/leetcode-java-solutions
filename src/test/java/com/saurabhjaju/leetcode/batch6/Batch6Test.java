package com.saurabhjaju.leetcode.batch6;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.greedy.P0045JumpGameII;
import com.saurabhjaju.leetcode.greedy.P0134GasStation;
import com.saurabhjaju.leetcode.greedy.P0678ValidParenthesisString;
import com.saurabhjaju.leetcode.greedy.P0763PartitionLabels;
import com.saurabhjaju.leetcode.greedy.P0846HandOfStraights;
import com.saurabhjaju.leetcode.greedy.P1899MergeTripletsToFormTargetTriplet;
import com.saurabhjaju.leetcode.intervals.P1851MinimumIntervalToIncludeEachQuery;
import com.saurabhjaju.leetcode.mathgeometry.P0050PowXN;
import com.saurabhjaju.leetcode.mathgeometry.P0066PlusOne;
import com.saurabhjaju.leetcode.mathgeometry.P0202HappyNumber;
import java.util.List;
import org.junit.jupiter.api.Test;

class Batch6Test {

    @Test
    void jumpGameII() {
        P0045JumpGameII s = new P0045JumpGameII();
        assertEquals(2, s.jump(new int[] {2, 3, 1, 1, 4}));
        assertEquals(2, s.jump(new int[] {2, 3, 0, 1, 4}));
        assertEquals(0, s.jump(new int[] {0}));
        assertEquals(1, s.jump(new int[] {1, 1}));
    }

    @Test
    void gasStation() {
        P0134GasStation s = new P0134GasStation();
        assertEquals(3, s.canCompleteCircuit(
                new int[] {1, 2, 3, 4, 5}, new int[] {3, 4, 5, 1, 2}));
        assertEquals(-1, s.canCompleteCircuit(
                new int[] {2, 3, 4}, new int[] {3, 4, 3}));
        assertEquals(0, s.canCompleteCircuit(new int[] {5}, new int[] {4}));
    }

    @Test
    void handOfStraights() {
        P0846HandOfStraights s = new P0846HandOfStraights();
        assertTrue(s.isNStraightHand(new int[] {1, 2, 3, 6, 2, 3, 4, 7, 8}, 3));
        assertFalse(s.isNStraightHand(new int[] {1, 2, 3, 4, 5}, 4));
        assertFalse(s.isNStraightHand(new int[] {1, 2, 4}, 3));
        assertTrue(s.isNStraightHand(new int[] {8, 10, 12}, 1));
    }

    @Test
    void mergeTriplets() {
        P1899MergeTripletsToFormTargetTriplet s =
                new P1899MergeTripletsToFormTargetTriplet();
        assertTrue(s.mergeTriplets(
                new int[][] {{2, 5, 3}, {1, 8, 4}, {1, 7, 5}},
                new int[] {2, 7, 5}));
        assertFalse(s.mergeTriplets(
                new int[][] {{3, 4, 5}, {4, 5, 6}}, new int[] {3, 2, 5}));
        assertTrue(s.mergeTriplets(
                new int[][] {{1, 1, 1}}, new int[] {1, 1, 1}));
    }

    @Test
    void partitionLabels() {
        P0763PartitionLabels s = new P0763PartitionLabels();
        assertEquals(List.of(9, 7, 8), s.partitionLabels("ababcbacadefegdehijhklij"));
        assertEquals(List.of(10), s.partitionLabels("eccbbbbdec"));
        assertEquals(List.of(1, 1, 1), s.partitionLabels("abc"));
    }

    @Test
    void validParenthesisString() {
        P0678ValidParenthesisString s = new P0678ValidParenthesisString();
        assertTrue(s.checkValidString("()"));
        assertTrue(s.checkValidString("(*)"));
        assertTrue(s.checkValidString("(*))"));
        assertFalse(s.checkValidString(")("));
        assertFalse(s.checkValidString("((("));
        assertTrue(s.checkValidString(""));
    }

    @Test
    void minimumInterval() {
        P1851MinimumIntervalToIncludeEachQuery s =
                new P1851MinimumIntervalToIncludeEachQuery();
        assertArrayEquals(new int[] {3, 3, 1, 4}, s.minInterval(
                new int[][] {{1, 4}, {2, 4}, {3, 6}, {4, 4}},
                new int[] {2, 3, 4, 5}));
        assertArrayEquals(new int[] {-1, -1}, s.minInterval(
                new int[][] {{2, 3}}, new int[] {1, 5}));
        assertArrayEquals(new int[] {1}, s.minInterval(
                new int[][] {{1, 1}}, new int[] {1}));
    }

    @Test
    void happyNumber() {
        P0202HappyNumber s = new P0202HappyNumber();
        assertTrue(s.isHappy(19));
        assertFalse(s.isHappy(2));
        assertTrue(s.isHappy(1));
        assertTrue(s.isHappy(7));
    }

    @Test
    void plusOne() {
        P0066PlusOne s = new P0066PlusOne();
        assertArrayEquals(new int[] {1, 2, 4}, s.plusOne(new int[] {1, 2, 3}));
        assertArrayEquals(new int[] {4, 3, 2, 2}, s.plusOne(new int[] {4, 3, 2, 1}));
        assertArrayEquals(new int[] {1, 0, 0}, s.plusOne(new int[] {9, 9}));
        assertArrayEquals(new int[] {1}, s.plusOne(new int[] {0}));
    }

    @Test
    void powXN() {
        P0050PowXN s = new P0050PowXN();
        assertEquals(1024.0, s.myPow(2.0, 10), 1e-9);
        assertEquals(9.261, s.myPow(2.1, 3), 1e-9);
        assertEquals(0.25, s.myPow(2.0, -2), 1e-9);
        assertEquals(1.0, s.myPow(5.0, 0), 1e-9);
    }
}
