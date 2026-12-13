<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0f2027,50:203a43,100:2c5364&height=220&section=header&text=LeetCode%20in%20Java&fontSize=52&fontColor=ffffff&animation=fadeIn&fontAlignY=38&desc=Original%20solutions%20by%20Saurabh%20Jaju&descAlignY=58&descSize=18" width="100%" alt="LeetCode in Java — original solutions by Saurabh Jaju"/>

<a href="https://git.io/typing-svg"><img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=22&pause=1000&color=2C9CF4&center=true&vCenter=true&width=720&lines=150+problems+solved+and+counting...;Arrays+%E2%80%A2+Two+Pointers+%E2%80%A2+Sliding+Window;Trees+%E2%80%A2+Graphs+%E2%80%A2+Dynamic+Programming;Every+solution+explained+%2B+complexity+%2B+tests;Java+21+%7C+Maven+%7C+JUnit+5+%7C+CI" alt="Typing animation: 150 problems solved and counting, patterns covered, Java 21 Maven JUnit CI"/></a>

<br/>

![Java 21](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![JUnit 5](https://img.shields.io/badge/JUnit-5-25A162?style=for-the-badge&logo=junit5&logoColor=white)
[![CI](https://github.com/saurabhjaju2418/leetcode-java-solutions/actions/workflows/ci.yml/badge.svg)](https://github.com/saurabhjaju2418/leetcode-java-solutions/actions/workflows/ci.yml)
![Solved](https://img.shields.io/badge/Solved-150-brightgreen?style=for-the-badge&logo=leetcode&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)
![Stars](https://img.shields.io/github/stars/saurabhjaju2418/leetcode-java-solutions?style=for-the-badge&logo=github)
![Forks](https://img.shields.io/github/forks/saurabhjaju2418/leetcode-java-solutions?style=for-the-badge&logo=github)
![Last commit](https://img.shields.io/github/last-commit/saurabhjaju2418/leetcode-java-solutions?style=for-the-badge&logo=git&logoColor=white)

<img src="https://skillicons.dev/icons?i=java,maven,git,github,vscode&theme=dark" alt="Java, Maven, Git, GitHub, VS Code"/>

### 🟢 31 Easy &nbsp;•&nbsp; 🟡 99 Medium &nbsp;•&nbsp; 🔴 20 Hard &nbsp;•&nbsp; 🧩 18 Patterns &nbsp;•&nbsp; ✅ Tests for all 150

</div>

Original Java 21 solutions to LeetCode problems, organised by algorithmic
pattern, with a short explanation of the approach and the time/space
complexity in every file. Built as interview preparation and as a public
record of problem-solving practice.

## What this repo is - and is not

- **It is:** my own solutions, written from scratch, with explanations in my
  own words, plus unit tests covering every solution in batches 1-7.
- **It is not:** a copy of LeetCode content. Problem statements, examples,
  and constraints are **not** reproduced here - each entry links to the
  problem on [leetcode.com](https://leetcode.com) by number and title only.
  Read the statement there, then come back for the solution.
- This project is not affiliated with or endorsed by LeetCode. LeetCode is a
  trademark of its owner.

## Progress

**Batches 1-7: 150 problems solved** - 31 Easy, 99 Medium,
20 Hard - covering the patterns below. Batch 2 completed the
**Blind 75** list and started on NeetCode 150. The plan to grow this toward
full coverage in batches is in [docs/ROADMAP.md](docs/ROADMAP.md); the recipe
for adding a new problem is in [docs/TEMPLATE.md](docs/TEMPLATE.md). A
machine-readable index of every solution lives in [problems.json](problems.json).

| Pattern | Solved | Progress |
|---------|-------:|----------|
| Arrays & Hashing | 14 | ██████████████░ |
| Two Pointers | 5 | █████░░░░░░░░░░ |
| Sliding Window | 6 | ██████░░░░░░░░░ |
| Stack | 6 | ██████░░░░░░░░░ |
| Binary Search | 7 | ███████░░░░░░░░ |
| Linked List | 11 | ███████████░░░░ |
| Trees | 15 | ███████████████ |
| Heap / Priority Queue | 7 | ███████░░░░░░░░ |
| Backtracking | 9 | █████████░░░░░░ |
| Graphs | 10 | ██████████░░░░░ |
| Advanced Graphs | 5 | █████░░░░░░░░░░ |
| Dynamic Programming | 25 | ███████████████ |
| Bit Manipulation | 6 | ██████░░░░░░░░░ |
| Intervals | 4 | ████░░░░░░░░░░░ |
| Greedy | 7 | ███████░░░░░░░░ |
| Matrix | 4 | ████░░░░░░░░░░░ |
| Trie | 3 | ███░░░░░░░░░░░░ |
| Math & Geometry | 6 | ██████░░░░░░░░░ |
| **Total** | **150** | **Blind 75 complete 🎉** |

## Index


### Arrays & Hashing (14)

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

| 88 | [Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) | Easy | Arrays & Hashing | [P0088MergeSortedArray.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0088MergeSortedArray.java) | O(m + n) | O(1) |
| 27 | [Remove Element](https://leetcode.com/problems/remove-element/) | Easy | Arrays & Hashing | [P0027RemoveElement.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0027RemoveElement.java) | O(n) | O(1) |
| 26 | [Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | Easy | Arrays & Hashing | [P0026RemoveDuplicatesFromSortedArray.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0026RemoveDuplicatesFromSortedArray.java) | O(n) | O(1) |
| 80 | [Remove Duplicates from Sorted Array II](https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/) | Medium | Arrays & Hashing | [P0080RemoveDuplicatesFromSortedArrayII.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0080RemoveDuplicatesFromSortedArrayII.java) | O(n) | O(1) |
| 169 | [Majority Element](https://leetcode.com/problems/majority-element/) | Easy | Arrays & Hashing | [P0169MajorityElement.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0169MajorityElement.java) | O(n) | O(1) |
| 189 | [Rotate Array](https://leetcode.com/problems/rotate-array/) | Medium | Arrays & Hashing | [P0189RotateArray.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0189RotateArray.java) | O(n) | O(1) |

### Two Pointers (5)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 125 | [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | Two Pointers | [P0125ValidPalindrome.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0125ValidPalindrome.java) | O(n) | O(1) |
| 167 | [Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | Medium | Two Pointers | [P0167TwoSumII.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0167TwoSumII.java) | O(n) | O(1) |
| 15 | [3Sum](https://leetcode.com/problems/3sum/) | Medium | Two Pointers | [P0015ThreeSum.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0015ThreeSum.java) | O(n^2) | O(1) extra |
| 11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | Two Pointers | [P0011ContainerWithMostWater.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0011ContainerWithMostWater.java) | O(n) | O(1) |
| 42 | [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) | Hard | Two Pointers | [P0042TrappingRainWater.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0042TrappingRainWater.java) | O(n) | O(1) |

### Sliding Window (6)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 121 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Sliding Window | [P0121BestTimeToBuyAndSellStock.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0121BestTimeToBuyAndSellStock.java) | O(n) | O(1) |
| 3 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium | Sliding Window | [P0003LongestSubstringWithoutRepeatingCharacters.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0003LongestSubstringWithoutRepeatingCharacters.java) | O(n) | O(min(n, alphabet)) |
| 424 | [Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) | Medium | Sliding Window | [P0424LongestRepeatingCharacterReplacement.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0424LongestRepeatingCharacterReplacement.java) | O(n) | O(1) |
| 76 | [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) | Hard | Sliding Window | [P0076MinimumWindowSubstring.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0076MinimumWindowSubstring.java) | O(n + m) | O(alphabet) |
| 567 | [Permutation in String](https://leetcode.com/problems/permutation-in-string/) | Medium | Sliding Window | [P0567PermutationInString.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0567PermutationInString.java) | O(n) | O(1) |
| 239 | [Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) | Hard | Sliding Window | [P0239SlidingWindowMaximum.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0239SlidingWindowMaximum.java) | O(n) | O(k) |

### Stack (6)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 20 | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Easy | Stack | [P0020ValidParentheses.java](src/main/java/com/saurabhjaju/leetcode/stack/P0020ValidParentheses.java) | O(n) | O(n) |
| 155 | [Min Stack](https://leetcode.com/problems/min-stack/) | Medium | Stack | [P0155MinStack.java](src/main/java/com/saurabhjaju/leetcode/stack/P0155MinStack.java) | O(1) per op | O(n) |
| 150 | [Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) | Medium | Stack | [P0150EvaluateReversePolishNotation.java](src/main/java/com/saurabhjaju/leetcode/stack/P0150EvaluateReversePolishNotation.java) | O(n) | O(n) |
| 739 | [Daily Temperatures](https://leetcode.com/problems/daily-temperatures/) | Medium | Stack | [P0739DailyTemperatures.java](src/main/java/com/saurabhjaju/leetcode/stack/P0739DailyTemperatures.java) | O(n) | O(n) |
| 84 | [Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/) | Hard | Stack | [P0084LargestRectangleInHistogram.java](src/main/java/com/saurabhjaju/leetcode/stack/P0084LargestRectangleInHistogram.java) | O(n) | O(n) |
| 853 | [Car Fleet](https://leetcode.com/problems/car-fleet/) | Medium | Stack | [P0853CarFleet.java](src/main/java/com/saurabhjaju/leetcode/stack/P0853CarFleet.java) | O(n log n) | O(n) |

### Binary Search (7)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 704 | [Binary Search](https://leetcode.com/problems/binary-search/) | Easy | Binary Search | [P0704BinarySearch.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0704BinarySearch.java) | O(log n) | O(1) |
| 74 | [Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) | Medium | Binary Search | [P0074SearchA2DMatrix.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0074SearchA2DMatrix.java) | O(log(m * n)) | O(1) |
| 875 | [Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/) | Medium | Binary Search | [P0875KokoEatingBananas.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0875KokoEatingBananas.java) | O(n log m) | O(1) |
| 153 | [Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | Medium | Binary Search | [P0153FindMinimumInRotatedSortedArray.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0153FindMinimumInRotatedSortedArray.java) | O(log n) | O(1) |
| 33 | [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | Medium | Binary Search | [P0033SearchInRotatedSortedArray.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0033SearchInRotatedSortedArray.java) | O(log n) | O(1) |
| 981 | [Time Based Key-Value Store](https://leetcode.com/problems/time-based-key-value-store/) | Medium | Binary Search | [P0981TimeBasedKeyValueStore.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0981TimeBasedKeyValueStore.java) | O(log n) per get | O(n) |
| 4 | [Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/) | Hard | Binary Search | [P0004MedianOfTwoSortedArrays.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0004MedianOfTwoSortedArrays.java) | O(log(min(m, n))) | O(1) |

### Linked List (11)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 206 | [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | Easy | Linked List | [P0206ReverseLinkedList.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0206ReverseLinkedList.java) | O(n) | O(1) |
| 21 | [Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | Easy | Linked List | [P0021MergeTwoSortedLists.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0021MergeTwoSortedLists.java) | O(n + m) | O(1) |
| 141 | [Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) | Easy | Linked List | [P0141LinkedListCycle.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0141LinkedListCycle.java) | O(n) | O(1) |
| 19 | [Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) | Medium | Linked List | [P0019RemoveNthNodeFromEndOfList.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0019RemoveNthNodeFromEndOfList.java) | O(n) | O(1) |
| 2 | [Add Two Numbers](https://leetcode.com/problems/add-two-numbers/) | Medium | Linked List | [P0002AddTwoNumbers.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0002AddTwoNumbers.java) | O(max(n, m)) | O(max(n, m)) |
| 23 | [Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) | Hard | Linked List | [P0023MergeKSortedLists.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0023MergeKSortedLists.java) | O(N log k) | O(k) |
| 143 | [Reorder List](https://leetcode.com/problems/reorder-list/) | Medium | Linked List | [P0143ReorderList.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0143ReorderList.java) | O(n) | O(1) |
| 138 | [Copy List with Random Pointer](https://leetcode.com/problems/copy-list-with-random-pointer/) | Medium | Linked List | [P0138CopyListWithRandomPointer.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0138CopyListWithRandomPointer.java) | O(n) | O(n) |
| 287 | [Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/) | Medium | Linked List | [P0287FindTheDuplicateNumber.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0287FindTheDuplicateNumber.java) | O(n) | O(1) |
| 146 | [LRU Cache](https://leetcode.com/problems/lru-cache/) | Medium | Linked List | [P0146LruCache.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0146LruCache.java) | O(1) per operation | O(capacity) |
| 25 | [Reverse Nodes in k-Group](https://leetcode.com/problems/reverse-nodes-in-k-group/) | Hard | Linked List | [P0025ReverseNodesInKGroup.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0025ReverseNodesInKGroup.java) | O(n) | O(1) |

### Trees (15)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 226 | [Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | Trees | [P0226InvertBinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0226InvertBinaryTree.java) | O(n) | O(h) |
| 104 | [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | Easy | Trees | [P0104MaximumDepthOfBinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0104MaximumDepthOfBinaryTree.java) | O(n) | O(h) |
| 543 | [Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) | Easy | Trees | [P0543DiameterOfBinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0543DiameterOfBinaryTree.java) | O(n) | O(h) |
| 102 | [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) | Medium | Trees | [P0102BinaryTreeLevelOrderTraversal.java](src/main/java/com/saurabhjaju/leetcode/trees/P0102BinaryTreeLevelOrderTraversal.java) | O(n) | O(n) |
| 98 | [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | Medium | Trees | [P0098ValidateBinarySearchTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0098ValidateBinarySearchTree.java) | O(n) | O(h) |
| 230 | [Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | Medium | Trees | [P0230KthSmallestElementInABST.java](src/main/java/com/saurabhjaju/leetcode/trees/P0230KthSmallestElementInABST.java) | O(h + k) | O(h) |
| 100 | [Same Tree](https://leetcode.com/problems/same-tree/) | Easy | Trees | [P0100SameTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0100SameTree.java) | O(n) | O(h) |
| 124 | [Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) | Hard | Trees | [P0124BinaryTreeMaximumPathSum.java](src/main/java/com/saurabhjaju/leetcode/trees/P0124BinaryTreeMaximumPathSum.java) | O(n) | O(h) |
| 297 | [Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) | Hard | Trees | [P0297SerializeAndDeserializeBinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0297SerializeAndDeserializeBinaryTree.java) | O(n) | O(n) |
| 572 | [Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/) | Easy | Trees | [P0572SubtreeOfAnotherTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0572SubtreeOfAnotherTree.java) | O(n * m) | O(h) |
| 105 | [Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) | Medium | Trees | [P0105ConstructBinaryTreeFromPreorderAndInorderTraversal.java](src/main/java/com/saurabhjaju/leetcode/trees/P0105ConstructBinaryTreeFromPreorderAndInorderTraversal.java) | O(n) | O(n) |
| 235 | [Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) | Medium | Trees | [P0235LowestCommonAncestorOfABinarySearchTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0235LowestCommonAncestorOfABinarySearchTree.java) | O(h) | O(1) |
| 199 | [Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/) | Medium | Trees | [P0199BinaryTreeRightSideView.java](src/main/java/com/saurabhjaju/leetcode/trees/P0199BinaryTreeRightSideView.java) | O(n) | O(h) |
| 1448 | [Count Good Nodes in Binary Tree](https://leetcode.com/problems/count-good-nodes-in-binary-tree/) | Medium | Trees | [P1448CountGoodNodesInBinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P1448CountGoodNodesInBinaryTree.java) | O(n) | O(h) |
| 110 | [Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Easy | Trees | [P0110BalancedBinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0110BalancedBinaryTree.java) | O(n) | O(h) |

### Heap / Priority Queue (7)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 703 | [Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/) | Easy | Heap / Priority Queue | [P0703KthLargestElementInAStream.java](src/main/java/com/saurabhjaju/leetcode/heap/P0703KthLargestElementInAStream.java) | O(log k) per add | O(k) |
| 1046 | [Last Stone Weight](https://leetcode.com/problems/last-stone-weight/) | Easy | Heap / Priority Queue | [P1046LastStoneWeight.java](src/main/java/com/saurabhjaju/leetcode/heap/P1046LastStoneWeight.java) | O(n log n) | O(n) |
| 973 | [K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) | Medium | Heap / Priority Queue | [P0973KClosestPointsToOrigin.java](src/main/java/com/saurabhjaju/leetcode/heap/P0973KClosestPointsToOrigin.java) | O(n log k) | O(k) |
| 295 | [Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) | Hard | Heap / Priority Queue | [P0295FindMedianFromDataStream.java](src/main/java/com/saurabhjaju/leetcode/heap/P0295FindMedianFromDataStream.java) | O(log n) per add | O(n) |
| 621 | [Task Scheduler](https://leetcode.com/problems/task-scheduler/) | Medium | Heap / Priority Queue | [P0621TaskScheduler.java](src/main/java/com/saurabhjaju/leetcode/heap/P0621TaskScheduler.java) | O(n) | O(1) |
| 215 | [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | Medium | Heap / Priority Queue | [P0215KthLargestElementInAnArray.java](src/main/java/com/saurabhjaju/leetcode/heap/P0215KthLargestElementInAnArray.java) | O(n log k) | O(k) |
| 355 | [Design Twitter](https://leetcode.com/problems/design-twitter/) | Medium | Heap / Priority Queue | [P0355DesignTwitter.java](src/main/java/com/saurabhjaju/leetcode/heap/P0355DesignTwitter.java) | O(f log f) per feed | O(users + tweets) |

### Backtracking (9)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 78 | [Subsets](https://leetcode.com/problems/subsets/) | Medium | Backtracking | [P0078Subsets.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0078Subsets.java) | O(n * 2^n) | O(n) |
| 39 | [Combination Sum](https://leetcode.com/problems/combination-sum/) | Medium | Backtracking | [P0039CombinationSum.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0039CombinationSum.java) | O(2^(target/min)) | O(target/min) |
| 46 | [Permutations](https://leetcode.com/problems/permutations/) | Medium | Backtracking | [P0046Permutations.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0046Permutations.java) | O(n * n!) | O(n) |
| 22 | [Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | Medium | Backtracking | [P0022GenerateParentheses.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0022GenerateParentheses.java) | O(4^n / sqrt(n)) | O(n) |
| 40 | [Combination Sum II](https://leetcode.com/problems/combination-sum-ii/) | Medium | Backtracking | [P0040CombinationSumII.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0040CombinationSumII.java) | O(2^n) | O(n) |
| 90 | [Subsets II](https://leetcode.com/problems/subsets-ii/) | Medium | Backtracking | [P0090SubsetsII.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0090SubsetsII.java) | O(n * 2^n) | O(n) |
| 17 | [Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) | Medium | Backtracking | [P0017LetterCombinationsOfAPhoneNumber.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0017LetterCombinationsOfAPhoneNumber.java) | O(4^n) | O(n) |
| 131 | [Palindrome Partitioning](https://leetcode.com/problems/palindrome-partitioning/) | Medium | Backtracking | [P0131PalindromePartitioning.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0131PalindromePartitioning.java) | O(n * 2^n) | O(n) |
| 51 | [N-Queens](https://leetcode.com/problems/n-queens/) | Hard | Backtracking | [P0051NQueens.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0051NQueens.java) | O(n!) | O(n^2) |

### Graphs (10)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 200 | [Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | Graphs | [P0200NumberOfIslands.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0200NumberOfIslands.java) | O(m * n) | O(m * n) |
| 207 | [Course Schedule](https://leetcode.com/problems/course-schedule/) | Medium | Graphs | [P0207CourseSchedule.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0207CourseSchedule.java) | O(V + E) | O(V + E) |
| 133 | [Clone Graph](https://leetcode.com/problems/clone-graph/) | Medium | Graphs | [P0133CloneGraph.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0133CloneGraph.java) | O(V + E) | O(V) |
| 417 | [Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) | Medium | Graphs | [P0417PacificAtlanticWaterFlow.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0417PacificAtlanticWaterFlow.java) | O(m * n) | O(m * n) |
| 695 | [Max Area of Island](https://leetcode.com/problems/max-area-of-island/) | Medium | Graphs | [P0695MaxAreaOfIsland.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0695MaxAreaOfIsland.java) | O(m * n) | O(m * n) worst-case stack |
| 130 | [Surrounded Regions](https://leetcode.com/problems/surrounded-regions/) | Medium | Graphs | [P0130SurroundedRegions.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0130SurroundedRegions.java) | O(m * n) | O(m * n) worst-case stack |
| 994 | [Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | Medium | Graphs | [P0994RottingOranges.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0994RottingOranges.java) | O(m * n) | O(m * n) |
| 210 | [Course Schedule II](https://leetcode.com/problems/course-schedule-ii/) | Medium | Graphs | [P0210CourseScheduleII.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0210CourseScheduleII.java) | O(V + E) | O(V + E) |
| 684 | [Redundant Connection](https://leetcode.com/problems/redundant-connection/) | Medium | Graphs | [P0684RedundantConnection.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0684RedundantConnection.java) | O(n * alpha(n)) | O(n) |
| 127 | [Word Ladder](https://leetcode.com/problems/word-ladder/) | Hard | Graphs | [P0127WordLadder.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0127WordLadder.java) | O(n * L^2) | O(n * L) |

### Advanced Graphs (5)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 743 | [Network Delay Time](https://leetcode.com/problems/network-delay-time/) | Medium | Advanced Graphs | [P0743NetworkDelayTime.java](src/main/java/com/saurabhjaju/leetcode/advancedgraphs/P0743NetworkDelayTime.java) | O(E log V) | O(V + E) |
| 1584 | [Min Cost to Connect All Points](https://leetcode.com/problems/min-cost-to-connect-all-points/) | Medium | Advanced Graphs | [P1584MinCostToConnectAllPoints.java](src/main/java/com/saurabhjaju/leetcode/advancedgraphs/P1584MinCostToConnectAllPoints.java) | O(n^2) | O(n) |
| 778 | [Swim in Rising Water](https://leetcode.com/problems/swim-in-rising-water/) | Hard | Advanced Graphs | [P0778SwimInWater.java](src/main/java/com/saurabhjaju/leetcode/advancedgraphs/P0778SwimInWater.java) | O(n^2 log n) | O(n^2) |
| 332 | [Reconstruct Itinerary](https://leetcode.com/problems/reconstruct-itinerary/) | Hard | Advanced Graphs | [P0332ReconstructItinerary.java](src/main/java/com/saurabhjaju/leetcode/advancedgraphs/P0332ReconstructItinerary.java) | O(E log E) | O(E) |
| 787 | [Cheapest Flights Within K Stops](https://leetcode.com/problems/cheapest-flights-within-k-stops/) | Medium | Advanced Graphs | [P0787CheapestFlightsWithinKStops.java](src/main/java/com/saurabhjaju/leetcode/advancedgraphs/P0787CheapestFlightsWithinKStops.java) | O(k * E) | O(V) |

### Dynamic Programming (25)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 70 | [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Dynamic Programming | [P0070ClimbingStairs.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0070ClimbingStairs.java) | O(n) | O(1) |
| 198 | [House Robber](https://leetcode.com/problems/house-robber/) | Medium | Dynamic Programming | [P0198HouseRobber.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0198HouseRobber.java) | O(n) | O(1) |
| 322 | [Coin Change](https://leetcode.com/problems/coin-change/) | Medium | Dynamic Programming | [P0322CoinChange.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0322CoinChange.java) | O(amount * coins) | O(amount) |
| 300 | [Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence/) | Medium | Dynamic Programming | [P0300LongestIncreasingSubsequence.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0300LongestIncreasingSubsequence.java) | O(n log n) | O(n) |
| 1143 | [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) | Medium | Dynamic Programming | [P1143LongestCommonSubsequence.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P1143LongestCommonSubsequence.java) | O(n * m) | O(m) |
| 53 | [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Dynamic Programming | [P0053MaximumSubarray.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0053MaximumSubarray.java) | O(n) | O(1) |
| 152 | [Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) | Medium | Dynamic Programming | [P0152MaximumProductSubarray.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0152MaximumProductSubarray.java) | O(n) | O(1) |
| 139 | [Word Break](https://leetcode.com/problems/word-break/) | Medium | Dynamic Programming | [P0139WordBreak.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0139WordBreak.java) | O(n^2) | O(n) |
| 377 | [Combination Sum IV](https://leetcode.com/problems/combination-sum-iv/) | Medium | Dynamic Programming | [P0377CombinationSumIV.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0377CombinationSumIV.java) | O(target * n) | O(target) |
| 213 | [House Robber II](https://leetcode.com/problems/house-robber-ii/) | Medium | Dynamic Programming | [P0213HouseRobberII.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0213HouseRobberII.java) | O(n) | O(1) |
| 91 | [Decode Ways](https://leetcode.com/problems/decode-ways/) | Medium | Dynamic Programming | [P0091DecodeWays.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0091DecodeWays.java) | O(n) | O(1) |
| 62 | [Unique Paths](https://leetcode.com/problems/unique-paths/) | Medium | Dynamic Programming | [P0062UniquePaths.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0062UniquePaths.java) | O(m * n) | O(n) |
| 5 | [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) | Medium | Dynamic Programming | [P0005LongestPalindromicSubstring.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0005LongestPalindromicSubstring.java) | O(n^2) | O(1) |
| 647 | [Palindromic Substrings](https://leetcode.com/problems/palindromic-substrings/) | Medium | Dynamic Programming | [P0647PalindromicSubstrings.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0647PalindromicSubstrings.java) | O(n^2) | O(1) |
| 746 | [Min Cost Climbing Stairs](https://leetcode.com/problems/min-cost-climbing-stairs/) | Easy | Dynamic Programming | [P0746MinCostClimbingStairs.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0746MinCostClimbingStairs.java) | O(n) | O(1) |
| 416 | [Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/) | Medium | Dynamic Programming | [P0416PartitionEqualSubsetSum.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0416PartitionEqualSubsetSum.java) | O(n * sum) | O(sum) |
| 309 | [Best Time to Buy and Sell Stock with Cooldown](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/) | Medium | Dynamic Programming | [P0309BestTimeToBuyAndSellStockWithCooldown.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0309BestTimeToBuyAndSellStockWithCooldown.java) | O(n) | O(1) |
| 518 | [Coin Change II](https://leetcode.com/problems/coin-change-ii/) | Medium | Dynamic Programming | [P0518CoinChangeII.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0518CoinChangeII.java) | O(amount * coins) | O(amount) |
| 494 | [Target Sum](https://leetcode.com/problems/target-sum/) | Medium | Dynamic Programming | [P0494TargetSum.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0494TargetSum.java) | O(n * sum) | O(sum) |
| 97 | [Interleaving String](https://leetcode.com/problems/interleaving-string/) | Medium | Dynamic Programming | [P0097InterleavingString.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0097InterleavingString.java) | O(n * m) | O(m) |
| 329 | [Longest Increasing Path in a Matrix](https://leetcode.com/problems/longest-increasing-path-in-a-matrix/) | Hard | Dynamic Programming | [P0329LongestIncreasingPathInAMatrix.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0329LongestIncreasingPathInAMatrix.java) | O(m * n) | O(m * n) |
| 115 | [Distinct Subsequences](https://leetcode.com/problems/distinct-subsequences/) | Hard | Dynamic Programming | [P0115DistinctSubsequences.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0115DistinctSubsequences.java) | O(n * m) | O(m) |
| 72 | [Edit Distance](https://leetcode.com/problems/edit-distance/) | Medium | Dynamic Programming | [P0072EditDistance.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0072EditDistance.java) | O(n * m) | O(m) |
| 312 | [Burst Balloons](https://leetcode.com/problems/burst-balloons/) | Hard | Dynamic Programming | [P0312BurstBalloons.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0312BurstBalloons.java) | O(n^3) | O(n^2) |
| 10 | [Regular Expression Matching](https://leetcode.com/problems/regular-expression-matching/) | Hard | Dynamic Programming | [P0010RegularExpressionMatching.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0010RegularExpressionMatching.java) | O(n * m) | O(n * m) |

### Bit Manipulation (6)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 371 | [Sum of Two Integers](https://leetcode.com/problems/sum-of-two-integers/) | Medium | Bit Manipulation | [P0371SumOfTwoIntegers.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0371SumOfTwoIntegers.java) | O(1) | O(1) |
| 191 | [Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) | Easy | Bit Manipulation | [P0191NumberOf1Bits.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0191NumberOf1Bits.java) | O(k) for k set bits | O(1) |
| 338 | [Counting Bits](https://leetcode.com/problems/counting-bits/) | Easy | Bit Manipulation | [P0338CountingBits.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0338CountingBits.java) | O(n) | O(n) |
| 268 | [Missing Number](https://leetcode.com/problems/missing-number/) | Easy | Bit Manipulation | [P0268MissingNumber.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0268MissingNumber.java) | O(n) | O(1) |
| 190 | [Reverse Bits](https://leetcode.com/problems/reverse-bits/) | Easy | Bit Manipulation | [P0190ReverseBits.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0190ReverseBits.java) | O(1) | O(1) |

| 136 | [Single Number](https://leetcode.com/problems/single-number/) | Easy | Bit Manipulation | [P0136SingleNumber.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0136SingleNumber.java) | O(n) | O(1) |

### Intervals (4)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 57 | [Insert Interval](https://leetcode.com/problems/insert-interval/) | Medium | Intervals | [P0057InsertInterval.java](src/main/java/com/saurabhjaju/leetcode/intervals/P0057InsertInterval.java) | O(n) | O(n) |
| 56 | [Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Medium | Intervals | [P0056MergeIntervals.java](src/main/java/com/saurabhjaju/leetcode/intervals/P0056MergeIntervals.java) | O(n log n) | O(n) |
| 435 | [Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/) | Medium | Intervals | [P0435NonOverlappingIntervals.java](src/main/java/com/saurabhjaju/leetcode/intervals/P0435NonOverlappingIntervals.java) | O(n log n) | O(1) |
| 1851 | [Minimum Interval to Include Each Query](https://leetcode.com/problems/minimum-interval-to-include-each-query/) | Hard | Intervals | [P1851MinimumIntervalToIncludeEachQuery.java](src/main/java/com/saurabhjaju/leetcode/intervals/P1851MinimumIntervalToIncludeEachQuery.java) | O((n + q) log n) | O(n + q) |

### Greedy (7)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 55 | [Jump Game](https://leetcode.com/problems/jump-game/) | Medium | Greedy | [P0055JumpGame.java](src/main/java/com/saurabhjaju/leetcode/greedy/P0055JumpGame.java) | O(n) | O(1) |
| 45 | [Jump Game II](https://leetcode.com/problems/jump-game-ii/) | Medium | Greedy | [P0045JumpGameII.java](src/main/java/com/saurabhjaju/leetcode/greedy/P0045JumpGameII.java) | O(n) | O(1) |
| 134 | [Gas Station](https://leetcode.com/problems/gas-station/) | Medium | Greedy | [P0134GasStation.java](src/main/java/com/saurabhjaju/leetcode/greedy/P0134GasStation.java) | O(n) | O(1) |
| 846 | [Hand of Straights](https://leetcode.com/problems/hand-of-straights/) | Medium | Greedy | [P0846HandOfStraights.java](src/main/java/com/saurabhjaju/leetcode/greedy/P0846HandOfStraights.java) | O(n log n) | O(n) |
| 1899 | [Merge Triplets to Form Target Triplet](https://leetcode.com/problems/merge-triplets-to-form-target-triplet/) | Medium | Greedy | [P1899MergeTripletsToFormTargetTriplet.java](src/main/java/com/saurabhjaju/leetcode/greedy/P1899MergeTripletsToFormTargetTriplet.java) | O(n) | O(1) |
| 763 | [Partition Labels](https://leetcode.com/problems/partition-labels/) | Medium | Greedy | [P0763PartitionLabels.java](src/main/java/com/saurabhjaju/leetcode/greedy/P0763PartitionLabels.java) | O(n) | O(1) |
| 678 | [Valid Parenthesis String](https://leetcode.com/problems/valid-parenthesis-string/) | Medium | Greedy | [P0678ValidParenthesisString.java](src/main/java/com/saurabhjaju/leetcode/greedy/P0678ValidParenthesisString.java) | O(n) | O(1) |

### Matrix (4)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 73 | [Set Matrix Zeroes](https://leetcode.com/problems/set-matrix-zeroes/) | Medium | Matrix | [P0073SetMatrixZeroes.java](src/main/java/com/saurabhjaju/leetcode/matrix/P0073SetMatrixZeroes.java) | O(m * n) | O(1) |
| 54 | [Spiral Matrix](https://leetcode.com/problems/spiral-matrix/) | Medium | Matrix | [P0054SpiralMatrix.java](src/main/java/com/saurabhjaju/leetcode/matrix/P0054SpiralMatrix.java) | O(m * n) | O(1) extra |
| 48 | [Rotate Image](https://leetcode.com/problems/rotate-image/) | Medium | Matrix | [P0048RotateImage.java](src/main/java/com/saurabhjaju/leetcode/matrix/P0048RotateImage.java) | O(n^2) | O(1) |
| 79 | [Word Search](https://leetcode.com/problems/word-search/) | Medium | Matrix | [P0079WordSearch.java](src/main/java/com/saurabhjaju/leetcode/matrix/P0079WordSearch.java) | O(m * n * 4^L) | O(L) |

### Trie (3)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 208 | [Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | Medium | Trie | [P0208ImplementTriePrefixTree.java](src/main/java/com/saurabhjaju/leetcode/trie/P0208ImplementTriePrefixTree.java) | O(L) per operation | O(total characters) |
| 211 | [Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) | Medium | Trie | [P0211DesignAddAndSearchWordsDataStructure.java](src/main/java/com/saurabhjaju/leetcode/trie/P0211DesignAddAndSearchWordsDataStructure.java) | O(L) add, O(26^dots) search worst case | O(total characters) |
| 212 | [Word Search II](https://leetcode.com/problems/word-search-ii/) | Hard | Trie | [P0212WordSearchII.java](src/main/java/com/saurabhjaju/leetcode/trie/P0212WordSearchII.java) | O(m * n * 4^L) | O(total characters) |

### Math & Geometry (6)

| # | Problem | Difficulty | Pattern | Solution | Time | Space |
|---|---------|------------|---------|----------|------|-------|
| 202 | [Happy Number](https://leetcode.com/problems/happy-number/) | Easy | Math & Geometry | [P0202HappyNumber.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0202HappyNumber.java) | O(log n) per step | O(1) |
| 66 | [Plus One](https://leetcode.com/problems/plus-one/) | Easy | Math & Geometry | [P0066PlusOne.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0066PlusOne.java) | O(n) | O(n) |
| 50 | [Pow(x, n)](https://leetcode.com/problems/powx-n/) | Medium | Math & Geometry | [P0050PowXN.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0050PowXN.java) | O(log n) | O(1) |

| 43 | [Multiply Strings](https://leetcode.com/problems/multiply-strings/) | Medium | Math & Geometry | [P0043MultiplyStrings.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0043MultiplyStrings.java) | O(m * n) | O(m + n) |
| 2013 | [Detect Squares](https://leetcode.com/problems/detect-squares/) | Medium | Math & Geometry | [P2013DetectSquares.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P2013DetectSquares.java) | O(n) per count | O(n) |
| 7 | [Reverse Integer](https://leetcode.com/problems/reverse-integer/) | Medium | Math & Geometry | [P0007ReverseInteger.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0007ReverseInteger.java) | O(log n) | O(1) |

## Running the tests

Requirements: JDK 21 and Maven 3.9+.

```bash
mvn -B test
```

Tests live in `src/test/java` (15 test classes, 138 test methods) and cover
all 150 solutions from batches 1 to 7, including edge cases such as empty
inputs, duplicates, and unreachable targets. CI runs the same command on every push and pull request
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
  advancedgraphs/      Advanced Graphs
  dynamicprogramming/  Dynamic Programming
  bitmanipulation/     Bit Manipulation
  intervals/           Intervals
  greedy/              Greedy
  matrix/              Matrix
  trie/                Trie
  mathgeometry/        Math & Geometry
  model/               Shared ListNode / TreeNode / Node definitions
src/test/java/         JUnit 5 tests
docs/                  Roadmap and contribution template
problems.json          Machine-readable problem index
```

Each solution file is named `P<zero-padded number><ProblemName>.java`, for
example `P0001TwoSum.java`, and opens with a header comment giving the
problem number and title, a link to LeetCode, the difficulty and pattern, my
explanation of the approach, and the complexity.

## Roadmap

Blind 75 is complete. Future batches add problems pattern by pattern
(remaining NeetCode 150 / Top Interview 150 first, then the rest by
difficulty), each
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
