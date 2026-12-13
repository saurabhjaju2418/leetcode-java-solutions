package com.saurabhjaju.leetcode.backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 282. Expression Add Operators (Hard) - Backtracking
 * Problem: https://leetcode.com/problems/expression-add-operators/
 *
 * Approach (original explanation):
 * Depth-first search chooses the next number chunk and the operator
 * before it. To handle multiplication precedence without re-parsing,
 * carry both the running total and the last term that was added: a
 * '*' step replaces that last term with last * chunk instead of
 * simply adding. Chunks with a leading zero are only allowed when
 * the chunk is exactly "0".
 *
 * Time: O(n * 4^n)
 * Space: O(n)
 */
public class P0282ExpressionAddOperators {

    public List<String> addOperators(String num, int target) {
        List<String> out = new ArrayList<>();
        dfs(num, target, 0, 0L, 0L, new StringBuilder(), out);
        return out;
    }

    private void dfs(String num, long target, int pos, long total,
                     long lastTerm, StringBuilder expr, List<String> out) {
        if (pos == num.length()) {
            if (total == target) {
                out.add(expr.toString());
            }
            return;
        }
        long chunk = 0;
        for (int end = pos; end < num.length(); end++) {
            if (end > pos && num.charAt(pos) == '0') {
                break;
            }
            chunk = chunk * 10 + (num.charAt(end) - '0');
            String chunkText = num.substring(pos, end + 1);
            if (pos == 0) {
                expr.append(chunkText);
                dfs(num, target, end + 1, chunk, chunk, expr, out);
                expr.setLength(expr.length() - chunkText.length());
            } else {
                int mark = expr.length();
                expr.append('+').append(chunkText);
                dfs(num, target, end + 1, total + chunk, chunk, expr, out);
                expr.setLength(mark);
                expr.append('-').append(chunkText);
                dfs(num, target, end + 1, total - chunk, -chunk, expr, out);
                expr.setLength(mark);
                expr.append('*').append(chunkText);
                dfs(num, target, end + 1,
                        total - lastTerm + lastTerm * chunk,
                        lastTerm * chunk, expr, out);
                expr.setLength(mark);
            }
        }
    }
}
