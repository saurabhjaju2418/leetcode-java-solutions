<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0f2027,50:203a43,100:2c5364&height=220&section=header&text=LeetCode%20in%20Java&fontSize=52&fontColor=ffffff&animation=fadeIn&fontAlignY=38&desc=Original%20solutions%20by%20Saurabh%20Jaju&descAlignY=58&descSize=18" width="100%" alt="LeetCode in Java — original solutions by Saurabh Jaju"/>

<a href="https://git.io/typing-svg"><img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=22&pause=1000&color=2C9CF4&center=true&vCenter=true&width=720&lines=50+problems+solved+and+counting...;Arrays+%E2%80%A2+Two+Pointers+%E2%80%A2+Sliding+Window;Trees+%E2%80%A2+Graphs+%E2%80%A2+Dynamic+Programming;Every+solution+explained+%2B+complexity+%2B+tests;Java+21+%7C+Maven+%7C+JUnit+5+%7C+CI" alt="Typing animation: 50 problems solved and counting, patterns covered, Java 21 Maven JUnit CI"/></a>

<br/>

![Java 21](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![JUnit 5](https://img.shields.io/badge/JUnit-5-25A162?style=for-the-badge&logo=junit5&logoColor=white)
[![CI](https://github.com/saurabhjaju2418/leetcode-java-solutions/actions/workflows/ci.yml/badge.svg)](https://github.com/saurabhjaju2418/leetcode-java-solutions/actions/workflows/ci.yml)
![Solved](https://img.shields.io/badge/Solved-50-brightgreen?style=for-the-badge&logo=leetcode&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)
![Stars](https://img.shields.io/github/stars/saurabhjaju2418/leetcode-java-solutions?style=for-the-badge&logo=github)
![Forks](https://img.shields.io/github/forks/saurabhjaju2418/leetcode-java-solutions?style=for-the-badge&logo=github)
![Last commit](https://img.shields.io/github/last-commit/saurabhjaju2418/leetcode-java-solutions?style=for-the-badge&logo=git&logoColor=white)

<img src="https://skillicons.dev/icons?i=java,maven,git,github,vscode&theme=dark" alt="Java, Maven, Git, GitHub, VS Code"/>

### 🟢 16 Easy &nbsp;•&nbsp; 🟡 32 Medium &nbsp;•&nbsp; 🔴 2 Hard &nbsp;•&nbsp; 🧩 11 Patterns &nbsp;•&nbsp; ✅ Tests for all 50

</div>

Original Java 21 solutions to LeetCode problems, organised by algorithmic
pattern, with a short explanation of the approach and the time/space
complexity in every file. Built as interview preparation and as a public
record of problem-solving practice.

## What this repo is - and is not

- **It is:** my own solutions, written from scratch, with explanations in my
  own words, plus unit tests covering every solution in batch 1.
- **It is not:** a copy of LeetCode content. Problem statements, examples,
  and constraints are **not** reproduced here - each entry links to the
  problem on [leetcode.com](https://leetcode.com) by number and title only.
  Read the statement there, then come back for the solution.
- This project is not affiliated with or endorsed by LeetCode. LeetCode is a
  trademark of its owner.

## Progress

**Batch 1: 50 problems solved** - 16 Easy, 32 Medium, 2 Hard -
covering the core patterns below. The plan to grow this toward full coverage
in batches is in [docs/ROADMAP.md](docs/ROADMAP.md); the recipe for adding a
new problem is in [docs/TEMPLATE.md](docs/TEMPLATE.md). A machine-readable
index of every solution lives in [problems.json](problems.json).

| Pattern | Solved | Progress |
|---------|-------:|----------|
| Arrays & Hashing | 8 | ████████ |
| Two Pointers | 5 | █████░░░ |
| Sliding Window | 4 | ████░░░░ |
| Stack | 4 | ████░░░░ |
| Binary Search | 5 | █████░░░ |
| Linked List | 5 | █████░░░ |
| Trees | 6 | ██████░░ |
| Heap / Priority Queue | 3 | ███░░░░░ |
| Backtracking | 3 | ███░░░░░ |
| Graphs | 2 | ██░░░░░░ |
| Dynamic Programming | 5 | █████░░░ |
| **Total** | **50** | **Batch 1 complete 🚀** |

## Index


### Arrays & Hashing (8)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | Easy | Arrays & Hashing | [P0001TwoSum.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0001TwoSum.java) | O(n) | O(n) |
| 217 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Easy | Arrays & Hashing | [P0217ContainsDuplicate.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0217ContainsDuplicate.java) | O(n) | O(n) |
| 242 | [Valid Anagram](https://leetcode.com/problems/valid-anagram/) | Easy | Arrays & Hashing | [P0242ValidAnagram.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0242ValidAnagram.java) | O(n) | O(1) |
| 49 | [Group Anagrams](https://leetcode.com/problems/group-anagrams/) | Medium | Arrays & Hashing | [P0049GroupAnagrams.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0049GroupAnagrams.java) | O(n * k) | O(n * k) |
| 347 | [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | Arrays & Hashing | [P0347TopKFrequentElements.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0347TopKFrequentElements.java) | O(n) | O(n) |
| 238 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | Arrays & Hashing | [P0238ProductOfArrayExceptSelf.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0238ProductOfArrayExceptSelf.java) | O(n) | O(1) extra |
| 128 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | Medium | Arrays & Hashing | [P0128LongestConsecutiveSequence.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0128LongestConsecutiveSequence.java) | O(n) | O(n) |
| 36 | [Valid Sudoku](https://leetcode.com/problems/valid-sudoku/) | Medium | Arrays & Hashing | [P0036ValidSudoku.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0036ValidSudoku.java) | O(81) | O(81) |

### Two Pointers (5)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 125 | [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | Two Pointers | [P0125ValidPalindrome.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0125ValidPalindrome.java) | O(n) | O(1) |
| 167 | [Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | Medium | Two Pointers | [P0167TwoSumII.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0167TwoSumII.java) | O(n) | O(1) |
| 15 | [3Sum](https://leetcode.com/problems/3sum/) | Medium | Two Pointers | [P0015ThreeSum.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0015ThreeSum.java) | O(n^2) | O(1) extra |
| 11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | Two Pointers | [P0011ContainerWithMostWater.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0011ContainerWithMostWater.java) | O(n) | O(1) |
| 42 | [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) | Hard | Two Pointers | [P0042TrappingRainWater.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0042TrappingRainWater.java) | O(n) | O(1) |

### Sliding Window (4)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 121 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Sliding Window | [P0121BestTimeToBuyAndSellStock.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0121BestTimeToBuyAndSellStock.java) | O(n) | O(1) |
| 3 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium | Sliding Window | [P0003LongestSubstringWithoutRepeatingCharacters.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0003LongestSubstringWithoutRepeatingCharacters.java) | O(n) | O(min(n, alphabet)) |
| 424 | [Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) | Medium | Sliding Window | [P0424LongestRepeatingCharacterReplacement.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0424LongestRepeatingCharacterReplacement.java) | O(n) | O(1) |
| 76 | [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) | Hard | Sliding Window | [P0076MinimumWindowSubstring.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0076MinimumWindowSubstring.java) | O(n + m) | O(alphabet) |

### Stack (4)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 20 | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Easy | Stack | [P0020ValidParentheses.java](src/main/java/com/saurabhjaju/leetcode/stack/P0020ValidParentheses.java) | O(n) | O(n) |
| 155 | [Min Stack](https://leetcode.com/problems/min-stack/) | Medium | Stack | [P0155MinStack.java](src/main/java/com/saurabhjaju/leetcode/stack/P0155MinStack.java) | O(1) per op | O(n) |
| 150 | [Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) | Medium | Stack | [P0150EvaluateReversePolishNotation.java](src/main/java/com/saurabhjaju/leetcode/stack/P0150EvaluateReversePolishNotation.java) | O(n) | O(n) |
| 739 | [Daily Temperatures](https://leetcode.com/problems/daily-temperatures/) | Medium | Stack | [P0739DailyTemperatures.java](src/main/java/com/saurabhjaju/leetcode/stack/P0739DailyTemperatures.java) | O(n) | O(n) |

### Binary Search (5)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 704 | [Binary Search](https://leetcode.com/problems/binary-search/) | Easy | Binary Search | [P0704BinarySearch.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0704BinarySearch.java) | O(log n) | O(1) |
| 74 | [Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) | Medium | Binary Search | [P0074SearchA2DMatrix.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0074SearchA2DMatrix.java) | O(log(m * n)) | O(1) |
| 875 | [Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/) | Medium | Binary Search | [P0875KokoEatingBananas.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0875KokoEatingBananas.java) | O(n log m) | O(1) |
| 153 | [Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | Medium | Binary Search | [P0153FindMinimumInRotatedSortedArray.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0153FindMinimumInRotatedSortedArray.java) | O(log n) | O(1) |
| 33 | [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | Medium | Binary Search | [P0033SearchInRotatedSortedArray.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0033SearchInRotatedSortedArray.java) | O(log n) | O(1) |

### Linked List (5)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 206 | [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | Easy | Linked List | [P0206ReverseLinkedList.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0206ReverseLinkedList.java) | O(n) | O(1) |
| 21 | [Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | Easy | Linked List | [P0021MergeTwoSortedLists.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0021MergeTwoSortedLists.java) | O(n + m) | O(1) |
| 141 | [Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) | Easy | Linked List | [P0141LinkedListCycle.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0141LinkedListCycle.java) | O(n) | O(1) |
| 19 | [Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) | Medium | Linked List | [P0019RemoveNthNodeFromEndOfList.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0019RemoveNthNodeFromEndOfList.java) | O(n) | O(1) |
| 2 | [Add Two Numbers](https://leetcode.com/problems/add-two-numbers/) | Medium | Linked List | [P0002AddTwoNumbers.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0002AddTwoNumbers.java) | O(max(n, m)) | O(max(n, m)) |

### Trees (6)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 226 | [Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | Trees | [P0226InvertBinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0226InvertBinaryTree.java) | O(n) | O(h) |
| 104 | [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | Easy | Trees | [P0104MaximumDepthOfBinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0104MaximumDepthOfBinaryTree.java) | O(n) | O(h) |
| 543 | [Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) | Easy | Trees | [P0543DiameterOfBinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0543DiameterOfBinaryTree.java) | O(n) | O(h) |
| 102 | [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) | Medium | Trees | [P0102BinaryTreeLevelOrderTraversal.java](src/main/java/com/saurabhjaju/leetcode/trees/P0102BinaryTreeLevelOrderTraversal.java) | O(n) | O(n) |
| 98 | [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | Medium | Trees | [P0098ValidateBinarySearchTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0098ValidateBinarySearchTree.java) | O(n) | O(h) |
| 230 | [Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | Medium | Trees | [P0230KthSmallestElementInABST.java](src/main/java/com/saurabhjaju/leetcode/trees/P0230KthSmallestElementInABST.java) | O(h + k) | O(h) |

### Heap / Priority Queue (3)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 703 | [Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/) | Easy | Heap / Priority Queue | [P0703KthLargestElementInAStream.java](src/main/java/com/saurabhjaju/leetcode/heap/P0703KthLargestElementInAStream.java) | O(log k) per add | O(k) |
| 1046 | [Last Stone Weight](https://leetcode.com/problems/last-stone-weight/) | Easy | Heap / Priority Queue | [P1046LastStoneWeight.java](src/main/java/com/saurabhjaju/leetcode/heap/P1046LastStoneWeight.java) | O(n log n) | O(n) |
| 973 | [K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) | Medium | Heap / Priority Queue | [P0973KClosestPointsToOrigin.java](src/main/java/com/saurabhjaju/leetcode/heap/P0973KClosestPointsToOrigin.java) | O(n log k) | O(k) |

### Backtracking (3)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 78 | [Subsets](https://leetcode.com/problems/subsets/) | Medium | Backtracking | [P0078Subsets.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0078Subsets.java) | O(n * 2^n) | O(n) |
| 39 | [Combination Sum](https://leetcode.com/problems/combination-sum/) | Medium | Backtracking | [P0039CombinationSum.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0039CombinationSum.java) | O(2^(target/min)) | O(target/min) |
| 46 | [Permutations](https://leetcode.com/problems/permutations/) | Medium | Backtracking | [P0046Permutations.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0046Permutations.java) | O(n * n!) | O(n) |

### Graphs (2)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 200 | [Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | Graphs | [P0200NumberOfIslands.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0200NumberOfIslands.java) | O(m * n) | O(m * n) |
| 207 | [Course Schedule](https://leetcode.com/problems/course-schedule/) | Medium | Graphs | [P0207CourseSchedule.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0207CourseSchedule.java) | O(V + E) | O(V + E) |

### Dynamic Programming (5)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 70 | [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Dynamic Programming | [P0070ClimbingStairs.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0070ClimbingStairs.java) | O(n) | O(1) |
| 198 | [House Robber](https://leetcode.com/problems/house-robber/) | Medium | Dynamic Programming | [P0198HouseRobber.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0198HouseRobber.java) | O(n) | O(1) |
| 322 | [Coin Change](https://leetcode.com/problems/coin-change/) | Medium | Dynamic Programming | [P0322CoinChange.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0322CoinChange.java) | O(amount * coins) | O(amount) |
| 300 | [Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence/) | Medium | Dynamic Programming | [P0300LongestIncreasingSubsequence.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0300LongestIncreasingSubsequence.java) | O(n log n) | O(n) |
| 1143 | [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) | Medium | Dynamic Programming | [P1143LongestCommonSubsequence.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P1143LongestCommonSubsequence.java) | O(n * m) | O(m) |

## Running the tests

Requirements: JDK 21 and Maven 3.9+.

```bash
mvn -B test
```

Tests live in `src/test/java` (6 test classes, 38 test methods) and cover
all 50 batch-1 solutions, including edge cases such as empty inputs,
duplicates, and unreachable targets. CI runs the same command on every push and pull request
(see `.github/workflows/ci.yml`).

## Repository layout

```
src/main/java/com/saurabhjaju/leetcode/
  arrays/              Arrays & Hashing
  twopointers/         Two Pointers
  slidingwindow/       Sliding Window
  stack/               Stack
  binarysearch/        Binary Search
  linkedlist/          Linked List
  trees/               Trees
  heap/                Heap / Priority Queue
  backtracking/        Backtracking
  graphs/              Graphs
  dynamicprogramming/  Dynamic Programming
  model/               Shared ListNode / TreeNode definitions
src/test/java/         JUnit 5 tests
docs/                  Roadmap and contribution template
problems.json          Machine-readable problem index
```

Each solution file is named `P<zero-padded number><ProblemName>.java`, for
example `P0001TwoSum.java`, and opens with a header comment giving the
problem number and title, a link to LeetCode, the difficulty and pattern, my
explanation of the approach, and the complexity.

## Roadmap

Future batches add problems pattern by pattern (remaining Blind 75 /
NeetCode 150 / Top Interview 150 first, then the rest by difficulty), each
with the same header, index row, `problems.json` entry, and unit tests. See [docs/ROADMAP.md](docs/ROADMAP.md) for the phased
plan and its honest limits - premium-only problems and copied statements stay
out of scope.

## Author

<div align="center">

**Saurabh Jaju** — Senior Software Engineer | Java, Spring Boot, Microservices, Cloud & AI-Assisted Engineering | Dubai 🇦🇪

[![GitHub](https://img.shields.io/badge/GitHub-saurabhjaju2418-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/saurabhjaju2418)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-saurabhjaju-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/saurabhjaju)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-FF6B35?style=for-the-badge&logo=googlechrome&logoColor=white)](https://muse.ai/s/saurabh-jaju-ef70xp2xidpxhm/YMLxpOZcHkz6q7ejZBx0lxsiiAZaUWvBNpnQ0K1xmP0)

<img src="https://github-readme-stats.vercel.app/api?username=saurabhjaju2418&show_icons=true&theme=tokyonight&hide_border=true&count_private=true" alt="Saurabh Jaju GitHub stats"/>
<img src="https://github-readme-streak-stats.herokuapp.com/?user=saurabhjaju2418&theme=tokyonight&hide_border=true" alt="Saurabh Jaju GitHub streak"/>


⭐ **If this repo helps your interview prep, a star is appreciated!** ⭐

</div>

## License

MIT — see [LICENSE](LICENSE). The license covers the original code and
explanations in this repository only; it does not cover LeetCode problem
statements, which are not included here.

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:2c5364,50:203a43,100:0f2027&height=120&section=footer&animation=fadeIn" width="100%" alt=""/>
