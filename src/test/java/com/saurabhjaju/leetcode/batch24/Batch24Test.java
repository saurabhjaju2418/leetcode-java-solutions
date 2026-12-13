package com.saurabhjaju.leetcode.batch24;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.saurabhjaju.leetcode.arrays.P0324WiggleSortII;
import com.saurabhjaju.leetcode.arrays.P0334IncreasingTripletSubsequence;
import com.saurabhjaju.leetcode.arrays.P0336PalindromePairs;
import com.saurabhjaju.leetcode.greedy.P0330PatchingArray;
import com.saurabhjaju.leetcode.linkedlist.P0328OddEvenLinkedList;
import com.saurabhjaju.leetcode.mathgeometry.P0326PowerOfThree;
import com.saurabhjaju.leetcode.mathgeometry.P0335SelfCrossing;
import com.saurabhjaju.leetcode.model.ListNode;
import com.saurabhjaju.leetcode.model.TreeNode;
import com.saurabhjaju.leetcode.stack.P0331VerifyPreorderSerializationOfABinaryTree;
import com.saurabhjaju.leetcode.stack.P0341FlattenNestedListIterator;
import com.saurabhjaju.leetcode.stack.P0341FlattenNestedListIterator.NestedInteger;
import com.saurabhjaju.leetcode.trees.P0337HouseRobberIII;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class Batch24Test {

    @Test
    void wiggleSortII() {
        int[] a = {1, 5, 1, 1, 6, 4};
        new P0324WiggleSortII().wiggleSort(a);
        assertWiggle(a);
        int[] b = {1, 3, 2, 2, 3, 1};
        new P0324WiggleSortII().wiggleSort(b);
        assertWiggle(b);
        int[] c = {4, 5, 5, 6};
        new P0324WiggleSortII().wiggleSort(c);
        assertWiggle(c);
    }

    private void assertWiggle(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            if (i % 2 == 1) {
                assertTrue(nums[i] > nums[i - 1]);
            } else {
                assertTrue(nums[i] < nums[i - 1]);
            }
        }
    }

    @Test
    void powerOfThree() {
        P0326PowerOfThree s = new P0326PowerOfThree();
        assertTrue(s.isPowerOfThree(27));
        assertTrue(s.isPowerOfThree(1));
        assertTrue(s.isPowerOfThree(9));
        assertFalse(s.isPowerOfThree(0));
        assertFalse(s.isPowerOfThree(-3));
        assertFalse(s.isPowerOfThree(45));
    }

    @Test
    void oddEvenLinkedList() {
        assertArrayEquals(new int[] {1, 3, 5, 2, 4},
                toArray(new P0328OddEvenLinkedList().oddEvenList(build(1, 2, 3, 4, 5))));
        assertArrayEquals(new int[] {2, 3, 6, 7, 1, 5, 4},
                toArray(new P0328OddEvenLinkedList().oddEvenList(build(2, 1, 3, 5, 6, 4, 7))));
        assertArrayEquals(new int[] {1},
                toArray(new P0328OddEvenLinkedList().oddEvenList(build(1))));
    }

    private ListNode build(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int v : values) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    private int[] toArray(ListNode head) {
        List<Integer> out = new ArrayList<>();
        for (ListNode cur = head; cur != null; cur = cur.next) {
            out.add(cur.val);
        }
        return out.stream().mapToInt(Integer::intValue).toArray();
    }

    @Test
    void patchingArray() {
        P0330PatchingArray s = new P0330PatchingArray();
        assertEquals(1, s.minPatches(new int[] {1, 3}, 6));
        assertEquals(2, s.minPatches(new int[] {1, 5, 10}, 20));
        assertEquals(0, s.minPatches(new int[] {1, 2, 2}, 5));
        assertEquals(3, s.minPatches(new int[] {}, 7));
    }

    @Test
    void verifyPreorderSerialization() {
        P0331VerifyPreorderSerializationOfABinaryTree s =
                new P0331VerifyPreorderSerializationOfABinaryTree();
        assertTrue(s.isValidSerialization("9,3,4,#,#,1,#,#,2,#,6,#,#"));
        assertFalse(s.isValidSerialization("1,#"));
        assertFalse(s.isValidSerialization("9,#,#,1"));
        assertTrue(s.isValidSerialization("#"));
    }

    @Test
    void increasingTriplet() {
        P0334IncreasingTripletSubsequence s = new P0334IncreasingTripletSubsequence();
        assertTrue(s.increasingTriplet(new int[] {1, 2, 3, 4, 5}));
        assertFalse(s.increasingTriplet(new int[] {5, 4, 3, 2, 1}));
        assertTrue(s.increasingTriplet(new int[] {2, 1, 5, 0, 4, 6}));
        assertFalse(s.increasingTriplet(new int[] {1, 1, 1}));
    }

    @Test
    void selfCrossing() {
        P0335SelfCrossing s = new P0335SelfCrossing();
        assertTrue(s.isSelfCrossing(new int[] {2, 1, 1, 2}));
        assertFalse(s.isSelfCrossing(new int[] {1, 2, 3, 4}));
        assertTrue(s.isSelfCrossing(new int[] {1, 1, 1, 1}));
        assertTrue(s.isSelfCrossing(new int[] {1, 1, 2, 1, 1}));
    }

    @Test
    void palindromePairs() {
        P0336PalindromePairs s = new P0336PalindromePairs();
        Set<List<Integer>> got = new HashSet<>(
                s.palindromePairs(new String[] {"abcd", "dcba", "lls", "s", "sssll"}));
        assertEquals(Set.of(List.of(0, 1), List.of(1, 0), List.of(3, 2), List.of(2, 4)), got);
        assertEquals(Set.of(List.of(0, 1), List.of(1, 0)),
                new HashSet<>(s.palindromePairs(new String[] {"bat", "tab", "cat"})));
        assertEquals(Set.of(List.of(0, 1), List.of(1, 0)),
                new HashSet<>(s.palindromePairs(new String[] {"a", ""})));
    }

    @Test
    void houseRobberIII() {
        P0337HouseRobberIII s = new P0337HouseRobberIII();
        TreeNode root = new TreeNode(3,
                new TreeNode(2, null, new TreeNode(3)),
                new TreeNode(3, null, new TreeNode(1)));
        assertEquals(7, s.rob(root));
        TreeNode root2 = new TreeNode(3,
                new TreeNode(4, new TreeNode(1), new TreeNode(3)),
                new TreeNode(5, null, new TreeNode(1)));
        assertEquals(9, s.rob(root2));
        assertEquals(0, s.rob(null));
    }

    @Test
    void flattenNestedListIterator() {
        List<NestedInteger> input = List.of(
                list(num(1), num(1)), num(2), list(num(1), num(1)));
        P0341FlattenNestedListIterator it = new P0341FlattenNestedListIterator(input);
        List<Integer> out = new ArrayList<>();
        while (it.hasNext()) {
            out.add(it.next());
        }
        assertEquals(List.of(1, 1, 2, 1, 1), out);

        P0341FlattenNestedListIterator it2 = new P0341FlattenNestedListIterator(
                List.of(num(1), list(num(4), list(num(6)))));
        List<Integer> out2 = new ArrayList<>();
        while (it2.hasNext()) {
            out2.add(it2.next());
        }
        assertEquals(List.of(1, 4, 6), out2);
    }

    private NestedInteger num(int value) {
        return new NestedInteger() {
            public boolean isInteger() {
                return true;
            }

            public Integer getInteger() {
                return value;
            }

            public List<NestedInteger> getList() {
                return null;
            }
        };
    }

    private NestedInteger list(NestedInteger... items) {
        List<NestedInteger> itemsList = List.of(items);
        return new NestedInteger() {
            public boolean isInteger() {
                return false;
            }

            public Integer getInteger() {
                return null;
            }

            public List<NestedInteger> getList() {
                return itemsList;
            }
        };
    }
}
