package com.saurabhjaju.leetcode.advancedgraphs;

/**
 * LeetCode 332. Reconstruct Itinerary (Hard) - Advanced Graphs
 * Problem: https://leetcode.com/problems/reconstruct-itinerary/
 *
 * Approach (original explanation):
 * This is an Eulerian trail: keep each airport's outgoing flights in a
 * min-heap so destinations come out in lexical order, walk depth-first
 * consuming tickets, and record an airport only once it has no flights
 * left. Reversing that record gives the itinerary.
 *
 * Time: O(E log E)
 * Space: O(E)
 */
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class P0332ReconstructItinerary {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> graph = new HashMap<>();
        for (List<String> ticket : tickets) {
            graph.computeIfAbsent(ticket.get(0), k -> new PriorityQueue<>()).offer(ticket.get(1));
        }
        LinkedList<String> route = new LinkedList<>();
        Deque<String> stack = new ArrayDeque<>();
        stack.push("JFK");
        while (!stack.isEmpty()) {
            String airport = stack.peek();
            PriorityQueue<String> flights = graph.get(airport);
            if (flights == null || flights.isEmpty()) {
                route.addFirst(stack.pop());
            } else {
                stack.push(flights.poll());
            }
        }
        return route;
    }
}
