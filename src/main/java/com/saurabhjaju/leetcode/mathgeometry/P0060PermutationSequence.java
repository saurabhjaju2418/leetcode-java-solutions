package com.saurabhjaju.leetcode.mathgeometry;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 60. Permutation Sequence (Hard) - Math & Geometry
 * Problem: https://leetcode.com/problems/permutation-sequence/
 *
 * Approach (original explanation):
 * Use the factorial number system: with m digits still unused, each choice for the
 * next position covers (m - 1)! orderings, so dividing the zero-based rank k by that
 * block size picks the digit directly, then repeat with the remainder.
 *
 * Time: O(n^2)
 * Space: O(n)
 */
public class P0060PermutationSequence {
    public String getPermutation(int n, int k) {
        List<Integer> digits = new ArrayList<>();
        int factorial = 1;
        for (int i = 1; i <= n; i++) {
            digits.add(i);
            factorial *= i;
        }
        int rank = k - 1;
        StringBuilder result = new StringBuilder();
        for (int remaining = n; remaining >= 1; remaining--) {
            factorial /= remaining;
            int index = rank / factorial;
            rank %= factorial;
            result.append(digits.remove(index));
        }
        return result.toString();
    }
}
