# Roadmap

Goal: grow this repository from the first batches of solutions toward as
complete a coverage of LeetCode's free problem set as is practical, in
reviewable batches, without ever copying problem statements or other
people's solutions.

## Ground rules (apply to every batch)

- Solutions and explanations are written from scratch, in my own words.
- Problems are referenced by number and title with a link to leetcode.com.
  Statements, examples, and constraints are never reproduced.
- Premium-only problems are out of scope: their statements cannot be linked
  to freely, and guessing at them would not be honest coverage.
- Every batch keeps the repo green: `mvn -B test` passes, README index and
  `problems.json` match the files on disk 1:1.
- New problems follow [TEMPLATE.md](TEMPLATE.md).

## Where we are

**Batch 1 (done): 50 problems** across Arrays & Hashing, Two Pointers,
Sliding Window, Stack, Binary Search, Linked List, Trees, Heap / Priority
Queue, Backtracking, Graphs, and Dynamic Programming - the core pattern set
that most interview loops draw from.

**Batch 2 (done): 50 more problems, 100 total** (23 Easy, 68 Medium, 9 Hard)
across 16 patterns. This batch finished the **Blind 75** list and started on
NeetCode 150, adding five new pattern packages: Bit Manipulation, Intervals,
Greedy, Matrix, and Trie. Every solution has unit tests (88 test methods in
10 test classes covering all 100 solutions).

## Phase 1 - Finish the curated lists

Complete the well-known interview shortlists first, pattern by pattern,
because they give the best coverage per problem:

1. ~~Remaining **Blind 75** problems~~ - **complete** as of batch 2.
2. Remaining **NeetCode 150** problems - in progress in batches of 10
   (batch 3 added 567, 239, 4, 138, 287, 146, 25, 355, 695, 130;
   batch 4 added 994, 210, 684, 127, 743, 1584, 778, 332, 787, 746;
   batch 5 added 416, 309, 518, 494, 97, 329, 115, 72, 312, 10;
   batch 6 added 45, 134, 846, 1899, 763, 678, 1851, 202, 66, 50;
   batch 7 added 43, 2013, 7, 136 (finishing the free NeetCode 150 picks)
   plus Top Interview 150 array picks 88, 27, 26, 80, 169, 189;
   150 total; batch 8 added Top Interview 150 array/string picks
   274, 380, 135, 13, 12, 58, 14, 151, 6, 28; 160 total;
   batch 9 added Top Interview 150 picks 392, 209, 30, 289, 383, 205,
   290, 228, 452, 71; 170 total;
   batch 10 added Top Interview 150 picks 224, 82, 86, 92, 61, 148,
   101, 106, 117, 114; 180 total;
   batch 11 added Top Interview 150 tree picks 112, 129, 173, 222,
   236, 637, 103, 530, 111, 116; 190 total;
   batch 12 added Top Interview 150 picks 399, 909, 433, 77, 52, 108,
   427, 918, 35, 162; 200 total;
   batch 13 added Top Interview 150 picks 122, 68, 227, 120, 34, 373,
   502, 67, 137, 9; 210 total;
   batch 14 added Top Interview 150 picks 63, 64, 123, 188, 172, 69,
   149, 118, 75, 8; 220 total;
   batch 15 started the ascending-number sweep of remaining free
   algorithm problems: 16, 18, 24, 29, 31, 32, 37, 38, 41, 44;
   230 total;
   batch 16 added 47, 59, 60, 65, 81, 83, 85, 87, 89, 93;
   240 total;
   batch 17 added 94, 95, 96, 99, 107, 109, 113, 119, 126, 132;
   250 total;
   batch 18 added 140, 142, 144, 145, 147, 154, 160, 164, 165, 166
   (premium-only 156, 157, 158, 159, 161, 163 skipped); 260 total;
   batch 19 added 168, 171, 174, 179, 187, 201, 203, 204, 214, 216
   (premium-only 170 skipped; SQL 175-178, 180-186 and Shell 192-195
   deferred to their later phases); 270 total;
   batch 20 added 218, 219, 220, 221, 223, 225, 229, 231, 232, 233;
   280 total;
   batch 21 added 234, 237, 240, 241, 257, 258, 260, 263, 264, 273
   (premium-only 243-256, 259, 261, 262, 265-267, 269-272 skipped);
   290 total;
   batch 22 added 275, 278, 279, 282, 283, 284, 292, 299, 301, 303
   (premium-only 276, 277, 280, 281, 285, 286, 288, 291, 293, 294,
   296, 298, 302 skipped); 300 total; batch 23 added 304, 306, 307,
   310, 313, 315, 316, 318, 319, 321 (premium-only 305, 308, 311,
   314, 317, 320 skipped); 310 total; batch 24 added 324, 326,
   328, 330, 331, 334, 335, 336, 337, 341 (premium-only 333, 339,
   340 skipped); 320 total; batch 25 added 342, 343, 344, 345, 349,
   350, 352, 354, 357, 363 (premium-only 346, 348, 351, 353, 356,
   358-362 skipped); 330 total). Graphs, advanced graphs, dynamic programming, and greedy
   from NeetCode 150 are done (premium-only 271, 286, 269, 252, and 253
   skipped). Next: continue the ascending-number sweep of remaining free algorithm problems, skipping premium-locked numbers.
3. Remaining **Top Interview 150** problems (adds math, geometry, and
   divide-and-conquer coverage).

Each list is added in pattern-sized batches (roughly 10-25 problems per
batch), with unit tests for each problem, as in batch 1.

## Phase 2 - Pattern completion

Sweep each pattern category for the free problems not in any curated list,
ordered Easy -> Medium -> Hard within the pattern:

- Arrays & Hashing, Two Pointers, Sliding Window, Stack, Binary Search
- Linked List, Trees, Tries, Heap / Priority Queue
- Backtracking, Graphs, Advanced Graphs (union-find, shortest paths, MST)
- 1-D and 2-D Dynamic Programming, Greedy, Intervals
- Math & Geometry, Bit Manipulation

New patterns get their own package under
`com.saurabhjaju.leetcode.<pattern>` and their own README section, following
the existing layout.

## Phase 3 - Difficulty sweep and maintenance

- Work through remaining free Mediums, then Hards, newest-first within each
  difficulty so recent problems are covered early.
- Periodically re-check for newly published free problems and add them in
  small batches.
- Keep every solution covered by at least one unit test; revisit
  older solutions when a cleaner approach is found, noting the change in the
  file header.

## Honest limits

- "All LeetCode problems" is a moving target: new problems are published
  every week, and a large share are premium-only. This repo aims for full
  coverage of the **free** set over time, and says so plainly rather than
  claiming a completeness it does not have.
- Progress is tracked by the count in the README and `problems.json`, which
  are regenerated/checked against the files on disk for every batch.
