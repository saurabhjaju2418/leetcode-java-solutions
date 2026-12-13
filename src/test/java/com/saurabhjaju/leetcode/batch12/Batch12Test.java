package com.saurabhjaju.leetcode.batch12;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.backtracking.P0052NQueensII;
import com.saurabhjaju.leetcode.backtracking.P0077Combinations;
import com.saurabhjaju.leetcode.binarysearch.P0035SearchInsertPosition;
import com.saurabhjaju.leetcode.binarysearch.P0162FindPeakElement;
import com.saurabhjaju.leetcode.dynamicprogramming.P0918MaximumSumCircularSubarray;
import com.saurabhjaju.leetcode.graphs.P0399EvaluateDivision;
import com.saurabhjaju.leetcode.graphs.P0433MinimumGeneticMutation;
import com.saurabhjaju.leetcode.graphs.P0909SnakesAndLadders;
import com.saurabhjaju.leetcode.matrix.P0427ConstructQuadTree;
import com.saurabhjaju.leetcode.model.TreeNode;
import com.saurabhjaju.leetcode.trees.P0108ConvertSortedArrayToBinarySearchTree;
import java.util.List;
import org.junit.jupiter.api.Test;

class Batch12Test {

    @Test
    void evaluateDivision() {
        P0399EvaluateDivision s = new P0399EvaluateDivision();
        double[] result = s.calcEquation(
                List.of(List.of("a", "b"), List.of("b", "c")),
                new double[] {2.0, 3.0},
                List.of(List.of("a", "c"), List.of("b", "a"),
                        List.of("a", "e"), List.of("a", "a")));
        assertArrayEquals(new double[] {6.0, 0.5, -1.0, 1.0}, result, 1e-9);
    }

    @Test
    void snakesAndLadders() {
        P0909SnakesAndLadders s = new P0909SnakesAndLadders();
        int[][] board = {
            {-1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, -1, -1},
            {-1, 35, -1, -1, 13, -1},
            {-1, -1, -1, -1, -1, -1},
            {-1, 15, -1, -1, -1, -1}};
        assertEquals(4, s.snakesAndLadders(board));
        assertEquals(1, s.snakesAndLadders(new int[][] {{-1, -1}, {-1, 3}}));
    }

    @Test
    void minimumGeneticMutation() {
        P0433MinimumGeneticMutation s = new P0433MinimumGeneticMutation();
        assertEquals(1, s.minMutation("AACCGGTT", "AACCGGTA",
                new String[] {"AACCGGTA"}));
        assertEquals(2, s.minMutation("AACCGGTT", "AAACGGTA",
                new String[] {"AACCGGTA", "AACCGCTA", "AAACGGTA"}));
        assertEquals(-1, s.minMutation("AACCGGTT", "AAACGGTA",
                new String[] {"AACCGCTA"}));
    }

    @Test
    void combinations() {
        P0077Combinations s = new P0077Combinations();
        assertEquals(6, s.combine(4, 2).size());
        assertTrue(s.combine(4, 2).contains(List.of(1, 4)));
        assertEquals(List.of(List.of(1)), s.combine(1, 1));
    }

    @Test
    void nQueensII() {
        P0052NQueensII s = new P0052NQueensII();
        assertEquals(2, s.totalNQueens(4));
        assertEquals(1, s.totalNQueens(1));
        assertEquals(92, s.totalNQueens(8));
    }

    @Test
    void sortedArrayToBST() {
        P0108ConvertSortedArrayToBinarySearchTree s =
                new P0108ConvertSortedArrayToBinarySearchTree();
        TreeNode root = s.sortedArrayToBST(new int[] {-10, -3, 0, 5, 9});
        assertEquals(0, root.val);
        assertEquals(-10, root.left.val);
        assertEquals(5, root.right.val);
        assertEquals(1, s.sortedArrayToBST(new int[] {1}).val);
    }

    @Test
    void constructQuadTree() {
        P0427ConstructQuadTree s = new P0427ConstructQuadTree();
        P0427ConstructQuadTree.Node leaf =
                s.construct(new int[][] {{1, 1}, {1, 1}});
        assertTrue(leaf.isLeaf);
        assertTrue(leaf.val);
        P0427ConstructQuadTree.Node root =
                s.construct(new int[][] {{1, 1}, {0, 0}});
        assertFalse(root.isLeaf);
        assertTrue(root.topLeft.val);
        assertFalse(root.bottomLeft.val);
    }

    @Test
    void maximumSumCircularSubarray() {
        P0918MaximumSumCircularSubarray s =
                new P0918MaximumSumCircularSubarray();
        assertEquals(3, s.maxSubarraySumCircular(new int[] {1, -2, 3, -2}));
        assertEquals(10, s.maxSubarraySumCircular(new int[] {5, -3, 5}));
        assertEquals(-2, s.maxSubarraySumCircular(new int[] {-3, -2, -3}));
    }

    @Test
    void searchInsertPosition() {
        P0035SearchInsertPosition s = new P0035SearchInsertPosition();
        assertEquals(2, s.searchInsert(new int[] {1, 3, 5, 6}, 5));
        assertEquals(1, s.searchInsert(new int[] {1, 3, 5, 6}, 2));
        assertEquals(4, s.searchInsert(new int[] {1, 3, 5, 6}, 7));
        assertEquals(0, s.searchInsert(new int[] {1, 3, 5, 6}, 0));
    }

    @Test
    void findPeakElement() {
        P0162FindPeakElement s = new P0162FindPeakElement();
        assertEquals(2, s.findPeakElement(new int[] {1, 2, 3, 1}));
        int peak = s.findPeakElement(new int[] {1, 2, 1, 3, 5, 6, 4});
        assertTrue(peak == 1 || peak == 5);
        assertEquals(0, s.findPeakElement(new int[] {1}));
    }
}
