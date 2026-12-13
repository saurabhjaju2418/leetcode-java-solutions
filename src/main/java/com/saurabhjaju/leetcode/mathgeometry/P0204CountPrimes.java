package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 204. Count Primes (Medium) - Math & Geometry
 * Problem: https://leetcode.com/problems/count-primes/
 *
 * Approach (original explanation):
 * Sieve of Eratosthenes: mark multiples of each prime starting at its
 * square, then count the unmarked numbers below n.
 *
 * Time: O(n log log n)
 * Space: O(n)
 */
public class P0204CountPrimes {
    public int countPrimes(int n) {
        if (n <= 2) {
            return 0;
        }
        boolean[] composite = new boolean[n];
        for (int p = 2; (long) p * p < n; p++) {
            if (!composite[p]) {
                for (int multiple = p * p; multiple < n; multiple += p) {
                    composite[multiple] = true;
                }
            }
        }
        int count = 0;
        for (int i = 2; i < n; i++) {
            if (!composite[i]) {
                count++;
            }
        }
        return count;
    }
}
