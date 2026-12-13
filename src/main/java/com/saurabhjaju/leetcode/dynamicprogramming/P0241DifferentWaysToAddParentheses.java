package com.saurabhjaju.leetcode.dynamicprogramming;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 241. Different Ways to Add Parentheses (Medium) - Dynamic Programming
 * Problem: https://leetcode.com/problems/different-ways-to-add-parentheses/
 *
 * Approach (original explanation):
 * Every operator can be the last one evaluated, splitting the
 * expression into independent left and right parts. Combine every left
 * result with every right result; memoise each substring so repeated
 * sub-expressions are computed once.
 *
 * Time: O(Catalan(n))
 * Space: O(Catalan(n))
 */
public class P0241DifferentWaysToAddParentheses {
    private final Map<String, List<Integer>> memo = new HashMap<>();

    public List<Integer> diffWaysToCompute(String expression) {
        List<Integer> cached = memo.get(expression);
        if (cached != null) {
            return cached;
        }
        List<Integer> results = new ArrayList<>();
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (c == '+' || c == '-' || c == '*') {
                List<Integer> left =
                        diffWaysToCompute(expression.substring(0, i));
                List<Integer> right =
                        diffWaysToCompute(expression.substring(i + 1));
                for (int a : left) {
                    for (int b : right) {
                        results.add(c == '+' ? a + b
                                : c == '-' ? a - b : a * b);
                    }
                }
            }
        }
        if (results.isEmpty()) {
            results.add(Integer.parseInt(expression));
        }
        memo.put(expression, results);
        return results;
    }
}
