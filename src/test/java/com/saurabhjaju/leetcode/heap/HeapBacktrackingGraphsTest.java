
package com.saurabhjaju.leetcode.heap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.backtracking.P0039CombinationSum;
import com.saurabhjaju.leetcode.backtracking.P0046Permutations;
import com.saurabhjaju.leetcode.backtracking.P0078Subsets;
import com.saurabhjaju.leetcode.graphs.P0200NumberOfIslands;
import com.saurabhjaju.leetcode.graphs.P0207CourseSchedule;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class HeapBacktrackingGraphsTest {

    @Test
    void kthLargestInStream() {
        P0703KthLargestElementInAStream stream =
                new P0703KthLargestElementInAStream(3, new int[] {4, 5, 8, 2});
        assertEquals(4, stream.add(3));
        assertEquals(5, stream.add(5));
        assertEquals(5, stream.add(10));
        assertEquals(8, stream.add(9));
        assertEquals(8, stream.add(4));
    }

    @Test
    void lastStoneWeight() {
        P1046LastStoneWeight solution = new P1046LastStoneWeight();
        assertEquals(1, solution.lastStoneWeight(new int[] {2, 7, 4, 1, 8, 1}));
        assertEquals(1, solution.lastStoneWeight(new int[] {1}));
        assertEquals(0, solution.lastStoneWeight(new int[] {2, 2}));
    }

    @Test
    void kClosestPoints() {
        int[][] result = new P0973KClosestPointsToOrigin()
                .kClosest(new int[][] {{3, 3}, {5, -1}, {-2, 4}}, 2);
        Set<String> points = new HashSet<>();
        for (int[] point : result) {
            points.add(Arrays.toString(point));
        }
        assertEquals(Set.of("[3, 3]", "[-2, 4]"), points);
        int[][] single = new P0973KClosestPointsToOrigin()
                .kClosest(new int[][] {{1, 3}, {-2, 2}}, 1);
        assertEquals("[-2, 2]", Arrays.toString(single[0]));
    }

    @Test
    void backtrackingEnumeratesAll() {
        assertEquals(8, new P0078Subsets().subsets(new int[] {1, 2, 3}).size());
        assertEquals(List.of(List.of()), new P0078Subsets().subsets(new int[] {}));

        Set<List<Integer>> combos = new HashSet<>(
                new P0039CombinationSum().combinationSum(new int[] {2, 3, 6, 7}, 7));
        assertEquals(Set.of(List.of(2, 2, 3), List.of(7)), combos);

        List<List<Integer>> permutations = new P0046Permutations().permute(new int[] {1, 2, 3});
        assertEquals(6, permutations.size());
        assertTrue(permutations.contains(List.of(3, 1, 2)));
        assertEquals(6, new HashSet<>(permutations).size());
    }

    @Test
    void numberOfIslands() {
        char[][] grid = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };
        assertEquals(3, new P0200NumberOfIslands().numIslands(grid));
        assertEquals(0, new P0200NumberOfIslands().numIslands(new char[][] {{'0'}}));
    }

    @Test
    void courseScheduleDetectsCycles() {
        P0207CourseSchedule solution = new P0207CourseSchedule();
        assertTrue(solution.canFinish(2, new int[][] {{1, 0}}));
        assertFalse(solution.canFinish(2, new int[][] {{1, 0}, {0, 1}}));
        assertTrue(solution.canFinish(4, new int[][] {{1, 0}, {2, 0}, {3, 1}, {3, 2}}));
        assertTrue(solution.canFinish(1, new int[][] {}));
    }
}
