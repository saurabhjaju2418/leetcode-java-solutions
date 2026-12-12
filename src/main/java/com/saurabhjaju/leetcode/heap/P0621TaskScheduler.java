package com.saurabhjaju.leetcode.heap;

/**
 * LeetCode 621. Task Scheduler (Medium) - Heap / Priority Queue
 * Problem: https://leetcode.com/problems/task-scheduler/
 *
 * Approach (original explanation):
 * The most frequent task dictates the schedule: its occurrences create frames of length n
 * plus one, with idle slots only where other tasks cannot fill. Comparing that frame
 * length against the total task count gives the minimum time.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0621TaskScheduler {
    public int leastInterval(char[] tasks, int n) {
        int[] counts = new int[26];
        int maxCount = 0;
        for (char task : tasks) {
            counts[task - 'A']++;
            maxCount = Math.max(maxCount, counts[task - 'A']);
        }
        int maxTasks = 0;
        for (int count : counts) {
            if (count == maxCount) {
                maxTasks++;
            }
        }
        int framed = (maxCount - 1) * (n + 1) + maxTasks;
        return Math.max(tasks.length, framed);
    }
}
