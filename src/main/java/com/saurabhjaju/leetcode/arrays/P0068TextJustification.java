package com.saurabhjaju.leetcode.arrays;

/**
 * LeetCode 68. Text Justification (Hard) - Arrays & Hashing
 * Problem: https://leetcode.com/problems/text-justification/
 *
 * Approach (original explanation):
 * Greedily pack as many words as fit on each line, then spread the leftover
 * spaces across the gaps as evenly as possible, giving earlier gaps the extra
 * space. The final line, and any line with a single word, is left-justified
 * and padded on the right.
 *
 * Time: O(n * maxWidth)
 * Space: O(maxWidth)
 */
public class P0068TextJustification {
    public java.util.List<String> fullJustify(String[] words, int maxWidth) {
        java.util.List<String> lines = new java.util.ArrayList<>();
        int i = 0;
        while (i < words.length) {
            int j = i;
            int length = 0;
            while (j < words.length
                    && length + words[j].length() + (j - i) <= maxWidth) {
                length += words[j].length();
                j++;
            }
            int count = j - i;
            StringBuilder line = new StringBuilder();
            if (j == words.length || count == 1) {
                for (int k = i; k < j; k++) {
                    if (k > i) {
                        line.append(' ');
                    }
                    line.append(words[k]);
                }
                while (line.length() < maxWidth) {
                    line.append(' ');
                }
            } else {
                int spaces = maxWidth - length;
                int gap = spaces / (count - 1);
                int extra = spaces % (count - 1);
                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1) {
                        int pad = gap + (k - i < extra ? 1 : 0);
                        line.append(" ".repeat(pad));
                    }
                }
            }
            lines.add(line.toString());
            i = j;
        }
        return lines;
    }
}
