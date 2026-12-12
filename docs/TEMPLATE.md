# Adding a new solution

Use this template for every new problem so the repo stays consistent as it
grows. One problem = one file + one README row + one `problems.json` entry
(+ a test when the logic is non-trivial).

## 1. Create the solution file

Path: `src/main/java/com/saurabhjaju/leetcode/<pattern>/P<NNNN><Name>.java`

- `<pattern>` is the lowercase package for the pattern, e.g. `arrays`,
  `twopointers`, `slidingwindow`, `binarysearch`, `linkedlist`, `trees`,
  `heap`, `backtracking`, `graphs`, `dynamicprogramming`,
  `bitmanipulation`, `intervals`, `greedy`, `matrix`, `trie`.
- `<NNNN>` is the problem number zero-padded to four digits, e.g. `P0001`.
- `<Name>` is the problem title in PascalCase, e.g. `TwoSum`.
- The public class name must match the file name exactly.
- Use the LeetCode-style method signature so the solution can be pasted into
  LeetCode for verification. Shared node types live in
  `com.saurabhjaju.leetcode.model` (`ListNode`, `TreeNode`, `Node`).

File skeleton:

```java
package com.saurabhjaju.leetcode.<pattern>;

/**
 * LeetCode <number>. <Title> (<Easy|Medium|Hard>) - <Pattern>
 * Problem: https://leetcode.com/problems/<slug>/
 *
 * Approach (original explanation):
 * <2-4 sentences, in your own words: the key idea, why it works,
 * and any invariant worth remembering. Do not copy the problem
 * statement, examples, or anyone else's explanation.>
 *
 * Time: O(...)
 * Space: O(...)
 */
public class P<NNNN><Name> {
    // solution method(s)
}
```

## 2. Add the README row

In the README index, under the matching pattern heading, add:

```markdown
| <number> | [<Title>](https://leetcode.com/problems/<slug>/) | <Difficulty> | <Pattern> | [P<NNNN><Name>.java](src/main/java/com/saurabhjaju/leetcode/<pattern>/P<NNNN><Name>.java) | O(...) | O(...) |
```

Then update the solved count, the difficulty breakdown, and the per-pattern
summary table at the top of the README.

## 3. Add the `problems.json` entry

Append an object with the same values, keeping the file valid JSON:

```json
{
  "number": 1,
  "title": "Two Sum",
  "slug": "two-sum",
  "difficulty": "Easy",
  "pattern": "Arrays & Hashing",
  "file": "src/main/java/com/saurabhjaju/leetcode/arrays/P0001TwoSum.java",
  "time": "O(n)",
  "space": "O(n)",
  "url": "https://leetcode.com/problems/two-sum/"
}
```

## 4. Add a test

Add or extend a test class under `src/test/java/com/saurabhjaju/leetcode/`
covering the normal case plus edge cases (empty/single input, duplicates,
boundary values, unreachable target) as applicable. Expected values must be
worked out independently, not copied from the solution's output.

## 5. Verify before committing

```bash
mvn -B test
```

Check that the README solution link resolves, the `problems.json` entry
matches the file path, and the counts in the README still add up.
