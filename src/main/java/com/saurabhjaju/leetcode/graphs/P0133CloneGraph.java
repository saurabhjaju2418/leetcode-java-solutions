package com.saurabhjaju.leetcode.graphs;

import com.saurabhjaju.leetcode.model.Node;
import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 133. Clone Graph (Medium) - Graphs
 * Problem: https://leetcode.com/problems/clone-graph/
 *
 * Approach (original explanation):
 * Copy each node the first time it is seen and remember the copy in a map keyed by the
 * original. Neighbours are then wired to their copies, recursing only for nodes not yet
 * copied, which also handles cycles.
 *
 * Time: O(V + E)
 * Space: O(V)
 */
public class P0133CloneGraph {
    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }
        return clone(node, new HashMap<>());
    }

    private Node clone(Node node, Map<Node, Node> copies) {
        Node existing = copies.get(node);
        if (existing != null) {
            return existing;
        }
        Node copy = new Node(node.val);
        copies.put(node, copy);
        for (Node neighbour : node.neighbors) {
            copy.neighbors.add(clone(neighbour, copies));
        }
        return copy;
    }
}
