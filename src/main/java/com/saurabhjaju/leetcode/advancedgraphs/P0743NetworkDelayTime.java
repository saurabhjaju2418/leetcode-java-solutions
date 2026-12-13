package com.saurabhjaju.leetcode.advancedgraphs;

/**
 * LeetCode 743. Network Delay Time (Medium) - Advanced Graphs
 * Problem: https://leetcode.com/problems/network-delay-time/
 *
 * Approach (original explanation):
 * Run Dijkstra from the source: always settle the unsettled node with the
 * smallest known travel time, then relax its outgoing edges. The signal
 * has reached everyone when the largest settled distance is known; an
 * unsettled node means some node is unreachable.
 *
 * Time: O(E log V)
 * Space: O(V + E)
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class P0743NetworkDelayTime {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] t : times) {
            graph.get(t[0]).add(new int[] {t[1], t[2]});
        }
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.offer(new int[] {k, 0});
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            if (cur[1] > dist[cur[0]]) {
                continue;
            }
            for (int[] edge : graph.get(cur[0])) {
                int nextDist = cur[1] + edge[1];
                if (nextDist < dist[edge[0]]) {
                    dist[edge[0]] = nextDist;
                    pq.offer(new int[] {edge[0], nextDist});
                }
            }
        }
        int answer = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }
            answer = Math.max(answer, dist[i]);
        }
        return answer;
    }
}
