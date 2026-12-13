package com.saurabhjaju.leetcode.batch20;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.arrays.P0219ContainsDuplicateII;
import com.saurabhjaju.leetcode.arrays.P0229MajorityElementII;
import com.saurabhjaju.leetcode.bitmanipulation.P0231PowerOfTwo;
import com.saurabhjaju.leetcode.dynamicprogramming.P0221MaximalSquare;
import com.saurabhjaju.leetcode.intervals.P0218TheSkylineProblem;
import com.saurabhjaju.leetcode.mathgeometry.P0223RectangleArea;
import com.saurabhjaju.leetcode.mathgeometry.P0233NumberOfDigitOne;
import com.saurabhjaju.leetcode.slidingwindow.P0220ContainsDuplicateIII;
import com.saurabhjaju.leetcode.stack.P0225ImplementStackUsingQueues;
import com.saurabhjaju.leetcode.stack.P0232ImplementQueueUsingStacks;
import java.util.List;
import org.junit.jupiter.api.Test;

class Batch20Test {

    @Test
    void skyline() {
        P0218TheSkylineProblem s = new P0218TheSkylineProblem();
        assertEquals(
                List.of(List.of(2, 10), List.of(3, 15), List.of(7, 12),
                        List.of(12, 0), List.of(15, 10), List.of(20, 8),
                        List.of(24, 0)),
                s.getSkyline(new int[][] {
                    {2, 9, 10}, {3, 7, 15}, {5, 12, 12},
                    {15, 20, 10}, {19, 24, 8}}));
        assertEquals(List.of(List.of(0, 3), List.of(2, 0)),
                s.getSkyline(new int[][] {{0, 2, 3}}));
        assertEquals(List.of(List.of(0, 3), List.of(5, 0)),
                s.getSkyline(new int[][] {{0, 2, 3}, {2, 5, 3}}));
    }

    @Test
    void containsDuplicateII() {
        P0219ContainsDuplicateII s = new P0219ContainsDuplicateII();
        assertTrue(s.containsNearbyDuplicate(new int[] {1, 2, 3, 1}, 3));
        assertTrue(s.containsNearbyDuplicate(new int[] {1, 0, 1, 1}, 1));
        assertFalse(s.containsNearbyDuplicate(
                new int[] {1, 2, 3, 1, 2, 3}, 2));
    }

    @Test
    void containsDuplicateIII() {
        P0220ContainsDuplicateIII s = new P0220ContainsDuplicateIII();
        assertTrue(s.containsNearbyAlmostDuplicate(
                new int[] {1, 2, 3, 1}, 3, 0));
        assertFalse(s.containsNearbyAlmostDuplicate(
                new int[] {1, 5, 9, 1, 5, 9}, 2, 3));
        assertFalse(s.containsNearbyAlmostDuplicate(
                new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE}, 1, 1));
        assertTrue(s.containsNearbyAlmostDuplicate(
                new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE - 1}, 1, 1));
    }

    @Test
    void maximalSquare() {
        P0221MaximalSquare s = new P0221MaximalSquare();
        assertEquals(4, s.maximalSquare(new char[][] {
            {'1', '0', '1', '0', '0'},
            {'1', '0', '1', '1', '1'},
            {'1', '1', '1', '1', '1'},
            {'1', '0', '0', '1', '0'}}));
        assertEquals(1, s.maximalSquare(new char[][] {{'0', '1'}, {'1', '0'}}));
        assertEquals(0, s.maximalSquare(new char[][] {{'0'}}));
        assertEquals(1, s.maximalSquare(new char[][] {{'1'}}));
    }

    @Test
    void rectangleArea() {
        P0223RectangleArea s = new P0223RectangleArea();
        assertEquals(45, s.computeArea(-3, 0, 3, 4, 0, -1, 9, 2));
        assertEquals(16, s.computeArea(-2, -2, 2, 2, -2, -2, 2, 2));
        assertEquals(2, s.computeArea(0, 0, 1, 1, 2, 2, 3, 3));
    }

    @Test
    void stackUsingQueues() {
        P0225ImplementStackUsingQueues s = new P0225ImplementStackUsingQueues();
        s.push(1);
        s.push(2);
        assertEquals(2, s.top());
        assertEquals(2, s.pop());
        assertFalse(s.empty());
        assertEquals(1, s.pop());
        assertTrue(s.empty());
    }

    @Test
    void majorityElementII() {
        P0229MajorityElementII s = new P0229MajorityElementII();
        assertEquals(List.of(3), s.majorityElement(new int[] {3, 2, 3}));
        assertEquals(List.of(1), s.majorityElement(new int[] {1}));
        List<Integer> r = s.majorityElement(new int[] {1, 2});
        assertEquals(2, r.size());
        assertTrue(r.contains(1));
        assertTrue(r.contains(2));
        assertEquals(List.of(), s.majorityElement(new int[] {1, 2, 3, 4}));
    }

    @Test
    void powerOfTwo() {
        P0231PowerOfTwo s = new P0231PowerOfTwo();
        assertTrue(s.isPowerOfTwo(1));
        assertTrue(s.isPowerOfTwo(16));
        assertFalse(s.isPowerOfTwo(3));
        assertFalse(s.isPowerOfTwo(0));
        assertFalse(s.isPowerOfTwo(-16));
    }

    @Test
    void queueUsingStacks() {
        P0232ImplementQueueUsingStacks s = new P0232ImplementQueueUsingStacks();
        s.push(1);
        s.push(2);
        assertEquals(1, s.peek());
        assertEquals(1, s.pop());
        assertFalse(s.empty());
        s.push(3);
        assertEquals(2, s.pop());
        assertEquals(3, s.pop());
        assertTrue(s.empty());
    }

    @Test
    void countDigitOne() {
        P0233NumberOfDigitOne s = new P0233NumberOfDigitOne();
        assertEquals(6, s.countDigitOne(13));
        assertEquals(0, s.countDigitOne(0));
        assertEquals(1, s.countDigitOne(1));
        assertEquals(12, s.countDigitOne(20));
        assertEquals(21, s.countDigitOne(100));
    }
}
