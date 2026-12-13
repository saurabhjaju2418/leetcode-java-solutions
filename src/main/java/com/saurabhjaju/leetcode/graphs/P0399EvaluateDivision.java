package com.saurabhjaju.leetcode.graphs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


/**
 * LeetCode 399. Evaluate Division (Medium) - Graphs
 * Problem: https://leetcode.com/problems/evaluate-division/
 *
 * Approach (original explanation):
 * Treat each equation as a weighted edge between two variables, with the
 * reciprocal edge going the other way. A query answer is the product of
 * edge weights along any path between the two variables, found by DFS;
 * unknown variables or disconnected pairs give -1.
 *
 * Time: O(q * (v + e))
 * Space: O(v + e)
 */
public class P0399EvaluateDivision {
    private record Edge(String to, double weight) {
    }

    public double[] calcEquation(List<List<String>> equations,
            double[] values, List<List<String>> queries) {
        Map<String, List<Edge>> graph = new HashMap<>();
        for (int i = 0; i < equations.size(); i++) {
            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);
            graph.computeIfAbsent(a, k -> new ArrayList<>())
                    .add(new Edge(b, values[i]));
            graph.computeIfAbsent(b, k -> new ArrayList<>())
                    .add(new Edge(a, 1.0 / values[i]));
        }
        double[] answer = new double[queries.size()];
        for (int i = 0; i < queries.size(); i++) {
            String from = queries.get(i).get(0);
            String to = queries.get(i).get(1);
            if (!graph.containsKey(from) || !graph.containsKey(to)) {
                answer[i] = -1.0;
            } else {
                answer[i] = dfs(graph, from, to, new HashSet<>());
            }
        }
        return answer;
    }

    private double dfs(Map<String, List<Edge>> graph, String current,
            String target, Set<String> seen) {
        if (current.equals(target)) {
            return 1.0;
        }
        seen.add(current);
        for (Edge edge : graph.get(current)) {
            if (!seen.contains(edge.to())) {
                double rest = dfs(graph, edge.to(), target, seen);
                if (rest != -1.0) {
                    return edge.weight() * rest;
                }
            }
        }
        return -1.0;
    }
}
