package com.saurabhjaju.leetcode.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Graph node shared by the graph solutions that need adjacency lists.
 * Mirrors the node shape LeetCode uses, defined here so the
 * solutions compile and can be unit tested outside LeetCode.
 */
public class Node {
    public int val;
    public List<Node> neighbors;

    public Node() {
        this.neighbors = new ArrayList<>();
    }

    public Node(int val) {
        this.val = val;
        this.neighbors = new ArrayList<>();
    }

    public Node(int val, List<Node> neighbors) {
        this.val = val;
        this.neighbors = neighbors;
    }
}
