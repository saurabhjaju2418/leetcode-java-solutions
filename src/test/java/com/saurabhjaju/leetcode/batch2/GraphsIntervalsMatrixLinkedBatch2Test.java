package com.saurabhjaju.leetcode.batch2;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.graphs.P0133CloneGraph;
import com.saurabhjaju.leetcode.graphs.P0417PacificAtlanticWaterFlow;
import com.saurabhjaju.leetcode.intervals.P0056MergeIntervals;
import com.saurabhjaju.leetcode.intervals.P0057InsertInterval;
import com.saurabhjaju.leetcode.intervals.P0435NonOverlappingIntervals;
import com.saurabhjaju.leetcode.linkedlist.P0023MergeKSortedLists;
import com.saurabhjaju.leetcode.linkedlist.P0143ReorderList;
import com.saurabhjaju.leetcode.matrix.P0048RotateImage;
import com.saurabhjaju.leetcode.matrix.P0054SpiralMatrix;
import com.saurabhjaju.leetcode.matrix.P0073SetMatrixZeroes;
import com.saurabhjaju.leetcode.matrix.P0079WordSearch;
import com.saurabhjaju.leetcode.model.ListNode;
import com.saurabhjaju.leetcode.model.Node;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class GraphsIntervalsMatrixLinkedBatch2Test {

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
    void cloneGraphDeepCopies() {
        Node one = new Node(1);
        Node two = new Node(2);
        Node three = new Node(3);
        Node four = new Node(4);
        one.neighbors.addAll(List.of(two, four));
        two.neighbors.addAll(List.of(one, three));
        three.neighbors.addAll(List.of(two, four));
        four.neighbors.addAll(List.of(one, three));

        Node copy = new P0133CloneGraph().cloneGraph(one);
        assertNotSame(one, copy);
        assertEquals(1, copy.val);
        assertEquals(2, copy.neighbors.size());
        assertEquals(2, copy.neighbors.get(0).val);
        assertNotSame(two, copy.neighbors.get(0));
        // cycle back to the copy of node 1, not the original
        assertEquals(copy, copy.neighbors.get(0).neighbors.get(0));
        copy.val = 99;
        assertEquals(1, one.val);
        assertNull(new P0133CloneGraph().cloneGraph(null));
    }

    @Test
    void pacificAtlantic() {
        int[][] heights = {
            {1, 2, 2, 3, 5},
            {3, 2, 3, 4, 4},
            {2, 4, 5, 3, 1},
            {6, 7, 1, 4, 5},
            {5, 1, 1, 2, 4}
        };
        assertEquals(
                List.of(List.of(0, 4), List.of(1, 3), List.of(1, 4), List.of(2, 2),
                        List.of(3, 0), List.of(3, 1), List.of(4, 0)),
                new P0417PacificAtlanticWaterFlow().pacificAtlantic(heights));
        assertEquals(List.of(List.of(0, 0)),
                new P0417PacificAtlanticWaterFlow().pacificAtlantic(new int[][] {{1}}));
    }

    @Test
    void insertInterval() {
        P0057InsertInterval s = new P0057InsertInterval();
        assertArrayEquals(new int[][] {{1, 5}, {6, 9}},
                s.insert(new int[][] {{1, 3}, {6, 9}}, new int[] {2, 5}));
        assertArrayEquals(new int[][] {{5, 7}},
                s.insert(new int[][] {}, new int[] {5, 7}));
        assertArrayEquals(new int[][] {{1, 5}},
                s.insert(new int[][] {{1, 5}}, new int[] {2, 3}));
        assertArrayEquals(new int[][] {{1, 2}, {3, 10}, {12, 16}},
                s.insert(new int[][] {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}},
                        new int[] {4, 8}));
    }

    @Test
    void mergeIntervals() {
        P0056MergeIntervals s = new P0056MergeIntervals();
        assertArrayEquals(new int[][] {{1, 6}, {8, 10}, {15, 18}},
                s.merge(new int[][] {{1, 3}, {2, 6}, {8, 10}, {15, 18}}));
        assertArrayEquals(new int[][] {{1, 5}},
                s.merge(new int[][] {{1, 4}, {4, 5}}));
    }

    @Test
    void nonOverlappingIntervals() {
        P0435NonOverlappingIntervals s = new P0435NonOverlappingIntervals();
        assertEquals(1, s.eraseOverlapIntervals(
                new int[][] {{1, 2}, {2, 3}, {3, 4}, {1, 3}}));
        assertEquals(2, s.eraseOverlapIntervals(
                new int[][] {{1, 2}, {1, 2}, {1, 2}}));
        assertEquals(0, s.eraseOverlapIntervals(new int[][] {{1, 2}, {2, 3}}));
    }

    @Test
    void mergeKSortedLists() {
        P0023MergeKSortedLists s = new P0023MergeKSortedLists();
        ListNode merged = s.mergeKLists(new ListNode[] {
            listOf(1, 4, 5), listOf(1, 3, 4), listOf(2, 6)});
        assertArrayEquals(new int[] {1, 1, 2, 3, 4, 4, 5, 6}, toArray(merged));
        assertNull(s.mergeKLists(new ListNode[] {}));
        assertNull(s.mergeKLists(new ListNode[] {null}));
    }

    @Test
    void reorderList() {
        ListNode even = listOf(1, 2, 3, 4);
        new P0143ReorderList().reorderList(even);
        assertArrayEquals(new int[] {1, 4, 2, 3}, toArray(even));
        ListNode odd = listOf(1, 2, 3, 4, 5);
        new P0143ReorderList().reorderList(odd);
        assertArrayEquals(new int[] {1, 5, 2, 4, 3}, toArray(odd));
    }

    @Test
    void setMatrixZeroes() {
        int[][] matrix = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        new P0073SetMatrixZeroes().setZeroes(matrix);
        assertArrayEquals(new int[][] {{1, 0, 1}, {0, 0, 0}, {1, 0, 1}}, matrix);
        int[][] firstRow = {{0, 1}, {1, 1}};
        new P0073SetMatrixZeroes().setZeroes(firstRow);
        assertArrayEquals(new int[][] {{0, 0}, {0, 1}}, firstRow);
    }

    @Test
    void spiralMatrix() {
        P0054SpiralMatrix s = new P0054SpiralMatrix();
        assertEquals(List.of(1, 2, 3, 6, 9, 8, 7, 4, 5),
                s.spiralOrder(new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));
        assertEquals(List.of(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7),
                s.spiralOrder(new int[][] {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}}));
    }

    @Test
    void rotateImage() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        new P0048RotateImage().rotate(matrix);
        assertArrayEquals(new int[][] {{7, 4, 1}, {8, 5, 2}, {9, 6, 3}}, matrix);
    }

    @Test
    void wordSearch() {
        char[][] board = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
        P0079WordSearch s = new P0079WordSearch();
        assertTrue(s.exist(board, "ABCCED"));
        assertTrue(s.exist(board, "SEE"));
        assertFalse(s.exist(board, "ABCB"));
    }
}
