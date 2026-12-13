package com.saurabhjaju.leetcode.batch4;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.saurabhjaju.leetcode.advancedgraphs.P0332ReconstructItinerary;
import com.saurabhjaju.leetcode.advancedgraphs.P0743NetworkDelayTime;
import com.saurabhjaju.leetcode.advancedgraphs.P0778SwimInWater;
import com.saurabhjaju.leetcode.advancedgraphs.P0787CheapestFlightsWithinKStops;
import com.saurabhjaju.leetcode.advancedgraphs.P1584MinCostToConnectAllPoints;
import com.saurabhjaju.leetcode.dynamicprogramming.P0746MinCostClimbingStairs;
import com.saurabhjaju.leetcode.graphs.P0127WordLadder;
import com.saurabhjaju.leetcode.graphs.P0210CourseScheduleII;
import com.saurabhjaju.leetcode.graphs.P0684RedundantConnection;
import com.saurabhjaju.leetcode.graphs.P0994RottingOranges;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class Batch4Test {

    @Test
    void rottingOranges() {
        P0994RottingOranges s = new P0994RottingOranges();
        assertEquals(4, s.orangesRotting(new int[][] {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}));
        assertEquals(-1, s.orangesRotting(new int[][] {{2, 1, 1}, {0, 1, 1}, {1, 0, 1}}));
        assertEquals(0, s.orangesRotting(new int[][] {{0, 2}}));
        assertEquals(0, s.orangesRotting(new int[][] {{0, 0}, {0, 0}}));
    }

    @Test
    void courseScheduleII() {
        P0210CourseScheduleII s = new P0210CourseScheduleII();
        int[] order = s.findOrder(4, new int[][] {{1, 0}, {2, 0}, {3, 1}, {3, 2}});
        assertEquals(4, order.length);
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < order.length; i++) {
            pos.put(order[i], i);
        }
        assertEquals(true, pos.get(0) < pos.get(1) && pos.get(0) < pos.get(2));
        assertEquals(true, pos.get(1) < pos.get(3) && pos.get(2) < pos.get(3));
        assertArrayEquals(new int[0], s.findOrder(2, new int[][] {{1, 0}, {0, 1}}));
        assertArrayEquals(new int[] {0}, s.findOrder(1, new int[0][]));
    }

    @Test
    void redundantConnection() {
        P0684RedundantConnection s = new P0684RedundantConnection();
        assertArrayEquals(new int[] {2, 3},
                s.findRedundantConnection(new int[][] {{1, 2}, {1, 3}, {2, 3}}));
        assertArrayEquals(new int[] {1, 4},
                s.findRedundantConnection(new int[][] {{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}}));
    }

    @Test
    void wordLadder() {
        P0127WordLadder s = new P0127WordLadder();
        assertEquals(5, s.ladderLength("hit", "cog",
                List.of("hot", "dot", "dog", "lot", "log", "cog")));
        assertEquals(0, s.ladderLength("hit", "cog",
                List.of("hot", "dot", "dog", "lot", "log")));
        assertEquals(2, s.ladderLength("a", "c", List.of("a", "b", "c")));
    }

    @Test
    void networkDelayTime() {
        P0743NetworkDelayTime s = new P0743NetworkDelayTime();
        assertEquals(2, s.networkDelayTime(new int[][] {{2, 1, 1}, {2, 3, 1}, {3, 4, 1}}, 4, 2));
        assertEquals(1, s.networkDelayTime(new int[][] {{1, 2, 1}}, 2, 1));
        assertEquals(-1, s.networkDelayTime(new int[][] {{1, 2, 1}}, 2, 2));
    }

    @Test
    void minCostToConnectAllPoints() {
        P1584MinCostToConnectAllPoints s = new P1584MinCostToConnectAllPoints();
        assertEquals(20, s.minCostConnectPoints(
                new int[][] {{0, 0}, {2, 2}, {3, 10}, {5, 2}, {7, 0}}));
        assertEquals(18, s.minCostConnectPoints(new int[][] {{3, 12}, {-2, 5}, {-4, 1}}));
        assertEquals(0, s.minCostConnectPoints(new int[][] {{0, 0}}));
    }

    @Test
    void swimInWater() {
        P0778SwimInWater s = new P0778SwimInWater();
        assertEquals(3, s.swimInWater(new int[][] {{0, 2}, {1, 3}}));
        assertEquals(16, s.swimInWater(new int[][] {
            {0, 1, 2, 3, 4}, {24, 23, 22, 21, 5}, {12, 13, 14, 15, 16},
            {11, 17, 18, 19, 20}, {10, 9, 8, 7, 6}}));
        assertEquals(0, s.swimInWater(new int[][] {{0}}));
    }

    @Test
    void reconstructItinerary() {
        P0332ReconstructItinerary s = new P0332ReconstructItinerary();
        assertEquals(List.of("JFK", "MUC", "LHR", "SFO", "SJC"),
                s.findItinerary(List.of(
                        List.of("MUC", "LHR"), List.of("JFK", "MUC"),
                        List.of("SFO", "SJC"), List.of("LHR", "SFO"))));
        assertEquals(List.of("JFK", "ATL", "JFK", "SFO", "ATL", "SFO"),
                s.findItinerary(List.of(
                        List.of("JFK", "SFO"), List.of("JFK", "ATL"),
                        List.of("SFO", "ATL"), List.of("ATL", "JFK"),
                        List.of("ATL", "SFO"))));
    }

    @Test
    void cheapestFlightsWithinKStops() {
        P0787CheapestFlightsWithinKStops s = new P0787CheapestFlightsWithinKStops();
        int[][] flights = {{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}};
        assertEquals(700, s.findCheapestPrice(4, flights, 0, 3, 1));
        assertEquals(400, s.findCheapestPrice(4, flights, 0, 3, 2));
        assertEquals(-1, s.findCheapestPrice(3, new int[][] {{0, 1, 100}}, 0, 2, 1));
    }

    @Test
    void minCostClimbingStairs() {
        P0746MinCostClimbingStairs s = new P0746MinCostClimbingStairs();
        assertEquals(15, s.minCostClimbingStairs(new int[] {10, 15, 20}));
        assertEquals(6, s.minCostClimbingStairs(
                new int[] {1, 100, 1, 1, 1, 100, 1, 1, 100, 1}));
        assertEquals(1, s.minCostClimbingStairs(new int[] {1, 100}));
    }
}
