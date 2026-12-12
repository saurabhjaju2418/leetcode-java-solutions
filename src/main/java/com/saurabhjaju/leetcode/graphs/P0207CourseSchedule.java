package com.saurabhjaju.leetcode.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 207. Course Schedule (Medium) - Graphs
 * Problem: https://leetcode.com/problems/course-schedule/
 *
 * Approach (original explanation):
 * Model prerequisites as directed edges and repeatedly take any course whose remaining
 * prerequisite count is zero, reducing the counts of courses that depend on it. All
 * courses can be finished exactly when this process manages to take every course, which
 * fails precisely when a cycle remains.
 *
 * Time: O(V + E)
 * Space: O(V + E)
 */
public class P0207CourseSchedule {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> dependents = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            dependents.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];
        for (int[] pair : prerequisites) {
            int course = pair[0];
            int prerequisite = pair[1];
            dependents.get(prerequisite).add(course);
            indegree[course]++;
        }
        Queue<Integer> ready = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                ready.offer(i);
            }
        }
        int taken = 0;
        while (!ready.isEmpty()) {
            int course = ready.poll();
            taken++;
            for (int next : dependents.get(course)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    ready.offer(next);
                }
            }
        }
        return taken == numCourses;
    }
}
