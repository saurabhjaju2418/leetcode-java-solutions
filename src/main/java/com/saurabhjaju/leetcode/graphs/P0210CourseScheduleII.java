package com.saurabhjaju.leetcode.graphs;

/**
 * LeetCode 210. Course Schedule II (Medium) - Graphs
 * Problem: https://leetcode.com/problems/course-schedule-ii/
 *
 * Approach (original explanation):
 * Build the prerequisite graph and repeatedly take any course whose
 * prerequisites are all already taken (Kahn's algorithm). If every course
 * gets taken, the order we took them in is valid; if we get stuck, the
 * remaining courses form a cycle and no order exists.
 *
 * Time: O(V + E)
 * Space: O(V + E)
 */
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class P0210CourseScheduleII {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];
        for (int[] pre : prerequisites) {
            graph.get(pre[1]).add(pre[0]);
            indegree[pre[0]]++;
        }
        Queue<Integer> ready = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                ready.offer(i);
            }
        }
        int[] order = new int[numCourses];
        int taken = 0;
        while (!ready.isEmpty()) {
            int course = ready.poll();
            order[taken++] = course;
            for (int next : graph.get(course)) {
                if (--indegree[next] == 0) {
                    ready.offer(next);
                }
            }
        }
        return taken == numCourses ? order : new int[0];
    }
}
