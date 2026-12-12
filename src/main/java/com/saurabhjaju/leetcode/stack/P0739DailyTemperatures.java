package com.saurabhjaju.leetcode.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 739. Daily Temperatures (Medium) - Stack
 * Problem: https://leetcode.com/problems/daily-temperatures/
 *
 * Approach (original explanation):
 * Keep a stack of days still waiting for a warmer temperature, with temperatures
 * decreasing from bottom to top. Each new day resolves every waiting day colder than it,
 * and the distance between indices is the wait.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0739DailyTemperatures {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] answer = new int[temperatures.length];
        Deque<Integer> waiting = new ArrayDeque<>();
        for (int i = 0; i < temperatures.length; i++) {
            while (!waiting.isEmpty() && temperatures[waiting.peek()] < temperatures[i]) {
                int day = waiting.pop();
                answer[day] = i - day;
            }
            waiting.push(i);
        }
        return answer;
    }
}
