package com.saurabhjaju.leetcode.batch7;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.saurabhjaju.leetcode.arrays.P0026RemoveDuplicatesFromSortedArray;
import com.saurabhjaju.leetcode.arrays.P0027RemoveElement;
import com.saurabhjaju.leetcode.arrays.P0080RemoveDuplicatesFromSortedArrayII;
import com.saurabhjaju.leetcode.arrays.P0088MergeSortedArray;
import com.saurabhjaju.leetcode.arrays.P0169MajorityElement;
import com.saurabhjaju.leetcode.arrays.P0189RotateArray;
import com.saurabhjaju.leetcode.bitmanipulation.P0136SingleNumber;
import com.saurabhjaju.leetcode.mathgeometry.P0007ReverseInteger;
import com.saurabhjaju.leetcode.mathgeometry.P0043MultiplyStrings;
import com.saurabhjaju.leetcode.mathgeometry.P2013DetectSquares;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

class Batch7Test {

    @Test
    void multiplyStrings() {
        P0043MultiplyStrings s = new P0043MultiplyStrings();
        assertEquals("6", s.multiply("2", "3"));
        assertEquals("56088", s.multiply("123", "456"));
        assertEquals("0", s.multiply("0", "999"));
        assertEquals("998001", s.multiply("999", "999"));
    }

    @Test
    void detectSquares() {
        P2013DetectSquares s = new P2013DetectSquares();
        s.add(new int[] {3, 10});
        s.add(new int[] {11, 2});
        s.add(new int[] {3, 2});
        assertEquals(1, s.count(new int[] {11, 10}));
        assertEquals(0, s.count(new int[] {14, 8}));
        s.add(new int[] {11, 2});
        assertEquals(2, s.count(new int[] {11, 10}));
    }

    @Test
    void reverseInteger() {
        P0007ReverseInteger s = new P0007ReverseInteger();
        assertEquals(321, s.reverse(123));
        assertEquals(-321, s.reverse(-123));
        assertEquals(21, s.reverse(120));
        assertEquals(0, s.reverse(1534236469));
        assertEquals(0, s.reverse(0));
    }

    @Test
    void singleNumber() {
        P0136SingleNumber s = new P0136SingleNumber();
        assertEquals(1, s.singleNumber(new int[] {2, 2, 1}));
        assertEquals(4, s.singleNumber(new int[] {4, 1, 2, 1, 2}));
        assertEquals(1, s.singleNumber(new int[] {1}));
    }

    @Test
    void mergeSortedArray() {
        P0088MergeSortedArray s = new P0088MergeSortedArray();
        int[] a = {1, 2, 3, 0, 0, 0};
        s.merge(a, 3, new int[] {2, 5, 6}, 3);
        assertArrayEquals(new int[] {1, 2, 2, 3, 5, 6}, a);
        int[] b = {1};
        s.merge(b, 1, new int[] {}, 0);
        assertArrayEquals(new int[] {1}, b);
        int[] c = {0};
        s.merge(c, 0, new int[] {1}, 1);
        assertArrayEquals(new int[] {1}, c);
    }

    @Test
    void removeElement() {
        P0027RemoveElement s = new P0027RemoveElement();
        int[] a = {3, 2, 2, 3};
        assertEquals(2, s.removeElement(a, 3));
        assertArrayEquals(new int[] {2, 2}, Arrays.copyOf(a, 2));
        int[] b = {0, 1, 2, 2, 3, 0, 4, 2};
        assertEquals(5, s.removeElement(b, 2));
    }

    @Test
    void removeDuplicates() {
        P0026RemoveDuplicatesFromSortedArray s =
                new P0026RemoveDuplicatesFromSortedArray();
        int[] a = {1, 1, 2};
        assertEquals(2, s.removeDuplicates(a));
        assertArrayEquals(new int[] {1, 2}, Arrays.copyOf(a, 2));
        int[] b = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        assertEquals(5, s.removeDuplicates(b));
        assertArrayEquals(new int[] {0, 1, 2, 3, 4}, Arrays.copyOf(b, 5));
    }

    @Test
    void removeDuplicatesII() {
        P0080RemoveDuplicatesFromSortedArrayII s =
                new P0080RemoveDuplicatesFromSortedArrayII();
        int[] a = {1, 1, 1, 2, 2, 3};
        assertEquals(5, s.removeDuplicates(a));
        assertArrayEquals(new int[] {1, 1, 2, 2, 3}, Arrays.copyOf(a, 5));
        int[] b = {0, 0, 1, 1, 1, 1, 2, 3, 3};
        assertEquals(7, s.removeDuplicates(b));
        assertArrayEquals(new int[] {0, 0, 1, 1, 2, 3, 3}, Arrays.copyOf(b, 7));
    }

    @Test
    void majorityElement() {
        P0169MajorityElement s = new P0169MajorityElement();
        assertEquals(3, s.majorityElement(new int[] {3, 2, 3}));
        assertEquals(2, s.majorityElement(new int[] {2, 2, 1, 1, 1, 2, 2}));
        assertEquals(1, s.majorityElement(new int[] {1}));
    }

    @Test
    void rotateArray() {
        P0189RotateArray s = new P0189RotateArray();
        int[] a = {1, 2, 3, 4, 5, 6, 7};
        s.rotate(a, 3);
        assertArrayEquals(new int[] {5, 6, 7, 1, 2, 3, 4}, a);
        int[] b = {-1, -100, 3, 99};
        s.rotate(b, 2);
        assertArrayEquals(new int[] {3, 99, -1, -100}, b);
        int[] c = {1, 2};
        s.rotate(c, 5);
        assertArrayEquals(new int[] {2, 1}, c);
    }
}
