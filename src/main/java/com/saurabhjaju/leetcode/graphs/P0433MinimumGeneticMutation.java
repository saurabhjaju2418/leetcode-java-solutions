package com.saurabhjaju.leetcode.graphs;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;


/**
 * LeetCode 433. Minimum Genetic Mutation (Medium) - Graphs
 * Problem: https://leetcode.com/problems/minimum-genetic-mutation/
 *
 * Approach (original explanation):
 * Each valid gene string is a node and changing one character to
 * another of the four letters is an edge, but only strings in the bank
 * may be stepped on. Breadth-first search from the start therefore
 * finds the shortest mutation sequence, or -1 if none exists.
 *
 * Time: O(b * L)
 * Space: O(b)
 */
public class P0433MinimumGeneticMutation {
    public int minMutation(String startGene, String endGene,
            String[] bank) {
        Set<String> allowed = new HashSet<>();
        for (String gene : bank) {
            allowed.add(gene);
        }
        if (!allowed.contains(endGene)) {
            return -1;
        }
        char[] letters = {'A', 'C', 'G', 'T'};
        Queue<String> queue = new ArrayDeque<>();
        Set<String> seen = new HashSet<>();
        queue.add(startGene);
        seen.add(startGene);
        int steps = 0;
        while (!queue.isEmpty()) {
            for (int size = queue.size(); size > 0; size--) {
                String gene = queue.poll();
                if (gene.equals(endGene)) {
                    return steps;
                }
                char[] chars = gene.toCharArray();
                for (int i = 0; i < chars.length; i++) {
                    char original = chars[i];
                    for (char letter : letters) {
                        chars[i] = letter;
                        String next = new String(chars);
                        if (allowed.contains(next) && seen.add(next)) {
                            queue.add(next);
                        }
                    }
                    chars[i] = original;
                }
            }
            steps++;
        }
        return -1;
    }
}
