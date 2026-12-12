# Roadmap

Goal: grow this repository from the first batch of 50 solutions toward as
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

## Phase 1 - Finish the curated lists

Complete the well-known interview shortlists first, pattern by pattern,
because they give the best coverage per problem:

1. Remaining **Blind 75** problems (intervals, greedy, bit manipulation,
   tries, advanced graphs are the main new patterns here).
2. Remaining **NeetCode 150** problems (adds 2-D dynamic programming,
   advanced trees, and more graph variants).
3. Remaining **Top Interview 150** problems (adds matrix, math, and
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
