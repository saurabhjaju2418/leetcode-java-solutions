package com.saurabhjaju.leetcode.matrix;

/**
 * LeetCode 427. Construct Quad Tree (Medium) - Matrix
 * Problem: https://leetcode.com/problems/construct-quad-tree/
 *
 * Approach (original explanation):
 * If every cell in a square region holds the same value, one leaf node
 * represents the whole region. Otherwise split the region into its
 * four quadrants and build a child node for each, which is exactly the
 * quad-tree compression rule.
 *
 * Time: O(n^2)
 * Space: O(n^2)
 */
public class P0427ConstructQuadTree {
    /** Quad-tree node shape, as this problem needs. */
    public static class Node {
        public boolean val;
        public boolean isLeaf;
        public Node topLeft;
        public Node topRight;
        public Node bottomLeft;
        public Node bottomRight;

        public Node(boolean val, boolean isLeaf) {
            this.val = val;
            this.isLeaf = isLeaf;
        }
    }

    public Node construct(int[][] grid) {
        return build(grid, 0, 0, grid.length);
    }

    private Node build(int[][] grid, int row, int col, int size) {
        int first = grid[row][col];
        boolean uniform = true;
        for (int i = row; i < row + size && uniform; i++) {
            for (int j = col; j < col + size; j++) {
                if (grid[i][j] != first) {
                    uniform = false;
                    break;
                }
            }
        }
        if (uniform) {
            return new Node(first == 1, true);
        }
        int half = size / 2;
        Node node = new Node(true, false);
        node.topLeft = build(grid, row, col, half);
        node.topRight = build(grid, row, col + half, half);
        node.bottomLeft = build(grid, row + half, col, half);
        node.bottomRight = build(grid, row + half, col + half, half);
        return node;
    }
}
