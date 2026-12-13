package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 299. Bulls and Cows (Medium) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/bulls-and-cows/
 *
 * Approach (original explanation):
 * One pass counts exact-position matches (bulls) and, for the
 * remaining positions, tallies how often each digit appears in the
 * secret versus the guess. A cow is a digit that appears on both
 * sides at different positions, so the cow count is the sum over
 * digits of the smaller of the two tallies.
 *
 * Time: O(n)
 * Space: O(1)
 */
public class P0299BullsAndCows {

    public String getHint(String secret, String guess) {
        int bulls = 0;
        int[] secretCount = new int[10];
        int[] guessCount = new int[10];
        for (int i = 0; i < secret.length(); i++) {
            char s = secret.charAt(i);
            char g = guess.charAt(i);
            if (s == g) {
                bulls++;
            } else {
                secretCount[s - '0']++;
                guessCount[g - '0']++;
            }
        }
        int cows = 0;
        for (int d = 0; d < 10; d++) {
            cows += Math.min(secretCount[d], guessCount[d]);
        }
        return bulls + "A" + cows + "B";
    }
}
