package com.saurabhjaju.leetcode.heap;

/**
 * LeetCode 313. Super Ugly Number (Medium) - Heap / Priority Queue
 * Problem: https://leetcode.com/problems/super-ugly-number/
 *
 * Approach (original explanation):
 * Grow the sequence in order: each prime keeps a pointer into the
 * numbers built so far, and the next value is the smallest
 * prime-times-pointer candidate, advancing every pointer that ties.
 *
 * Time: O(n * k)
 * Space: O(n)
 */
public class P0313SuperUglyNumber {

    public int nthSuperUglyNumber(int n, int[] primes) {
        long[] ugly = new long[n];
        ugly[0] = 1;
        int[] idx = new int[primes.length];
        for (int i = 1; i < n; i++) {
            long best = Long.MAX_VALUE;
            for (int p = 0; p < primes.length; p++) {
                best = Math.min(best, ugly[idx[p]] * primes[p]);
            }
            ugly[i] = best;
            for (int p = 0; p < primes.length; p++) {
                if (ugly[idx[p]] * primes[p] == best) {
                    idx[p]++;
                }
            }
        }
        return (int) ugly[n - 1];
    }
}
