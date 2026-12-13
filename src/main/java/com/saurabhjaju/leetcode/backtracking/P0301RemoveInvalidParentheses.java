package com.saurabhjaju.leetcode.backtracking;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/**
 * LeetCode 301. Remove Invalid Parentheses (Hard) - Backtracking
 * Problem: https://leetcode.com/problems/remove-invalid-parentheses/
 *
 * Approach (original explanation):
 * Breadth-first search over strings formed by deleting one
 * parenthesis at a time. BFS visits deletions in increasing count,
 * so the first level that contains a valid string gives the minimum
 * removals; collect every valid string on that level and stop. A
 * seen-set prevents re-queueing the same string reached by deleting
 * different copies of the same bracket.
 *
 * Time: O(n * 2^n)
 * Space: O(n * 2^n)
 */
public class P0301RemoveInvalidParentheses {

    public List<String> removeInvalidParentheses(String s) {
        List<String> out = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        queue.add(s);
        seen.add(s);
        boolean found = false;
        while (!queue.isEmpty()) {
            String cur = queue.poll();
            if (isValid(cur)) {
                out.add(cur);
                found = true;
            }
            if (found) {
                continue;
            }
            for (int i = 0; i < cur.length(); i++) {
                char c = cur.charAt(i);
                if (c != '(' && c != ')') {
                    continue;
                }
                String next = cur.substring(0, i) + cur.substring(i + 1);
                if (seen.add(next)) {
                    queue.add(next);
                }
            }
        }
        return out;
    }

    private boolean isValid(String s) {
        int balance = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                balance++;
            } else if (c == ')') {
                balance--;
                if (balance < 0) {
                    return false;
                }
            }
        }
        return balance == 0;
    }
}
