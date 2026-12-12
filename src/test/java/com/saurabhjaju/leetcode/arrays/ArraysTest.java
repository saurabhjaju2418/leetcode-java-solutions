
package com.saurabhjaju.leetcode.arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ArraysTest {

    @Test
    void twoSumFindsPair() {
        assertArrayEquals(new int[] {0, 1}, new P0001TwoSum().twoSum(new int[] {2, 7, 11, 15}, 9));
        assertArrayEquals(new int[] {1, 2}, new P0001TwoSum().twoSum(new int[] {3, 2, 4}, 6));
        assertArrayEquals(new int[] {0, 1}, new P0001TwoSum().twoSum(new int[] {3, 3}, 6));
    }

    @Test
    void containsDuplicateDetectsRepeat() {
        P0217ContainsDuplicate solution = new P0217ContainsDuplicate();
        assertTrue(solution.containsDuplicate(new int[] {1, 2, 3, 1}));
        assertFalse(solution.containsDuplicate(new int[] {1, 2, 3, 4}));
        assertFalse(solution.containsDuplicate(new int[] {}));
    }

    @Test
    void validAnagramComparesCounts() {
        P0242ValidAnagram solution = new P0242ValidAnagram();
        assertTrue(solution.isAnagram("anagram", "nagaram"));
        assertFalse(solution.isAnagram("rat", "car"));
        assertFalse(solution.isAnagram("ab", "a"));
    }

    @Test
    void groupAnagramsBucketsBySignature() {
        List<List<String>> groups = new P0049GroupAnagrams()
                .groupAnagrams(new String[] {"eat", "tea", "tan", "ate", "nat", "bat"});
        Set<Set<String>> asSets = new HashSet<>();
        for (List<String> group : groups) {
            asSets.add(new HashSet<>(group));
        }
        assertEquals(Set.of(Set.of("eat", "tea", "ate"), Set.of("tan", "nat"), Set.of("bat")), asSets);
    }

    @Test
    void topKFrequentReturnsMostCommon() {
        int[] result = new P0347TopKFrequentElements().topKFrequent(new int[] {1, 1, 1, 2, 2, 3}, 2);
        Set<Integer> values = new HashSet<>();
        for (int v : result) {
            values.add(v);
        }
        assertEquals(Set.of(1, 2), values);
        assertArrayEquals(new int[] {1}, new P0347TopKFrequentElements().topKFrequent(new int[] {1}, 1));
    }

    @Test
    void productExceptSelfHandlesZero() {
        P0238ProductOfArrayExceptSelf solution = new P0238ProductOfArrayExceptSelf();
        assertArrayEquals(new int[] {24, 12, 8, 6}, solution.productExceptSelf(new int[] {1, 2, 3, 4}));
        assertArrayEquals(new int[] {0, 0, 9, 0, 0},
                solution.productExceptSelf(new int[] {-1, 1, 0, -3, 3}));
    }

    @Test
    void longestConsecutiveIgnoresOrderAndDuplicates() {
        P0128LongestConsecutiveSequence solution = new P0128LongestConsecutiveSequence();
        assertEquals(4, solution.longestConsecutive(new int[] {100, 4, 200, 1, 3, 2}));
        assertEquals(9, solution.longestConsecutive(new int[] {0, 3, 7, 2, 5, 8, 4, 6, 0, 1}));
        assertEquals(0, solution.longestConsecutive(new int[] {}));
    }

    @Test
    void validSudokuAcceptsAndRejects() {
        char[][] valid = {
            {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
            {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
            {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
            {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
            {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
            {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
            {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
            {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
            {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };
        P0036ValidSudoku solution = new P0036ValidSudoku();
        assertTrue(solution.isValidSudoku(valid));
        valid[0][0] = '8';
        assertFalse(solution.isValidSudoku(valid));
    }
}
