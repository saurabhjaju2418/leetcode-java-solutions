package com.saurabhjaju.leetcode.batch3;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.binarysearch.P0004MedianOfTwoSortedArrays;
import com.saurabhjaju.leetcode.graphs.P0130SurroundedRegions;
import com.saurabhjaju.leetcode.graphs.P0695MaxAreaOfIsland;
import com.saurabhjaju.leetcode.heap.P0355DesignTwitter;
import com.saurabhjaju.leetcode.linkedlist.P0025ReverseNodesInKGroup;
import com.saurabhjaju.leetcode.linkedlist.P0138CopyListWithRandomPointer;
import com.saurabhjaju.leetcode.linkedlist.P0146LruCache;
import com.saurabhjaju.leetcode.linkedlist.P0287FindTheDuplicateNumber;
import com.saurabhjaju.leetcode.model.ListNode;
import com.saurabhjaju.leetcode.slidingwindow.P0239SlidingWindowMaximum;
import com.saurabhjaju.leetcode.slidingwindow.P0567PermutationInString;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class Batch3Test {

    @Test
    void permutationInString() {
        P0567PermutationInString s = new P0567PermutationInString();
        assertTrue(s.checkInclusion("ab", "eidbaooo"));
        assertFalse(s.checkInclusion("ab", "eidboaoo"));
        assertTrue(s.checkInclusion("a", "a"));
        assertFalse(s.checkInclusion("abc", "ab"));
    }

    @Test
    void slidingWindowMaximum() {
        P0239SlidingWindowMaximum s = new P0239SlidingWindowMaximum();
        assertArrayEquals(new int[] {3, 3, 5, 5, 6, 7},
                s.maxSlidingWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3));
        assertArrayEquals(new int[] {1}, s.maxSlidingWindow(new int[] {1}, 1));
        assertArrayEquals(new int[] {9, 9}, s.maxSlidingWindow(new int[] {9, 9, 8}, 2));
    }

    @Test
    void medianOfTwoSortedArrays() {
        P0004MedianOfTwoSortedArrays s = new P0004MedianOfTwoSortedArrays();
        assertEquals(2.0, s.findMedianSortedArrays(new int[] {1, 3}, new int[] {2}));
        assertEquals(2.5, s.findMedianSortedArrays(new int[] {1, 2}, new int[] {3, 4}));
        assertEquals(1.0, s.findMedianSortedArrays(new int[] {}, new int[] {1}));
        assertEquals(-0.5, s.findMedianSortedArrays(new int[] {-2, -1}, new int[] {0, 1}));
    }

    @Test
    void copyListWithRandomPointer() {
        P0138CopyListWithRandomPointer.Node a = new P0138CopyListWithRandomPointer.Node(7);
        P0138CopyListWithRandomPointer.Node b = new P0138CopyListWithRandomPointer.Node(13);
        P0138CopyListWithRandomPointer.Node c = new P0138CopyListWithRandomPointer.Node(11);
        a.next = b;
        b.next = c;
        b.random = a;
        c.random = c;
        P0138CopyListWithRandomPointer.Node copy =
                new P0138CopyListWithRandomPointer().copyRandomList(a);
        assertNotSame(a, copy);
        assertEquals(7, copy.val);
        assertEquals(13, copy.next.val);
        assertEquals(copy, copy.next.random);
        assertEquals(copy.next.next, copy.next.next.random);
        assertNull(copy.random);
        assertNull(new P0138CopyListWithRandomPointer().copyRandomList(null));
    }

    @Test
    void findDuplicate() {
        P0287FindTheDuplicateNumber s = new P0287FindTheDuplicateNumber();
        assertEquals(2, s.findDuplicate(new int[] {1, 3, 4, 2, 2}));
        assertEquals(3, s.findDuplicate(new int[] {3, 1, 3, 4, 2}));
        assertEquals(1, s.findDuplicate(new int[] {1, 1}));
    }

    @Test
    void lruCache() {
        P0146LruCache cache = new P0146LruCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        assertEquals(1, cache.get(1));
        cache.put(3, 3);
        assertEquals(-1, cache.get(2));
        cache.put(4, 4);
        assertEquals(-1, cache.get(1));
        assertEquals(3, cache.get(3));
        assertEquals(4, cache.get(4));
        cache.put(3, 30);
        assertEquals(30, cache.get(3));
    }

    private static ListNode listOf(int... values) {
        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        for (int v : values) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    private static int[] toArray(ListNode head) {
        List<Integer> values = new ArrayList<>();
        for (ListNode n = head; n != null; n = n.next) {
            values.add(n.val);
        }
        return values.stream().mapToInt(Integer::intValue).toArray();
    }

    @Test
    void reverseNodesInKGroup() {
        P0025ReverseNodesInKGroup s = new P0025ReverseNodesInKGroup();
        assertArrayEquals(new int[] {2, 1, 4, 3, 5},
                toArray(s.reverseKGroup(listOf(1, 2, 3, 4, 5), 2)));
        assertArrayEquals(new int[] {3, 2, 1, 4, 5},
                toArray(s.reverseKGroup(listOf(1, 2, 3, 4, 5), 3)));
        assertArrayEquals(new int[] {1, 2, 3},
                toArray(s.reverseKGroup(listOf(1, 2, 3), 1)));
    }

    @Test
    void designTwitter() {
        P0355DesignTwitter twitter = new P0355DesignTwitter();
        twitter.postTweet(1, 5);
        assertEquals(List.of(5), twitter.getNewsFeed(1));
        twitter.follow(1, 2);
        twitter.postTweet(2, 6);
        assertEquals(List.of(6, 5), twitter.getNewsFeed(1));
        twitter.unfollow(1, 2);
        assertEquals(List.of(5), twitter.getNewsFeed(1));
        assertEquals(List.of(), twitter.getNewsFeed(99));
    }

    @Test
    void maxAreaOfIsland() {
        P0695MaxAreaOfIsland s = new P0695MaxAreaOfIsland();
        int[][] grid = {
            {0, 0, 1, 0, 0},
            {1, 1, 1, 0, 0},
            {0, 0, 0, 0, 1}
        };
        assertEquals(4, s.maxAreaOfIsland(grid));
        assertEquals(0, s.maxAreaOfIsland(new int[][] {{0, 0}, {0, 0}}));
        assertEquals(1, s.maxAreaOfIsland(new int[][] {{1}}));
    }

    @Test
    void surroundedRegions() {
        char[][] board = {
            {'X', 'X', 'X', 'X'},
            {'X', 'O', 'O', 'X'},
            {'X', 'X', 'O', 'X'},
            {'X', 'O', 'X', 'X'}
        };
        new P0130SurroundedRegions().solve(board);
        assertArrayEquals(new char[] {'X', 'X', 'X', 'X'}, board[0]);
        assertArrayEquals(new char[] {'X', 'X', 'X', 'X'}, board[1]);
        assertArrayEquals(new char[] {'X', 'X', 'X', 'X'}, board[2]);
        assertArrayEquals(new char[] {'X', 'O', 'X', 'X'}, board[3]);
    }
}
