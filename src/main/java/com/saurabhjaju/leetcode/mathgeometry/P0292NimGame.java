package com.saurabhjaju.leetcode.mathgeometry;

/**
 * LeetCode 292. Nim Game (Easy) - Math & Geometry
 * Problem: https://leetcode.com/problems/nim-game/
 *
 * Approach (original explanation):
 * Taking 1 to 3 stones means a pile that is a multiple of 4 is losing
 * for the player to move: whatever they take, the opponent takes the
 * complement to 4 and hands back another multiple of 4. Every other
 * pile size lets the first player move onto a multiple of 4.
 *
 * Time: O(1)
 * Space: O(1)
 */
public class P0292NimGame {

    public boolean canWinNim(int n) {
        return n % 4 != 0;
    }
}
