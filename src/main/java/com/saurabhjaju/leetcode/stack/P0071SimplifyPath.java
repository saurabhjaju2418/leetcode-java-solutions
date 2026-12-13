package com.saurabhjaju.leetcode.stack;

/**
 * LeetCode 71. Simplify Path (Medium) - Stack
 * Problem: https://leetcode.com/problems/simplify-path/
 *
 * Approach (original explanation):
 * Split the path on slashes and process each piece with a stack:
 * empty pieces and single dots are skipped, a double dot pops the
 * last real directory, and anything else is pushed. Joining the
 * stack gives the canonical absolute path.
 *
 * Time: O(n)
 * Space: O(n)
 */
public class P0071SimplifyPath {
    public String simplifyPath(String path) {
        java.util.Deque<String> stack = new java.util.ArrayDeque<>();
        for (String part : path.split("/")) {
            if (part.isEmpty() || part.equals(".")) {
                continue;
            } else if (part.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.removeLast();
                }
            } else {
                stack.addLast(part);
            }
        }
        return "/" + String.join("/", stack);
    }
}
