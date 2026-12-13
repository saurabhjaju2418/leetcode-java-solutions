package com.saurabhjaju.leetcode.batch8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.arrays.P0006ZigzagConversion;
import com.saurabhjaju.leetcode.arrays.P0014LongestCommonPrefix;
import com.saurabhjaju.leetcode.arrays.P0028FindTheIndexOfTheFirstOccurrenceInAString;
import com.saurabhjaju.leetcode.arrays.P0058LengthOfLastWord;
import com.saurabhjaju.leetcode.arrays.P0151ReverseWordsInAString;
import com.saurabhjaju.leetcode.arrays.P0274HIndex;
import com.saurabhjaju.leetcode.arrays.P0380InsertDeleteGetRandomO1;
import com.saurabhjaju.leetcode.greedy.P0135Candy;
import com.saurabhjaju.leetcode.mathgeometry.P0012IntegerToRoman;
import com.saurabhjaju.leetcode.mathgeometry.P0013RomanToInteger;
import org.junit.jupiter.api.Test;

class Batch8Test {

    @Test
    void hIndex() {
        P0274HIndex s = new P0274HIndex();
        assertEquals(3, s.hIndex(new int[] {3, 0, 6, 1, 5}));
        assertEquals(1, s.hIndex(new int[] {1, 3, 1}));
        assertEquals(0, s.hIndex(new int[] {0}));
        assertEquals(2, s.hIndex(new int[] {100, 100}));
    }

    @Test
    void insertDeleteGetRandom() {
        P0380InsertDeleteGetRandomO1 s = new P0380InsertDeleteGetRandomO1();
        assertTrue(s.insert(1));
        assertFalse(s.remove(2));
        assertTrue(s.insert(2));
        int r = s.getRandom();
        assertTrue(r == 1 || r == 2);
        assertTrue(s.remove(1));
        assertFalse(s.insert(2));
        assertEquals(2, s.getRandom());
        assertTrue(s.remove(2));
        assertTrue(s.insert(7));
        assertEquals(7, s.getRandom());
    }

    @Test
    void candy() {
        P0135Candy s = new P0135Candy();
        assertEquals(5, s.candy(new int[] {1, 0, 2}));
        assertEquals(4, s.candy(new int[] {1, 2, 2}));
        assertEquals(1, s.candy(new int[] {5}));
        assertEquals(6, s.candy(new int[] {1, 2, 3}));
        assertEquals(6, s.candy(new int[] {3, 2, 1}));
    }

    @Test
    void romanToInteger() {
        P0013RomanToInteger s = new P0013RomanToInteger();
        assertEquals(3, s.romanToInt("III"));
        assertEquals(58, s.romanToInt("LVIII"));
        assertEquals(1994, s.romanToInt("MCMXCIV"));
    }

    @Test
    void integerToRoman() {
        P0012IntegerToRoman s = new P0012IntegerToRoman();
        assertEquals("III", s.intToRoman(3));
        assertEquals("LVIII", s.intToRoman(58));
        assertEquals("MCMXCIV", s.intToRoman(1994));
        assertEquals("MMXXVI", s.intToRoman(2026));
    }

    @Test
    void lengthOfLastWord() {
        P0058LengthOfLastWord s = new P0058LengthOfLastWord();
        assertEquals(5, s.lengthOfLastWord("Hello World"));
        assertEquals(4, s.lengthOfLastWord("   fly me   to   the moon  "));
        assertEquals(6, s.lengthOfLastWord("luffy is still joyboy"));
        assertEquals(1, s.lengthOfLastWord("a"));
    }

    @Test
    void longestCommonPrefix() {
        P0014LongestCommonPrefix s = new P0014LongestCommonPrefix();
        assertEquals("fl", s.longestCommonPrefix(
                new String[] {"flower", "flow", "flight"}));
        assertEquals("", s.longestCommonPrefix(
                new String[] {"dog", "racecar", "car"}));
        assertEquals("a", s.longestCommonPrefix(new String[] {"a"}));
    }

    @Test
    void reverseWords() {
        P0151ReverseWordsInAString s = new P0151ReverseWordsInAString();
        assertEquals("blue is sky the", s.reverseWords("the sky is blue"));
        assertEquals("world hello", s.reverseWords("  hello world  "));
        assertEquals("example good a",
                s.reverseWords("a good   example"));
        assertEquals("a", s.reverseWords("a"));
    }

    @Test
    void zigzagConversion() {
        P0006ZigzagConversion s = new P0006ZigzagConversion();
        assertEquals("PAHNAPLSIIGYIR", s.convert("PAYPALISHIRING", 3));
        assertEquals("PINALSIGYAHRPI", s.convert("PAYPALISHIRING", 4));
        assertEquals("A", s.convert("A", 1));
        assertEquals("AB", s.convert("AB", 1));
    }

    @Test
    void strStr() {
        P0028FindTheIndexOfTheFirstOccurrenceInAString s =
                new P0028FindTheIndexOfTheFirstOccurrenceInAString();
        assertEquals(0, s.strStr("sadbutsad", "sad"));
        assertEquals(-1, s.strStr("leetcode", "leeto"));
        assertEquals(4, s.strStr("mississippi", "issip"));
        assertEquals(0, s.strStr("a", "a"));
    }
}
