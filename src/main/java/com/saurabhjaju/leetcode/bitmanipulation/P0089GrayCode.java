package com.saurabhjaju.leetcode.bitmanipulation;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 89. Gray Code (Medium) - Bit Manipulation
 * Problem: https://leetcode.com/problems/gray-code/
 *
 * Approach (original explanation):
 * The i-th Gray code value is i xor (i shifted right by one). Consecutive values
 * produced this way differ in exactly one bit, which is the defining property.
 *
 * Time: O(2^n)
 * Space: O(1) extra
 */
public class P0089GrayCode {
    public List<Integer> grayCode(int n) {
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < (1 << n); i++) {
            result.add(i ^ (i >> 1));
        }
        return result;
    }
}
