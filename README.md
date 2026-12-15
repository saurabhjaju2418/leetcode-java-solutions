<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0f2027,50:203a43,100:2c5364&height=220&section=header&text=LeetCode%20in%20Java&fontSize=52&fontColor=ffffff&animation=fadeIn&fontAlignY=38&desc=Original%20solutions%20by%20Saurabh%20Jaju&descAlignY=58&descSize=18" width="100%" alt="LeetCode in Java — original solutions by Saurabh Jaju"/>

<a href="https://git.io/typing-svg"><img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=22&pause=1000&color=2C9CF4&center=true&vCenter=true&width=720&lines=330+problems+%E2%80%94+all+Accepted+on+LeetCode;Arrays+%E2%80%A2+Two+Pointers+%E2%80%A2+Sliding+Window;Trees+%E2%80%A2+Graphs+%E2%80%A2+Dynamic+Programming;Every+solution+explained+%2B+complexity+%2B+tests;Java+21+%7C+Maven+%7C+JUnit+5+%7C+CI" alt="Typing animation: 330 problems, all Accepted on LeetCode, patterns covered, Java 21 Maven JUnit CI"/></a>

<br/>

![Java 21](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![JUnit 5](https://img.shields.io/badge/JUnit-5-25A162?style=for-the-badge&logo=junit5&logoColor=white)
[![CI](https://github.com/saurabhjaju2418/leetcode-java-solutions/actions/workflows/ci.yml/badge.svg)](https://github.com/saurabhjaju2418/leetcode-java-solutions/actions/workflows/ci.yml)
![Accepted](https://img.shields.io/badge/LeetCode_Accepted-330%2F330-brightgreen?style=for-the-badge&logo=leetcode&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)
![Stars](https://img.shields.io/github/stars/saurabhjaju2418/leetcode-java-solutions?style=for-the-badge&logo=github)
![Forks](https://img.shields.io/github/forks/saurabhjaju2418/leetcode-java-solutions?style=for-the-badge&logo=github)
![Last commit](https://img.shields.io/github/last-commit/saurabhjaju2418/leetcode-java-solutions?style=for-the-badge&logo=git&logoColor=white)

<img src="https://skillicons.dev/icons?i=java,maven,git,github,vscode&theme=dark" alt="Java, Maven, Git, GitHub, VS Code"/>

### 🟢 79 Easy &nbsp;•&nbsp; 🟡 194 Medium &nbsp;•&nbsp; 🔴 57 Hard &nbsp;•&nbsp; 🧩 18 Patterns &nbsp;•&nbsp; ✅ Tests for all 330

</div>

Original Java 21 solutions to LeetCode problems, organised by algorithmic
pattern, with a short explanation of the approach and the time/space
complexity in every file. Built as interview preparation and as a public
record of problem-solving practice.

## What this repo is - and is not

- **It is:** my own solutions, written from scratch, with explanations in my
  own words, plus unit tests covering every solution in batches 1-25.
- **It is not:** a copy of LeetCode content. Problem statements, examples,
  and constraints are **not** reproduced here - each entry links to the
  problem on [leetcode.com](https://leetcode.com) by number and title only.
  Read the statement there, then come back for the solution.
- This project is not affiliated with or endorsed by LeetCode. LeetCode is a
  trademark of its owner.

## Progress

**Batches 1-25: 330 problems solved — all 330 uploaded to
LeetCode and Accepted (verified 15 December 2026)** - 79 Easy,
194 Medium, 57 Hard - covering the patterns below. Batch 2 completed the
**Blind 75** list and started on NeetCode 150.

> **What is Blind 75?** A famous list of 75 LeetCode problems covering the
> core interview patterns (arrays, strings, trees, graphs, dynamic
> programming, linked lists, and more). "Blind 75 complete" means this repo
> has a tested Java solution, with explanation, for every one of those 75
> problems — the core set most coding interviews draw from.

The plan to grow this toward
full coverage in batches is in [docs/ROADMAP.md](docs/ROADMAP.md); the recipe
for adding a new problem is in [docs/TEMPLATE.md](docs/TEMPLATE.md). A
machine-readable index of every solution lives in [problems.json](problems.json).

| Pattern | Solved | Progress |
|---------|-------:|----------|
| Arrays & Hashing | 44 | ███████████████ |
| Two Pointers | 12 | █████████░░░░░░ |
| Sliding Window | 10 | ████████░░░░░░░ |
| Stack | 18 | ██████████░░░░░ |
| Binary Search | 16 | ███████████░░░░ |
| Linked List | 25 | ███████████████ |
| Trees | 40 | ███████████████ |
| Heap / Priority Queue | 11 | █████████░░░░░░ |
| Backtracking | 18 | █████████████░░ |
| Graphs | 15 | █████████████░░ |
| Advanced Graphs | 5 | █████░░░░░░░░░░ |
| Dynamic Programming | 45 | ███████████████ |
| Bit Manipulation | 13 | █████████░░░░░░ |
| Intervals | 8 | ██████░░░░░░░░░ |
| Greedy | 11 | █████████░░░░░░ |
| Matrix | 9 | ███████░░░░░░░░ |
| Trie | 3 | ███░░░░░░░░░░░░ |
| Math & Geometry | 27 | ██████████░░░░░ |
| **Total** | **330** | **Blind 75 complete 🎉** |

## Index


### Arrays & Hashing (44)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | Easy | [P0001TwoSum.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0001TwoSum.java) | O(n) | O(n) |
| 217 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Easy | [P0217ContainsDuplicate.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0217ContainsDuplicate.java) | O(n) | O(n) |
| 242 | [Valid Anagram](https://leetcode.com/problems/valid-anagram/) | Easy | [P0242ValidAnagram.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0242ValidAnagram.java) | O(n) | O(1) |
| 49 | [Group Anagrams](https://leetcode.com/problems/group-anagrams/) | Medium | [P0049GroupAnagrams.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0049GroupAnagrams.java) | O(n * k) | O(n * k) |
| 347 | [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | [P0347TopKFrequentElements.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0347TopKFrequentElements.java) | O(n) | O(n) |
| 238 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | [P0238ProductOfArrayExceptSelf.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0238ProductOfArrayExceptSelf.java) | O(n) | O(1) extra |
| 128 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | Medium | [P0128LongestConsecutiveSequence.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0128LongestConsecutiveSequence.java) | O(n) | O(n) |
| 36 | [Valid Sudoku](https://leetcode.com/problems/valid-sudoku/) | Medium | [P0036ValidSudoku.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0036ValidSudoku.java) | O(81) | O(81) |
| 88 | [Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) | Easy | [P0088MergeSortedArray.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0088MergeSortedArray.java) | O(m + n) | O(1) |
| 27 | [Remove Element](https://leetcode.com/problems/remove-element/) | Easy | [P0027RemoveElement.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0027RemoveElement.java) | O(n) | O(1) |
| 26 | [Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | Easy | [P0026RemoveDuplicatesFromSortedArray.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0026RemoveDuplicatesFromSortedArray.java) | O(n) | O(1) |
| 80 | [Remove Duplicates from Sorted Array II](https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/) | Medium | [P0080RemoveDuplicatesFromSortedArrayII.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0080RemoveDuplicatesFromSortedArrayII.java) | O(n) | O(1) |
| 169 | [Majority Element](https://leetcode.com/problems/majority-element/) | Easy | [P0169MajorityElement.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0169MajorityElement.java) | O(n) | O(1) |
| 189 | [Rotate Array](https://leetcode.com/problems/rotate-array/) | Medium | [P0189RotateArray.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0189RotateArray.java) | O(n) | O(1) |
| 274 | [H-Index](https://leetcode.com/problems/h-index/) | Medium | [P0274HIndex.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0274HIndex.java) | O(n) | O(n) |
| 380 | [Insert Delete GetRandom O(1)](https://leetcode.com/problems/insert-delete-getrandom-o1/) | Medium | [P0380InsertDeleteGetRandomO1.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0380InsertDeleteGetRandomO1.java) | O(1) average per operation | O(n) |
| 58 | [Length of Last Word](https://leetcode.com/problems/length-of-last-word/) | Easy | [P0058LengthOfLastWord.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0058LengthOfLastWord.java) | O(n) | O(1) |
| 14 | [Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/) | Easy | [P0014LongestCommonPrefix.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0014LongestCommonPrefix.java) | O(n * m) | O(1) |
| 151 | [Reverse Words in a String](https://leetcode.com/problems/reverse-words-in-a-string/) | Medium | [P0151ReverseWordsInAString.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0151ReverseWordsInAString.java) | O(n) | O(n) |
| 6 | [Zigzag Conversion](https://leetcode.com/problems/zigzag-conversion/) | Medium | [P0006ZigzagConversion.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0006ZigzagConversion.java) | O(n) | O(n) |
| 28 | [Find the Index of the First Occurrence in a String](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) | Easy | [P0028FindTheIndexOfTheFirstOccurrenceInAString.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0028FindTheIndexOfTheFirstOccurrenceInAString.java) | O(n + m) | O(m) |
| 383 | [Ransom Note](https://leetcode.com/problems/ransom-note/) | Easy | [P0383RansomNote.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0383RansomNote.java) | O(n + m) | O(1) |
| 205 | [Isomorphic Strings](https://leetcode.com/problems/isomorphic-strings/) | Easy | [P0205IsomorphicStrings.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0205IsomorphicStrings.java) | O(n) | O(1) |
| 290 | [Word Pattern](https://leetcode.com/problems/word-pattern/) | Easy | [P0290WordPattern.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0290WordPattern.java) | O(n) | O(n) |
| 68 | [Text Justification](https://leetcode.com/problems/text-justification/) | Hard | [P0068TextJustification.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0068TextJustification.java) | O(n * maxWidth) | O(maxWidth) |
| 8 | [String to Integer (atoi)](https://leetcode.com/problems/string-to-integer-atoi/) | Medium | [P0008StringToIntegerAtoi.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0008StringToIntegerAtoi.java) | O(n) | O(1) |
| 65 | [Valid Number](https://leetcode.com/problems/valid-number/) | Hard | [P0065ValidNumber.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0065ValidNumber.java) | O(n) | O(1) |
| 31 | [Next Permutation](https://leetcode.com/problems/next-permutation/) | Medium | [P0031NextPermutation.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0031NextPermutation.java) | O(n) | O(1) |
| 38 | [Count and Say](https://leetcode.com/problems/count-and-say/) | Medium | [P0038CountAndSay.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0038CountAndSay.java) | O(n * L) | O(L) |
| 41 | [First Missing Positive](https://leetcode.com/problems/first-missing-positive/) | Hard | [P0041FirstMissingPositive.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0041FirstMissingPositive.java) | O(n) | O(1) |
| 164 | [Maximum Gap](https://leetcode.com/problems/maximum-gap/) | Medium | [P0164MaximumGap.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0164MaximumGap.java) | O(n) | O(n) |
| 165 | [Compare Version Numbers](https://leetcode.com/problems/compare-version-numbers/) | Medium | [P0165CompareVersionNumbers.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0165CompareVersionNumbers.java) | O(n + m) | O(n + m) |
| 214 | [Shortest Palindrome](https://leetcode.com/problems/shortest-palindrome/) | Hard | [P0214ShortestPalindrome.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0214ShortestPalindrome.java) | O(n) | O(n) |
| 219 | [Contains Duplicate II](https://leetcode.com/problems/contains-duplicate-ii/) | Easy | [P0219ContainsDuplicateII.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0219ContainsDuplicateII.java) | O(n) | O(n) |
| 229 | [Majority Element II](https://leetcode.com/problems/majority-element-ii/) | Medium | [P0229MajorityElementII.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0229MajorityElementII.java) | O(n) | O(1) |
| 299 | [Bulls and Cows](https://leetcode.com/problems/bulls-and-cows/) | Medium | [P0299BullsAndCows.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0299BullsAndCows.java) | O(n) | O(1) |
| 303 | [Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable/) | Easy | [P0303RangeSumQueryImmutable.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0303RangeSumQueryImmutable.java) | O(1) per query | O(n) |
| 307 | [Range Sum Query - Mutable](https://leetcode.com/problems/range-sum-query-mutable/) | Medium | [P0307RangeSumQueryMutable.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0307RangeSumQueryMutable.java) | O(log n) per operation | O(n) |
| 315 | [Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) | Hard | [P0315CountOfSmallerNumbersAfterSelf.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0315CountOfSmallerNumbersAfterSelf.java) | O(n log n) | O(n) |
| 324 | [Wiggle Sort II](https://leetcode.com/problems/wiggle-sort-ii/) | Medium | [P0324WiggleSortII.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0324WiggleSortII.java) | O(n log n) | O(n) |
| 334 | [Increasing Triplet Subsequence](https://leetcode.com/problems/increasing-triplet-subsequence/) | Medium | [P0334IncreasingTripletSubsequence.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0334IncreasingTripletSubsequence.java) | O(n) | O(1) |
| 336 | [Palindrome Pairs](https://leetcode.com/problems/palindrome-pairs/) | Hard | [P0336PalindromePairs.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0336PalindromePairs.java) | O(n * k^2) | O(n * k) |
| 349 | [Intersection of Two Arrays](https://leetcode.com/problems/intersection-of-two-arrays/) | Easy | [P0349IntersectionOfTwoArrays.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0349IntersectionOfTwoArrays.java) | O(n + m) | O(n) |
| 350 | [Intersection of Two Arrays II](https://leetcode.com/problems/intersection-of-two-arrays-ii/) | Easy | [P0350IntersectionOfTwoArraysII.java](src/main/java/com/saurabhjaju/leetcode/arrays/P0350IntersectionOfTwoArraysII.java) | O(n + m) | O(n) |

### Two Pointers (12)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 125 | [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | [P0125ValidPalindrome.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0125ValidPalindrome.java) | O(n) | O(1) |
| 167 | [Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | Medium | [P0167TwoSumII.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0167TwoSumII.java) | O(n) | O(1) |
| 15 | [3Sum](https://leetcode.com/problems/3sum/) | Medium | [P0015ThreeSum.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0015ThreeSum.java) | O(n^2) | O(1) extra |
| 11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | [P0011ContainerWithMostWater.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0011ContainerWithMostWater.java) | O(n) | O(1) |
| 42 | [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) | Hard | [P0042TrappingRainWater.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0042TrappingRainWater.java) | O(n) | O(1) |
| 392 | [Is Subsequence](https://leetcode.com/problems/is-subsequence/) | Easy | [P0392IsSubsequence.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0392IsSubsequence.java) | O(n + m) | O(1) |
| 75 | [Sort Colors](https://leetcode.com/problems/sort-colors/) | Medium | [P0075SortColors.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0075SortColors.java) | O(n) | O(1) |
| 16 | [3Sum Closest](https://leetcode.com/problems/3sum-closest/) | Medium | [P0016ThreeSumClosest.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0016ThreeSumClosest.java) | O(n^2) | O(1) extra |
| 18 | [4Sum](https://leetcode.com/problems/4sum/) | Medium | [P0018FourSum.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0018FourSum.java) | O(n^3) | O(1) extra |
| 283 | [Move Zeroes](https://leetcode.com/problems/move-zeroes/) | Easy | [P0283MoveZeroes.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0283MoveZeroes.java) | O(n) | O(1) |
| 344 | [Reverse String](https://leetcode.com/problems/reverse-string/) | Easy | [P0344ReverseString.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0344ReverseString.java) | O(n) | O(1) |
| 345 | [Reverse Vowels of a String](https://leetcode.com/problems/reverse-vowels-of-a-string/) | Easy | [P0345ReverseVowelsOfAString.java](src/main/java/com/saurabhjaju/leetcode/twopointers/P0345ReverseVowelsOfAString.java) | O(n) | O(n) |

### Sliding Window (10)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 121 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | [P0121BestTimeToBuyAndSellStock.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0121BestTimeToBuyAndSellStock.java) | O(n) | O(1) |
| 3 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium | [P0003LongestSubstringWithoutRepeatingCharacters.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0003LongestSubstringWithoutRepeatingCharacters.java) | O(n) | O(min(n, alphabet)) |
| 424 | [Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) | Medium | [P0424LongestRepeatingCharacterReplacement.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0424LongestRepeatingCharacterReplacement.java) | O(n) | O(1) |
| 76 | [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) | Hard | [P0076MinimumWindowSubstring.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0076MinimumWindowSubstring.java) | O(n + m) | O(alphabet) |
| 567 | [Permutation in String](https://leetcode.com/problems/permutation-in-string/) | Medium | [P0567PermutationInString.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0567PermutationInString.java) | O(n) | O(1) |
| 239 | [Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) | Hard | [P0239SlidingWindowMaximum.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0239SlidingWindowMaximum.java) | O(n) | O(k) |
| 209 | [Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) | Medium | [P0209MinimumSizeSubarraySum.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0209MinimumSizeSubarraySum.java) | O(n) | O(1) |
| 30 | [Substring with Concatenation of All Words](https://leetcode.com/problems/substring-with-concatenation-of-all-words/) | Hard | [P0030SubstringWithConcatenationOfAllWords.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0030SubstringWithConcatenationOfAllWords.java) | O(n * w) | O(k) |
| 187 | [Repeated DNA Sequences](https://leetcode.com/problems/repeated-dna-sequences/) | Medium | [P0187RepeatedDnaSequences.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0187RepeatedDnaSequences.java) | O(n) | O(n) |
| 220 | [Contains Duplicate III](https://leetcode.com/problems/contains-duplicate-iii/) | Hard | [P0220ContainsDuplicateIII.java](src/main/java/com/saurabhjaju/leetcode/slidingwindow/P0220ContainsDuplicateIII.java) | O(n log k) | O(k) |

### Stack (18)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 20 | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Easy | [P0020ValidParentheses.java](src/main/java/com/saurabhjaju/leetcode/stack/P0020ValidParentheses.java) | O(n) | O(n) |
| 155 | [Min Stack](https://leetcode.com/problems/min-stack/) | Medium | [P0155MinStack.java](src/main/java/com/saurabhjaju/leetcode/stack/P0155MinStack.java) | O(1) per op | O(n) |
| 150 | [Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) | Medium | [P0150EvaluateReversePolishNotation.java](src/main/java/com/saurabhjaju/leetcode/stack/P0150EvaluateReversePolishNotation.java) | O(n) | O(n) |
| 739 | [Daily Temperatures](https://leetcode.com/problems/daily-temperatures/) | Medium | [P0739DailyTemperatures.java](src/main/java/com/saurabhjaju/leetcode/stack/P0739DailyTemperatures.java) | O(n) | O(n) |
| 84 | [Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/) | Hard | [P0084LargestRectangleInHistogram.java](src/main/java/com/saurabhjaju/leetcode/stack/P0084LargestRectangleInHistogram.java) | O(n) | O(n) |
| 853 | [Car Fleet](https://leetcode.com/problems/car-fleet/) | Medium | [P0853CarFleet.java](src/main/java/com/saurabhjaju/leetcode/stack/P0853CarFleet.java) | O(n log n) | O(n) |
| 71 | [Simplify Path](https://leetcode.com/problems/simplify-path/) | Medium | [P0071SimplifyPath.java](src/main/java/com/saurabhjaju/leetcode/stack/P0071SimplifyPath.java) | O(n) | O(n) |
| 224 | [Basic Calculator](https://leetcode.com/problems/basic-calculator/) | Hard | [P0224BasicCalculator.java](src/main/java/com/saurabhjaju/leetcode/stack/P0224BasicCalculator.java) | O(n) | O(n) |
| 227 | [Basic Calculator II](https://leetcode.com/problems/basic-calculator-ii/) | Medium | [P0227BasicCalculatorII.java](src/main/java/com/saurabhjaju/leetcode/stack/P0227BasicCalculatorII.java) | O(n) | O(n) |
| 85 | [Maximal Rectangle](https://leetcode.com/problems/maximal-rectangle/) | Hard | [P0085MaximalRectangle.java](src/main/java/com/saurabhjaju/leetcode/stack/P0085MaximalRectangle.java) | O(rows * cols) | O(cols) |
| 32 | [Longest Valid Parentheses](https://leetcode.com/problems/longest-valid-parentheses/) | Hard | [P0032LongestValidParentheses.java](src/main/java/com/saurabhjaju/leetcode/stack/P0032LongestValidParentheses.java) | O(n) | O(n) |
| 225 | [Implement Stack using Queues](https://leetcode.com/problems/implement-stack-using-queues/) | Easy | [P0225ImplementStackUsingQueues.java](src/main/java/com/saurabhjaju/leetcode/stack/P0225ImplementStackUsingQueues.java) | O(n) push, O(1) pop/top | O(n) |
| 232 | [Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/) | Easy | [P0232ImplementQueueUsingStacks.java](src/main/java/com/saurabhjaju/leetcode/stack/P0232ImplementQueueUsingStacks.java) | O(1) amortised | O(n) |
| 284 | [Peeking Iterator](https://leetcode.com/problems/peeking-iterator/) | Medium | [P0284PeekingIterator.java](src/main/java/com/saurabhjaju/leetcode/stack/P0284PeekingIterator.java) | O(1) amortized per operation | O(1) |
| 316 | [Remove Duplicate Letters](https://leetcode.com/problems/remove-duplicate-letters/) | Medium | [P0316RemoveDuplicateLetters.java](src/main/java/com/saurabhjaju/leetcode/stack/P0316RemoveDuplicateLetters.java) | O(n) | O(1) |
| 321 | [Create Maximum Number](https://leetcode.com/problems/create-maximum-number/) | Hard | [P0321CreateMaximumNumber.java](src/main/java/com/saurabhjaju/leetcode/stack/P0321CreateMaximumNumber.java) | O(k * (m + n)) | O(m + n) |
| 331 | [Verify Preorder Serialization of a Binary Tree](https://leetcode.com/problems/verify-preorder-serialization-of-a-binary-tree/) | Medium | [P0331VerifyPreorderSerializationOfABinaryTree.java](src/main/java/com/saurabhjaju/leetcode/stack/P0331VerifyPreorderSerializationOfABinaryTree.java) | O(n) | O(1) |
| 341 | [Flatten Nested List Iterator](https://leetcode.com/problems/flatten-nested-list-iterator/) | Medium | [P0341FlattenNestedListIterator.java](src/main/java/com/saurabhjaju/leetcode/stack/P0341FlattenNestedListIterator.java) | O(1) amortized per next | O(depth) |

### Binary Search (16)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 704 | [Binary Search](https://leetcode.com/problems/binary-search/) | Easy | [P0704BinarySearch.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0704BinarySearch.java) | O(log n) | O(1) |
| 74 | [Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) | Medium | [P0074SearchA2DMatrix.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0074SearchA2DMatrix.java) | O(log(m * n)) | O(1) |
| 875 | [Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/) | Medium | [P0875KokoEatingBananas.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0875KokoEatingBananas.java) | O(n log m) | O(1) |
| 153 | [Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | Medium | [P0153FindMinimumInRotatedSortedArray.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0153FindMinimumInRotatedSortedArray.java) | O(log n) | O(1) |
| 33 | [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | Medium | [P0033SearchInRotatedSortedArray.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0033SearchInRotatedSortedArray.java) | O(log n) | O(1) |
| 981 | [Time Based Key-Value Store](https://leetcode.com/problems/time-based-key-value-store/) | Medium | [P0981TimeBasedKeyValueStore.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0981TimeBasedKeyValueStore.java) | O(log n) per get | O(n) |
| 4 | [Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/) | Hard | [P0004MedianOfTwoSortedArrays.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0004MedianOfTwoSortedArrays.java) | O(log(min(m, n))) | O(1) |
| 35 | [Search Insert Position](https://leetcode.com/problems/search-insert-position/) | Easy | [P0035SearchInsertPosition.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0035SearchInsertPosition.java) | O(log n) | O(1) |
| 162 | [Find Peak Element](https://leetcode.com/problems/find-peak-element/) | Medium | [P0162FindPeakElement.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0162FindPeakElement.java) | O(log n) | O(1) |
| 34 | [Find First and Last Position of Element in Sorted Array](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) | Medium | [P0034FindFirstAndLastPositionOfElementInSortedArray.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0034FindFirstAndLastPositionOfElementInSortedArray.java) | O(log n) | O(1) |
| 69 | [Sqrt(x)](https://leetcode.com/problems/sqrtx/) | Easy | [P0069SqrtX.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0069SqrtX.java) | O(log x) | O(1) |
| 81 | [Search in Rotated Sorted Array II](https://leetcode.com/problems/search-in-rotated-sorted-array-ii/) | Medium | [P0081SearchInRotatedSortedArrayII.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0081SearchInRotatedSortedArrayII.java) | O(n) worst case | O(1) |
| 154 | [Find Minimum in Rotated Sorted Array II](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/) | Hard | [P0154FindMinimumInRotatedSortedArrayII.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0154FindMinimumInRotatedSortedArrayII.java) | O(log n) average | O(1) |
| 240 | [Search a 2D Matrix II](https://leetcode.com/problems/search-a-2d-matrix-ii/) | Medium | [P0240SearchA2DMatrixII.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0240SearchA2DMatrixII.java) | O(m + n) | O(1) |
| 275 | [H-Index II](https://leetcode.com/problems/h-index-ii/) | Medium | [P0275HIndexII.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0275HIndexII.java) | O(log n) | O(1) |
| 278 | [First Bad Version](https://leetcode.com/problems/first-bad-version/) | Easy | [P0278FirstBadVersion.java](src/main/java/com/saurabhjaju/leetcode/binarysearch/P0278FirstBadVersion.java) | O(log n) | O(1) |

### Linked List (25)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 206 | [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | Easy | [P0206ReverseLinkedList.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0206ReverseLinkedList.java) | O(n) | O(1) |
| 21 | [Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | Easy | [P0021MergeTwoSortedLists.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0021MergeTwoSortedLists.java) | O(n + m) | O(1) |
| 141 | [Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) | Easy | [P0141LinkedListCycle.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0141LinkedListCycle.java) | O(n) | O(1) |
| 19 | [Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) | Medium | [P0019RemoveNthNodeFromEndOfList.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0019RemoveNthNodeFromEndOfList.java) | O(n) | O(1) |
| 2 | [Add Two Numbers](https://leetcode.com/problems/add-two-numbers/) | Medium | [P0002AddTwoNumbers.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0002AddTwoNumbers.java) | O(max(n, m)) | O(max(n, m)) |
| 23 | [Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) | Hard | [P0023MergeKSortedLists.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0023MergeKSortedLists.java) | O(N log k) | O(k) |
| 143 | [Reorder List](https://leetcode.com/problems/reorder-list/) | Medium | [P0143ReorderList.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0143ReorderList.java) | O(n) | O(1) |
| 138 | [Copy List with Random Pointer](https://leetcode.com/problems/copy-list-with-random-pointer/) | Medium | [P0138CopyListWithRandomPointer.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0138CopyListWithRandomPointer.java) | O(n) | O(n) |
| 287 | [Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/) | Medium | [P0287FindTheDuplicateNumber.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0287FindTheDuplicateNumber.java) | O(n) | O(1) |
| 146 | [LRU Cache](https://leetcode.com/problems/lru-cache/) | Medium | [P0146LruCache.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0146LruCache.java) | O(1) per operation | O(capacity) |
| 25 | [Reverse Nodes in k-Group](https://leetcode.com/problems/reverse-nodes-in-k-group/) | Hard | [P0025ReverseNodesInKGroup.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0025ReverseNodesInKGroup.java) | O(n) | O(1) |
| 82 | [Remove Duplicates from Sorted List II](https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/) | Medium | [P0082RemoveDuplicatesFromSortedListII.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0082RemoveDuplicatesFromSortedListII.java) | O(n) | O(1) |
| 86 | [Partition List](https://leetcode.com/problems/partition-list/) | Medium | [P0086PartitionList.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0086PartitionList.java) | O(n) | O(1) |
| 92 | [Reverse Linked List II](https://leetcode.com/problems/reverse-linked-list-ii/) | Medium | [P0092ReverseLinkedListII.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0092ReverseLinkedListII.java) | O(n) | O(1) |
| 61 | [Rotate List](https://leetcode.com/problems/rotate-list/) | Medium | [P0061RotateList.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0061RotateList.java) | O(n) | O(1) |
| 148 | [Sort List](https://leetcode.com/problems/sort-list/) | Medium | [P0148SortList.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0148SortList.java) | O(n log n) | O(log n) |
| 83 | [Remove Duplicates from Sorted List](https://leetcode.com/problems/remove-duplicates-from-sorted-list/) | Easy | [P0083RemoveDuplicatesFromSortedList.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0083RemoveDuplicatesFromSortedList.java) | O(n) | O(1) |
| 24 | [Swap Nodes in Pairs](https://leetcode.com/problems/swap-nodes-in-pairs/) | Medium | [P0024SwapNodesInPairs.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0024SwapNodesInPairs.java) | O(n) | O(1) |
| 142 | [Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/) | Medium | [P0142LinkedListCycleII.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0142LinkedListCycleII.java) | O(n) | O(1) |
| 147 | [Insertion Sort List](https://leetcode.com/problems/insertion-sort-list/) | Medium | [P0147InsertionSortList.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0147InsertionSortList.java) | O(n^2) | O(1) |
| 160 | [Intersection of Two Linked Lists](https://leetcode.com/problems/intersection-of-two-linked-lists/) | Easy | [P0160IntersectionOfTwoLinkedLists.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0160IntersectionOfTwoLinkedLists.java) | O(m + n) | O(1) |
| 203 | [Remove Linked List Elements](https://leetcode.com/problems/remove-linked-list-elements/) | Easy | [P0203RemoveLinkedListElements.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0203RemoveLinkedListElements.java) | O(n) | O(1) |
| 234 | [Palindrome Linked List](https://leetcode.com/problems/palindrome-linked-list/) | Easy | [P0234PalindromeLinkedList.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0234PalindromeLinkedList.java) | O(n) | O(1) |
| 237 | [Delete Node in a Linked List](https://leetcode.com/problems/delete-node-in-a-linked-list/) | Medium | [P0237DeleteNodeInALinkedList.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0237DeleteNodeInALinkedList.java) | O(1) | O(1) |
| 328 | [Odd Even Linked List](https://leetcode.com/problems/odd-even-linked-list/) | Medium | [P0328OddEvenLinkedList.java](src/main/java/com/saurabhjaju/leetcode/linkedlist/P0328OddEvenLinkedList.java) | O(n) | O(1) |

### Trees (40)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 226 | [Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | [P0226InvertBinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0226InvertBinaryTree.java) | O(n) | O(h) |
| 104 | [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | Easy | [P0104MaximumDepthOfBinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0104MaximumDepthOfBinaryTree.java) | O(n) | O(h) |
| 543 | [Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) | Easy | [P0543DiameterOfBinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0543DiameterOfBinaryTree.java) | O(n) | O(h) |
| 102 | [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) | Medium | [P0102BinaryTreeLevelOrderTraversal.java](src/main/java/com/saurabhjaju/leetcode/trees/P0102BinaryTreeLevelOrderTraversal.java) | O(n) | O(n) |
| 98 | [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | Medium | [P0098ValidateBinarySearchTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0098ValidateBinarySearchTree.java) | O(n) | O(h) |
| 230 | [Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | Medium | [P0230KthSmallestElementInABST.java](src/main/java/com/saurabhjaju/leetcode/trees/P0230KthSmallestElementInABST.java) | O(h + k) | O(h) |
| 100 | [Same Tree](https://leetcode.com/problems/same-tree/) | Easy | [P0100SameTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0100SameTree.java) | O(n) | O(h) |
| 124 | [Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) | Hard | [P0124BinaryTreeMaximumPathSum.java](src/main/java/com/saurabhjaju/leetcode/trees/P0124BinaryTreeMaximumPathSum.java) | O(n) | O(h) |
| 297 | [Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) | Hard | [P0297SerializeAndDeserializeBinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0297SerializeAndDeserializeBinaryTree.java) | O(n) | O(n) |
| 572 | [Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/) | Easy | [P0572SubtreeOfAnotherTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0572SubtreeOfAnotherTree.java) | O(n * m) | O(h) |
| 105 | [Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) | Medium | [P0105ConstructBinaryTreeFromPreorderAndInorderTraversal.java](src/main/java/com/saurabhjaju/leetcode/trees/P0105ConstructBinaryTreeFromPreorderAndInorderTraversal.java) | O(n) | O(n) |
| 235 | [Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) | Medium | [P0235LowestCommonAncestorOfABinarySearchTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0235LowestCommonAncestorOfABinarySearchTree.java) | O(h) | O(1) |
| 199 | [Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/) | Medium | [P0199BinaryTreeRightSideView.java](src/main/java/com/saurabhjaju/leetcode/trees/P0199BinaryTreeRightSideView.java) | O(n) | O(h) |
| 1448 | [Count Good Nodes in Binary Tree](https://leetcode.com/problems/count-good-nodes-in-binary-tree/) | Medium | [P1448CountGoodNodesInBinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P1448CountGoodNodesInBinaryTree.java) | O(n) | O(h) |
| 110 | [Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Easy | [P0110BalancedBinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0110BalancedBinaryTree.java) | O(n) | O(h) |
| 101 | [Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) | Easy | [P0101SymmetricTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0101SymmetricTree.java) | O(n) | O(h) |
| 106 | [Construct Binary Tree from Inorder and Postorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/) | Medium | [P0106ConstructBinaryTreeFromInorderAndPostorderTraversal.java](src/main/java/com/saurabhjaju/leetcode/trees/P0106ConstructBinaryTreeFromInorderAndPostorderTraversal.java) | O(n) | O(n) |
| 117 | [Populating Next Right Pointers in Each Node II](https://leetcode.com/problems/populating-next-right-pointers-in-each-node-ii/) | Medium | [P0117PopulatingNextRightPointersInEachNodeII.java](src/main/java/com/saurabhjaju/leetcode/trees/P0117PopulatingNextRightPointersInEachNodeII.java) | O(n) | O(1) extra |
| 114 | [Flatten Binary Tree to Linked List](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/) | Medium | [P0114FlattenBinaryTreeToLinkedList.java](src/main/java/com/saurabhjaju/leetcode/trees/P0114FlattenBinaryTreeToLinkedList.java) | O(n) | O(h) |
| 112 | [Path Sum](https://leetcode.com/problems/path-sum/) | Easy | [P0112PathSum.java](src/main/java/com/saurabhjaju/leetcode/trees/P0112PathSum.java) | O(n) | O(h) |
| 129 | [Sum Root to Leaf Numbers](https://leetcode.com/problems/sum-root-to-leaf-numbers/) | Medium | [P0129SumRootToLeafNumbers.java](src/main/java/com/saurabhjaju/leetcode/trees/P0129SumRootToLeafNumbers.java) | O(n) | O(h) |
| 173 | [Binary Search Tree Iterator](https://leetcode.com/problems/binary-search-tree-iterator/) | Medium | [P0173BinarySearchTreeIterator.java](src/main/java/com/saurabhjaju/leetcode/trees/P0173BinarySearchTreeIterator.java) | O(1) amortized | O(h) |
| 222 | [Count Complete Tree Nodes](https://leetcode.com/problems/count-complete-tree-nodes/) | Easy | [P0222CountCompleteTreeNodes.java](src/main/java/com/saurabhjaju/leetcode/trees/P0222CountCompleteTreeNodes.java) | O(log^2 n) | O(log n) |
| 236 | [Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) | Medium | [P0236LowestCommonAncestorOfABinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0236LowestCommonAncestorOfABinaryTree.java) | O(n) | O(h) |
| 637 | [Average of Levels in Binary Tree](https://leetcode.com/problems/average-of-levels-in-binary-tree/) | Easy | [P0637AverageOfLevelsInBinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0637AverageOfLevelsInBinaryTree.java) | O(n) | O(w) |
| 103 | [Binary Tree Zigzag Level Order Traversal](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/) | Medium | [P0103BinaryTreeZigzagLevelOrderTraversal.java](src/main/java/com/saurabhjaju/leetcode/trees/P0103BinaryTreeZigzagLevelOrderTraversal.java) | O(n) | O(w) |
| 530 | [Minimum Absolute Difference in BST](https://leetcode.com/problems/minimum-absolute-difference-in-bst/) | Easy | [P0530MinimumAbsoluteDifferenceInBST.java](src/main/java/com/saurabhjaju/leetcode/trees/P0530MinimumAbsoluteDifferenceInBST.java) | O(n) | O(h) |
| 111 | [Minimum Depth of Binary Tree](https://leetcode.com/problems/minimum-depth-of-binary-tree/) | Easy | [P0111MinimumDepthOfBinaryTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0111MinimumDepthOfBinaryTree.java) | O(n) | O(h) |
| 116 | [Populating Next Right Pointers in Each Node](https://leetcode.com/problems/populating-next-right-pointers-in-each-node/) | Medium | [P0116PopulatingNextRightPointersInEachNode.java](src/main/java/com/saurabhjaju/leetcode/trees/P0116PopulatingNextRightPointersInEachNode.java) | O(n) | O(1) extra |
| 108 | [Convert Sorted Array to Binary Search Tree](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/) | Easy | [P0108ConvertSortedArrayToBinarySearchTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0108ConvertSortedArrayToBinarySearchTree.java) | O(n) | O(log n) |
| 94 | [Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) | Easy | [P0094BinaryTreeInorderTraversal.java](src/main/java/com/saurabhjaju/leetcode/trees/P0094BinaryTreeInorderTraversal.java) | O(n) | O(h) |
| 95 | [Unique Binary Search Trees II](https://leetcode.com/problems/unique-binary-search-trees-ii/) | Medium | [P0095UniqueBinarySearchTreesII.java](src/main/java/com/saurabhjaju/leetcode/trees/P0095UniqueBinarySearchTreesII.java) | O(n * 4^n / n^(3/2)) | O(n * 4^n / n^(3/2)) |
| 99 | [Recover Binary Search Tree](https://leetcode.com/problems/recover-binary-search-tree/) | Medium | [P0099RecoverBinarySearchTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0099RecoverBinarySearchTree.java) | O(n) | O(h) |
| 107 | [Binary Tree Level Order Traversal II](https://leetcode.com/problems/binary-tree-level-order-traversal-ii/) | Medium | [P0107BinaryTreeLevelOrderTraversalII.java](src/main/java/com/saurabhjaju/leetcode/trees/P0107BinaryTreeLevelOrderTraversalII.java) | O(n) | O(w) |
| 109 | [Convert Sorted List to Binary Search Tree](https://leetcode.com/problems/convert-sorted-list-to-binary-search-tree/) | Medium | [P0109ConvertSortedListToBinarySearchTree.java](src/main/java/com/saurabhjaju/leetcode/trees/P0109ConvertSortedListToBinarySearchTree.java) | O(n) | O(n) |
| 113 | [Path Sum II](https://leetcode.com/problems/path-sum-ii/) | Medium | [P0113PathSumII.java](src/main/java/com/saurabhjaju/leetcode/trees/P0113PathSumII.java) | O(n^2) worst case | O(h) |
| 144 | [Binary Tree Preorder Traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/) | Easy | [P0144BinaryTreePreorderTraversal.java](src/main/java/com/saurabhjaju/leetcode/trees/P0144BinaryTreePreorderTraversal.java) | O(n) | O(h) |
| 145 | [Binary Tree Postorder Traversal](https://leetcode.com/problems/binary-tree-postorder-traversal/) | Easy | [P0145BinaryTreePostorderTraversal.java](src/main/java/com/saurabhjaju/leetcode/trees/P0145BinaryTreePostorderTraversal.java) | O(n) | O(h) |
| 257 | [Binary Tree Paths](https://leetcode.com/problems/binary-tree-paths/) | Easy | [P0257BinaryTreePaths.java](src/main/java/com/saurabhjaju/leetcode/trees/P0257BinaryTreePaths.java) | O(n * h) | O(h) |
| 337 | [House Robber III](https://leetcode.com/problems/house-robber-iii/) | Medium | [P0337HouseRobberIII.java](src/main/java/com/saurabhjaju/leetcode/trees/P0337HouseRobberIII.java) | O(n) | O(h) |

### Heap / Priority Queue (11)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 703 | [Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/) | Easy | [P0703KthLargestElementInAStream.java](src/main/java/com/saurabhjaju/leetcode/heap/P0703KthLargestElementInAStream.java) | O(log k) per add | O(k) |
| 1046 | [Last Stone Weight](https://leetcode.com/problems/last-stone-weight/) | Easy | [P1046LastStoneWeight.java](src/main/java/com/saurabhjaju/leetcode/heap/P1046LastStoneWeight.java) | O(n log n) | O(n) |
| 973 | [K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) | Medium | [P0973KClosestPointsToOrigin.java](src/main/java/com/saurabhjaju/leetcode/heap/P0973KClosestPointsToOrigin.java) | O(n log k) | O(k) |
| 295 | [Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) | Hard | [P0295FindMedianFromDataStream.java](src/main/java/com/saurabhjaju/leetcode/heap/P0295FindMedianFromDataStream.java) | O(log n) per add | O(n) |
| 621 | [Task Scheduler](https://leetcode.com/problems/task-scheduler/) | Medium | [P0621TaskScheduler.java](src/main/java/com/saurabhjaju/leetcode/heap/P0621TaskScheduler.java) | O(n) | O(1) |
| 215 | [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | Medium | [P0215KthLargestElementInAnArray.java](src/main/java/com/saurabhjaju/leetcode/heap/P0215KthLargestElementInAnArray.java) | O(n log k) | O(k) |
| 355 | [Design Twitter](https://leetcode.com/problems/design-twitter/) | Medium | [P0355DesignTwitter.java](src/main/java/com/saurabhjaju/leetcode/heap/P0355DesignTwitter.java) | O(f log f) per feed | O(users + tweets) |
| 373 | [Find K Pairs with Smallest Sums](https://leetcode.com/problems/find-k-pairs-with-smallest-sums/) | Medium | [P0373FindKPairsWithSmallestSums.java](src/main/java/com/saurabhjaju/leetcode/heap/P0373FindKPairsWithSmallestSums.java) | O(k log k) | O(k) |
| 502 | [IPO](https://leetcode.com/problems/ipo/) | Hard | [P0502IPO.java](src/main/java/com/saurabhjaju/leetcode/heap/P0502IPO.java) | O(n log n) | O(n) |
| 264 | [Ugly Number II](https://leetcode.com/problems/ugly-number-ii/) | Medium | [P0264UglyNumberII.java](src/main/java/com/saurabhjaju/leetcode/heap/P0264UglyNumberII.java) | O(n log n) | O(n) |
| 313 | [Super Ugly Number](https://leetcode.com/problems/super-ugly-number/) | Medium | [P0313SuperUglyNumber.java](src/main/java/com/saurabhjaju/leetcode/heap/P0313SuperUglyNumber.java) | O(n * k) | O(n) |

### Backtracking (18)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 78 | [Subsets](https://leetcode.com/problems/subsets/) | Medium | [P0078Subsets.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0078Subsets.java) | O(n * 2^n) | O(n) |
| 39 | [Combination Sum](https://leetcode.com/problems/combination-sum/) | Medium | [P0039CombinationSum.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0039CombinationSum.java) | O(2^(target/min)) | O(target/min) |
| 46 | [Permutations](https://leetcode.com/problems/permutations/) | Medium | [P0046Permutations.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0046Permutations.java) | O(n * n!) | O(n) |
| 22 | [Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | Medium | [P0022GenerateParentheses.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0022GenerateParentheses.java) | O(4^n / sqrt(n)) | O(n) |
| 40 | [Combination Sum II](https://leetcode.com/problems/combination-sum-ii/) | Medium | [P0040CombinationSumII.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0040CombinationSumII.java) | O(2^n) | O(n) |
| 90 | [Subsets II](https://leetcode.com/problems/subsets-ii/) | Medium | [P0090SubsetsII.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0090SubsetsII.java) | O(n * 2^n) | O(n) |
| 17 | [Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) | Medium | [P0017LetterCombinationsOfAPhoneNumber.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0017LetterCombinationsOfAPhoneNumber.java) | O(4^n) | O(n) |
| 131 | [Palindrome Partitioning](https://leetcode.com/problems/palindrome-partitioning/) | Medium | [P0131PalindromePartitioning.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0131PalindromePartitioning.java) | O(n * 2^n) | O(n) |
| 51 | [N-Queens](https://leetcode.com/problems/n-queens/) | Hard | [P0051NQueens.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0051NQueens.java) | O(n!) | O(n^2) |
| 77 | [Combinations](https://leetcode.com/problems/combinations/) | Medium | [P0077Combinations.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0077Combinations.java) | O(k * C(n, k)) | O(k) |
| 52 | [N-Queens II](https://leetcode.com/problems/n-queens-ii/) | Hard | [P0052NQueensII.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0052NQueensII.java) | O(n!) | O(n) |
| 47 | [Permutations II](https://leetcode.com/problems/permutations-ii/) | Medium | [P0047PermutationsII.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0047PermutationsII.java) | O(n * n!) | O(n) |
| 93 | [Restore IP Addresses](https://leetcode.com/problems/restore-ip-addresses/) | Medium | [P0093RestoreIpAddresses.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0093RestoreIpAddresses.java) | O(1) | O(1) |
| 37 | [Sudoku Solver](https://leetcode.com/problems/sudoku-solver/) | Hard | [P0037SudokuSolver.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0037SudokuSolver.java) | O(9^k) | O(81) |
| 216 | [Combination Sum III](https://leetcode.com/problems/combination-sum-iii/) | Medium | [P0216CombinationSumIII.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0216CombinationSumIII.java) | O(C(9, k)) | O(k) |
| 282 | [Expression Add Operators](https://leetcode.com/problems/expression-add-operators/) | Hard | [P0282ExpressionAddOperators.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0282ExpressionAddOperators.java) | O(n * 4^n) | O(n) |
| 301 | [Remove Invalid Parentheses](https://leetcode.com/problems/remove-invalid-parentheses/) | Hard | [P0301RemoveInvalidParentheses.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0301RemoveInvalidParentheses.java) | O(n * 2^n) | O(n * 2^n) |
| 306 | [Additive Number](https://leetcode.com/problems/additive-number/) | Medium | [P0306AdditiveNumber.java](src/main/java/com/saurabhjaju/leetcode/backtracking/P0306AdditiveNumber.java) | O(n^3) | O(n) |

### Graphs (15)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 200 | [Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | [P0200NumberOfIslands.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0200NumberOfIslands.java) | O(m * n) | O(m * n) |
| 207 | [Course Schedule](https://leetcode.com/problems/course-schedule/) | Medium | [P0207CourseSchedule.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0207CourseSchedule.java) | O(V + E) | O(V + E) |
| 133 | [Clone Graph](https://leetcode.com/problems/clone-graph/) | Medium | [P0133CloneGraph.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0133CloneGraph.java) | O(V + E) | O(V) |
| 417 | [Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) | Medium | [P0417PacificAtlanticWaterFlow.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0417PacificAtlanticWaterFlow.java) | O(m * n) | O(m * n) |
| 695 | [Max Area of Island](https://leetcode.com/problems/max-area-of-island/) | Medium | [P0695MaxAreaOfIsland.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0695MaxAreaOfIsland.java) | O(m * n) | O(m * n) worst-case stack |
| 130 | [Surrounded Regions](https://leetcode.com/problems/surrounded-regions/) | Medium | [P0130SurroundedRegions.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0130SurroundedRegions.java) | O(m * n) | O(m * n) worst-case stack |
| 994 | [Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | Medium | [P0994RottingOranges.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0994RottingOranges.java) | O(m * n) | O(m * n) |
| 210 | [Course Schedule II](https://leetcode.com/problems/course-schedule-ii/) | Medium | [P0210CourseScheduleII.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0210CourseScheduleII.java) | O(V + E) | O(V + E) |
| 684 | [Redundant Connection](https://leetcode.com/problems/redundant-connection/) | Medium | [P0684RedundantConnection.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0684RedundantConnection.java) | O(n * alpha(n)) | O(n) |
| 127 | [Word Ladder](https://leetcode.com/problems/word-ladder/) | Hard | [P0127WordLadder.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0127WordLadder.java) | O(n * L^2) | O(n * L) |
| 399 | [Evaluate Division](https://leetcode.com/problems/evaluate-division/) | Medium | [P0399EvaluateDivision.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0399EvaluateDivision.java) | O(q * (v + e)) | O(v + e) |
| 909 | [Snakes and Ladders](https://leetcode.com/problems/snakes-and-ladders/) | Medium | [P0909SnakesAndLadders.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0909SnakesAndLadders.java) | O(n^2) | O(n^2) |
| 433 | [Minimum Genetic Mutation](https://leetcode.com/problems/minimum-genetic-mutation/) | Medium | [P0433MinimumGeneticMutation.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0433MinimumGeneticMutation.java) | O(b * L) | O(b) |
| 126 | [Word Ladder II](https://leetcode.com/problems/word-ladder-ii/) | Hard | [P0126WordLadderII.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0126WordLadderII.java) | O(n * L^2) | O(n * L) |
| 310 | [Minimum Height Trees](https://leetcode.com/problems/minimum-height-trees/) | Medium | [P0310MinimumHeightTrees.java](src/main/java/com/saurabhjaju/leetcode/graphs/P0310MinimumHeightTrees.java) | O(n) | O(n) |

### Advanced Graphs (5)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 743 | [Network Delay Time](https://leetcode.com/problems/network-delay-time/) | Medium | [P0743NetworkDelayTime.java](src/main/java/com/saurabhjaju/leetcode/advancedgraphs/P0743NetworkDelayTime.java) | O(E log V) | O(V + E) |
| 1584 | [Min Cost to Connect All Points](https://leetcode.com/problems/min-cost-to-connect-all-points/) | Medium | [P1584MinCostToConnectAllPoints.java](src/main/java/com/saurabhjaju/leetcode/advancedgraphs/P1584MinCostToConnectAllPoints.java) | O(n^2) | O(n) |
| 778 | [Swim in Rising Water](https://leetcode.com/problems/swim-in-rising-water/) | Hard | [P0778SwimInWater.java](src/main/java/com/saurabhjaju/leetcode/advancedgraphs/P0778SwimInWater.java) | O(n^2 log n) | O(n^2) |
| 332 | [Reconstruct Itinerary](https://leetcode.com/problems/reconstruct-itinerary/) | Hard | [P0332ReconstructItinerary.java](src/main/java/com/saurabhjaju/leetcode/advancedgraphs/P0332ReconstructItinerary.java) | O(E log E) | O(E) |
| 787 | [Cheapest Flights Within K Stops](https://leetcode.com/problems/cheapest-flights-within-k-stops/) | Medium | [P0787CheapestFlightsWithinKStops.java](src/main/java/com/saurabhjaju/leetcode/advancedgraphs/P0787CheapestFlightsWithinKStops.java) | O(k * E) | O(V) |

### Dynamic Programming (45)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 70 | [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | [P0070ClimbingStairs.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0070ClimbingStairs.java) | O(n) | O(1) |
| 198 | [House Robber](https://leetcode.com/problems/house-robber/) | Medium | [P0198HouseRobber.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0198HouseRobber.java) | O(n) | O(1) |
| 322 | [Coin Change](https://leetcode.com/problems/coin-change/) | Medium | [P0322CoinChange.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0322CoinChange.java) | O(amount * coins) | O(amount) |
| 300 | [Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence/) | Medium | [P0300LongestIncreasingSubsequence.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0300LongestIncreasingSubsequence.java) | O(n log n) | O(n) |
| 1143 | [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) | Medium | [P1143LongestCommonSubsequence.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P1143LongestCommonSubsequence.java) | O(n * m) | O(m) |
| 53 | [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | [P0053MaximumSubarray.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0053MaximumSubarray.java) | O(n) | O(1) |
| 152 | [Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) | Medium | [P0152MaximumProductSubarray.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0152MaximumProductSubarray.java) | O(n) | O(1) |
| 139 | [Word Break](https://leetcode.com/problems/word-break/) | Medium | [P0139WordBreak.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0139WordBreak.java) | O(n^2) | O(n) |
| 377 | [Combination Sum IV](https://leetcode.com/problems/combination-sum-iv/) | Medium | [P0377CombinationSumIV.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0377CombinationSumIV.java) | O(target * n) | O(target) |
| 213 | [House Robber II](https://leetcode.com/problems/house-robber-ii/) | Medium | [P0213HouseRobberII.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0213HouseRobberII.java) | O(n) | O(1) |
| 91 | [Decode Ways](https://leetcode.com/problems/decode-ways/) | Medium | [P0091DecodeWays.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0091DecodeWays.java) | O(n) | O(1) |
| 62 | [Unique Paths](https://leetcode.com/problems/unique-paths/) | Medium | [P0062UniquePaths.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0062UniquePaths.java) | O(m * n) | O(n) |
| 5 | [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) | Medium | [P0005LongestPalindromicSubstring.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0005LongestPalindromicSubstring.java) | O(n^2) | O(1) |
| 647 | [Palindromic Substrings](https://leetcode.com/problems/palindromic-substrings/) | Medium | [P0647PalindromicSubstrings.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0647PalindromicSubstrings.java) | O(n^2) | O(1) |
| 746 | [Min Cost Climbing Stairs](https://leetcode.com/problems/min-cost-climbing-stairs/) | Easy | [P0746MinCostClimbingStairs.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0746MinCostClimbingStairs.java) | O(n) | O(1) |
| 416 | [Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/) | Medium | [P0416PartitionEqualSubsetSum.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0416PartitionEqualSubsetSum.java) | O(n * sum) | O(sum) |
| 309 | [Best Time to Buy and Sell Stock with Cooldown](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/) | Medium | [P0309BestTimeToBuyAndSellStockWithCooldown.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0309BestTimeToBuyAndSellStockWithCooldown.java) | O(n) | O(1) |
| 518 | [Coin Change II](https://leetcode.com/problems/coin-change-ii/) | Medium | [P0518CoinChangeII.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0518CoinChangeII.java) | O(amount * coins) | O(amount) |
| 494 | [Target Sum](https://leetcode.com/problems/target-sum/) | Medium | [P0494TargetSum.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0494TargetSum.java) | O(n * sum) | O(sum) |
| 97 | [Interleaving String](https://leetcode.com/problems/interleaving-string/) | Medium | [P0097InterleavingString.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0097InterleavingString.java) | O(n * m) | O(m) |
| 329 | [Longest Increasing Path in a Matrix](https://leetcode.com/problems/longest-increasing-path-in-a-matrix/) | Hard | [P0329LongestIncreasingPathInAMatrix.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0329LongestIncreasingPathInAMatrix.java) | O(m * n) | O(m * n) |
| 115 | [Distinct Subsequences](https://leetcode.com/problems/distinct-subsequences/) | Hard | [P0115DistinctSubsequences.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0115DistinctSubsequences.java) | O(n * m) | O(m) |
| 72 | [Edit Distance](https://leetcode.com/problems/edit-distance/) | Medium | [P0072EditDistance.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0072EditDistance.java) | O(n * m) | O(m) |
| 312 | [Burst Balloons](https://leetcode.com/problems/burst-balloons/) | Hard | [P0312BurstBalloons.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0312BurstBalloons.java) | O(n^3) | O(n^2) |
| 10 | [Regular Expression Matching](https://leetcode.com/problems/regular-expression-matching/) | Hard | [P0010RegularExpressionMatching.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0010RegularExpressionMatching.java) | O(n * m) | O(n * m) |
| 918 | [Maximum Sum Circular Subarray](https://leetcode.com/problems/maximum-sum-circular-subarray/) | Medium | [P0918MaximumSumCircularSubarray.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0918MaximumSumCircularSubarray.java) | O(n) | O(1) |
| 120 | [Triangle](https://leetcode.com/problems/triangle/) | Medium | [P0120Triangle.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0120Triangle.java) | O(n^2) | O(n) |
| 63 | [Unique Paths II](https://leetcode.com/problems/unique-paths-ii/) | Medium | [P0063UniquePathsII.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0063UniquePathsII.java) | O(m * n) | O(n) |
| 64 | [Minimum Path Sum](https://leetcode.com/problems/minimum-path-sum/) | Medium | [P0064MinimumPathSum.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0064MinimumPathSum.java) | O(m * n) | O(n) |
| 123 | [Best Time to Buy and Sell Stock III](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/) | Hard | [P0123BestTimeToBuyAndSellStockIII.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0123BestTimeToBuyAndSellStockIII.java) | O(n) | O(1) |
| 188 | [Best Time to Buy and Sell Stock IV](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/) | Hard | [P0188BestTimeToBuyAndSellStockIV.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0188BestTimeToBuyAndSellStockIV.java) | O(k * n) | O(k) |
| 118 | [Pascal's Triangle](https://leetcode.com/problems/pascals-triangle/) | Easy | [P0118PascalsTriangle.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0118PascalsTriangle.java) | O(n^2) | O(n^2) |
| 87 | [Scramble String](https://leetcode.com/problems/scramble-string/) | Hard | [P0087ScrambleString.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0087ScrambleString.java) | O(n^4) | O(n^3) |
| 44 | [Wildcard Matching](https://leetcode.com/problems/wildcard-matching/) | Hard | [P0044WildcardMatching.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0044WildcardMatching.java) | O(n * m) | O(1) |
| 96 | [Unique Binary Search Trees](https://leetcode.com/problems/unique-binary-search-trees/) | Medium | [P0096UniqueBinarySearchTrees.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0096UniqueBinarySearchTrees.java) | O(n^2) | O(n) |
| 119 | [Pascal's Triangle II](https://leetcode.com/problems/pascals-triangle-ii/) | Easy | [P0119PascalsTriangleII.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0119PascalsTriangleII.java) | O(n^2) | O(n) |
| 132 | [Palindrome Partitioning II](https://leetcode.com/problems/palindrome-partitioning-ii/) | Hard | [P0132PalindromePartitioningII.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0132PalindromePartitioningII.java) | O(n^2) | O(n^2) |
| 140 | [Word Break II](https://leetcode.com/problems/word-break-ii/) | Hard | [P0140WordBreakII.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0140WordBreakII.java) | O(n^2 + output) | O(n^2 + output) |
| 174 | [Dungeon Game](https://leetcode.com/problems/dungeon-game/) | Hard | [P0174DungeonGame.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0174DungeonGame.java) | O(m * n) | O(n) |
| 221 | [Maximal Square](https://leetcode.com/problems/maximal-square/) | Medium | [P0221MaximalSquare.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0221MaximalSquare.java) | O(m * n) | O(n) |
| 241 | [Different Ways to Add Parentheses](https://leetcode.com/problems/different-ways-to-add-parentheses/) | Medium | [P0241DifferentWaysToAddParentheses.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0241DifferentWaysToAddParentheses.java) | O(Catalan(n)) | O(Catalan(n)) |
| 279 | [Perfect Squares](https://leetcode.com/problems/perfect-squares/) | Medium | [P0279PerfectSquares.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0279PerfectSquares.java) | O(n * sqrt(n)) | O(n) |
| 343 | [Integer Break](https://leetcode.com/problems/integer-break/) | Medium | [P0343IntegerBreak.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0343IntegerBreak.java) | O(n) | O(1) |
| 354 | [Russian Doll Envelopes](https://leetcode.com/problems/russian-doll-envelopes/) | Hard | [P0354RussianDollEnvelopes.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0354RussianDollEnvelopes.java) | O(n log n) | O(n) |
| 357 | [Count Numbers with Unique Digits](https://leetcode.com/problems/count-numbers-with-unique-digits/) | Medium | [P0357CountNumbersWithUniqueDigits.java](src/main/java/com/saurabhjaju/leetcode/dynamicprogramming/P0357CountNumbersWithUniqueDigits.java) | O(n) | O(1) |

### Bit Manipulation (13)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 371 | [Sum of Two Integers](https://leetcode.com/problems/sum-of-two-integers/) | Medium | [P0371SumOfTwoIntegers.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0371SumOfTwoIntegers.java) | O(1) | O(1) |
| 191 | [Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) | Easy | [P0191NumberOf1Bits.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0191NumberOf1Bits.java) | O(k) for k set bits | O(1) |
| 338 | [Counting Bits](https://leetcode.com/problems/counting-bits/) | Easy | [P0338CountingBits.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0338CountingBits.java) | O(n) | O(n) |
| 268 | [Missing Number](https://leetcode.com/problems/missing-number/) | Easy | [P0268MissingNumber.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0268MissingNumber.java) | O(n) | O(1) |
| 190 | [Reverse Bits](https://leetcode.com/problems/reverse-bits/) | Easy | [P0190ReverseBits.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0190ReverseBits.java) | O(1) | O(1) |
| 136 | [Single Number](https://leetcode.com/problems/single-number/) | Easy | [P0136SingleNumber.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0136SingleNumber.java) | O(n) | O(1) |
| 67 | [Add Binary](https://leetcode.com/problems/add-binary/) | Easy | [P0067AddBinary.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0067AddBinary.java) | O(n) | O(n) |
| 137 | [Single Number II](https://leetcode.com/problems/single-number-ii/) | Medium | [P0137SingleNumberII.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0137SingleNumberII.java) | O(n) | O(1) |
| 89 | [Gray Code](https://leetcode.com/problems/gray-code/) | Medium | [P0089GrayCode.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0089GrayCode.java) | O(2^n) | O(1) extra |
| 201 | [Bitwise AND of Numbers Range](https://leetcode.com/problems/bitwise-and-of-numbers-range/) | Medium | [P0201BitwiseAndOfNumbersRange.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0201BitwiseAndOfNumbersRange.java) | O(log n) | O(1) |
| 231 | [Power of Two](https://leetcode.com/problems/power-of-two/) | Easy | [P0231PowerOfTwo.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0231PowerOfTwo.java) | O(1) | O(1) |
| 260 | [Single Number III](https://leetcode.com/problems/single-number-iii/) | Medium | [P0260SingleNumberIII.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0260SingleNumberIII.java) | O(n) | O(1) |
| 318 | [Maximum Product of Word Lengths](https://leetcode.com/problems/maximum-product-of-word-lengths/) | Medium | [P0318MaximumProductOfWordLengths.java](src/main/java/com/saurabhjaju/leetcode/bitmanipulation/P0318MaximumProductOfWordLengths.java) | O(n^2 + total length) | O(n) |

### Intervals (8)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 57 | [Insert Interval](https://leetcode.com/problems/insert-interval/) | Medium | [P0057InsertInterval.java](src/main/java/com/saurabhjaju/leetcode/intervals/P0057InsertInterval.java) | O(n) | O(n) |
| 56 | [Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Medium | [P0056MergeIntervals.java](src/main/java/com/saurabhjaju/leetcode/intervals/P0056MergeIntervals.java) | O(n log n) | O(n) |
| 435 | [Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/) | Medium | [P0435NonOverlappingIntervals.java](src/main/java/com/saurabhjaju/leetcode/intervals/P0435NonOverlappingIntervals.java) | O(n log n) | O(1) |
| 1851 | [Minimum Interval to Include Each Query](https://leetcode.com/problems/minimum-interval-to-include-each-query/) | Hard | [P1851MinimumIntervalToIncludeEachQuery.java](src/main/java/com/saurabhjaju/leetcode/intervals/P1851MinimumIntervalToIncludeEachQuery.java) | O((n + q) log n) | O(n + q) |
| 228 | [Summary Ranges](https://leetcode.com/problems/summary-ranges/) | Easy | [P0228SummaryRanges.java](src/main/java/com/saurabhjaju/leetcode/intervals/P0228SummaryRanges.java) | O(n) | O(n) |
| 452 | [Minimum Number of Arrows to Burst Balloons](https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/) | Medium | [P0452MinimumNumberOfArrowsToBurstBalloons.java](src/main/java/com/saurabhjaju/leetcode/intervals/P0452MinimumNumberOfArrowsToBurstBalloons.java) | O(n log n) | O(1) extra |
| 218 | [The Skyline Problem](https://leetcode.com/problems/the-skyline-problem/) | Hard | [P0218TheSkylineProblem.java](src/main/java/com/saurabhjaju/leetcode/intervals/P0218TheSkylineProblem.java) | O(n log n) | O(n) |
| 352 | [Data Stream as Disjoint Intervals](https://leetcode.com/problems/data-stream-as-disjoint-intervals/) | Hard | [P0352DataStreamAsDisjointIntervals.java](src/main/java/com/saurabhjaju/leetcode/intervals/P0352DataStreamAsDisjointIntervals.java) | O(log n) per addNum | O(n) |

### Greedy (11)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 55 | [Jump Game](https://leetcode.com/problems/jump-game/) | Medium | [P0055JumpGame.java](src/main/java/com/saurabhjaju/leetcode/greedy/P0055JumpGame.java) | O(n) | O(1) |
| 45 | [Jump Game II](https://leetcode.com/problems/jump-game-ii/) | Medium | [P0045JumpGameII.java](src/main/java/com/saurabhjaju/leetcode/greedy/P0045JumpGameII.java) | O(n) | O(1) |
| 134 | [Gas Station](https://leetcode.com/problems/gas-station/) | Medium | [P0134GasStation.java](src/main/java/com/saurabhjaju/leetcode/greedy/P0134GasStation.java) | O(n) | O(1) |
| 846 | [Hand of Straights](https://leetcode.com/problems/hand-of-straights/) | Medium | [P0846HandOfStraights.java](src/main/java/com/saurabhjaju/leetcode/greedy/P0846HandOfStraights.java) | O(n log n) | O(n) |
| 1899 | [Merge Triplets to Form Target Triplet](https://leetcode.com/problems/merge-triplets-to-form-target-triplet/) | Medium | [P1899MergeTripletsToFormTargetTriplet.java](src/main/java/com/saurabhjaju/leetcode/greedy/P1899MergeTripletsToFormTargetTriplet.java) | O(n) | O(1) |
| 763 | [Partition Labels](https://leetcode.com/problems/partition-labels/) | Medium | [P0763PartitionLabels.java](src/main/java/com/saurabhjaju/leetcode/greedy/P0763PartitionLabels.java) | O(n) | O(1) |
| 678 | [Valid Parenthesis String](https://leetcode.com/problems/valid-parenthesis-string/) | Medium | [P0678ValidParenthesisString.java](src/main/java/com/saurabhjaju/leetcode/greedy/P0678ValidParenthesisString.java) | O(n) | O(1) |
| 135 | [Candy](https://leetcode.com/problems/candy/) | Hard | [P0135Candy.java](src/main/java/com/saurabhjaju/leetcode/greedy/P0135Candy.java) | O(n) | O(n) |
| 122 | [Best Time to Buy and Sell Stock II](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/) | Medium | [P0122BestTimeToBuyAndSellStockII.java](src/main/java/com/saurabhjaju/leetcode/greedy/P0122BestTimeToBuyAndSellStockII.java) | O(n) | O(1) |
| 179 | [Largest Number](https://leetcode.com/problems/largest-number/) | Medium | [P0179LargestNumber.java](src/main/java/com/saurabhjaju/leetcode/greedy/P0179LargestNumber.java) | O(n log n * k) | O(n * k) |
| 330 | [Patching Array](https://leetcode.com/problems/patching-array/) | Hard | [P0330PatchingArray.java](src/main/java/com/saurabhjaju/leetcode/greedy/P0330PatchingArray.java) | O(n + log target) | O(1) |

### Matrix (9)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 73 | [Set Matrix Zeroes](https://leetcode.com/problems/set-matrix-zeroes/) | Medium | [P0073SetMatrixZeroes.java](src/main/java/com/saurabhjaju/leetcode/matrix/P0073SetMatrixZeroes.java) | O(m * n) | O(1) |
| 54 | [Spiral Matrix](https://leetcode.com/problems/spiral-matrix/) | Medium | [P0054SpiralMatrix.java](src/main/java/com/saurabhjaju/leetcode/matrix/P0054SpiralMatrix.java) | O(m * n) | O(1) extra |
| 48 | [Rotate Image](https://leetcode.com/problems/rotate-image/) | Medium | [P0048RotateImage.java](src/main/java/com/saurabhjaju/leetcode/matrix/P0048RotateImage.java) | O(n^2) | O(1) |
| 79 | [Word Search](https://leetcode.com/problems/word-search/) | Medium | [P0079WordSearch.java](src/main/java/com/saurabhjaju/leetcode/matrix/P0079WordSearch.java) | O(m * n * 4^L) | O(L) |
| 289 | [Game of Life](https://leetcode.com/problems/game-of-life/) | Medium | [P0289GameOfLife.java](src/main/java/com/saurabhjaju/leetcode/matrix/P0289GameOfLife.java) | O(m * n) | O(1) extra |
| 427 | [Construct Quad Tree](https://leetcode.com/problems/construct-quad-tree/) | Medium | [P0427ConstructQuadTree.java](src/main/java/com/saurabhjaju/leetcode/matrix/P0427ConstructQuadTree.java) | O(n^2) | O(n^2) |
| 59 | [Spiral Matrix II](https://leetcode.com/problems/spiral-matrix-ii/) | Medium | [P0059SpiralMatrixII.java](src/main/java/com/saurabhjaju/leetcode/matrix/P0059SpiralMatrixII.java) | O(n^2) | O(1) extra |
| 304 | [Range Sum Query 2D - Immutable](https://leetcode.com/problems/range-sum-query-2d-immutable/) | Medium | [P0304RangeSumQuery2DImmutable.java](src/main/java/com/saurabhjaju/leetcode/matrix/P0304RangeSumQuery2DImmutable.java) | O(1) per query | O(m * n) |
| 363 | [Max Sum of Rectangle No Larger Than K](https://leetcode.com/problems/max-sum-of-rectangle-no-larger-than-k/) | Hard | [P0363MaxSumOfRectangleNoLargerThanK.java](src/main/java/com/saurabhjaju/leetcode/matrix/P0363MaxSumOfRectangleNoLargerThanK.java) | O(c^2 * r log r) | O(r) |

### Trie (3)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 208 | [Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | Medium | [P0208ImplementTriePrefixTree.java](src/main/java/com/saurabhjaju/leetcode/trie/P0208ImplementTriePrefixTree.java) | O(L) per operation | O(total characters) |
| 211 | [Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) | Medium | [P0211DesignAddAndSearchWordsDataStructure.java](src/main/java/com/saurabhjaju/leetcode/trie/P0211DesignAddAndSearchWordsDataStructure.java) | O(L) add, O(26^dots) search worst case | O(total characters) |
| 212 | [Word Search II](https://leetcode.com/problems/word-search-ii/) | Hard | [P0212WordSearchII.java](src/main/java/com/saurabhjaju/leetcode/trie/P0212WordSearchII.java) | O(m * n * 4^L) | O(total characters) |

### Math & Geometry (27)

| # | Problem | Difficulty | Solution | Time | Space |
|---|---------|------------|----------|------|-------|
| 202 | [Happy Number](https://leetcode.com/problems/happy-number/) | Easy | [P0202HappyNumber.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0202HappyNumber.java) | O(log n) per step | O(1) |
| 66 | [Plus One](https://leetcode.com/problems/plus-one/) | Easy | [P0066PlusOne.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0066PlusOne.java) | O(n) | O(n) |
| 50 | [Pow(x, n)](https://leetcode.com/problems/powx-n/) | Medium | [P0050PowXN.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0050PowXN.java) | O(log n) | O(1) |
| 43 | [Multiply Strings](https://leetcode.com/problems/multiply-strings/) | Medium | [P0043MultiplyStrings.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0043MultiplyStrings.java) | O(m * n) | O(m + n) |
| 2013 | [Detect Squares](https://leetcode.com/problems/detect-squares/) | Medium | [P2013DetectSquares.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P2013DetectSquares.java) | O(n) per count | O(n) |
| 7 | [Reverse Integer](https://leetcode.com/problems/reverse-integer/) | Medium | [P0007ReverseInteger.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0007ReverseInteger.java) | O(log n) | O(1) |
| 13 | [Roman to Integer](https://leetcode.com/problems/roman-to-integer/) | Easy | [P0013RomanToInteger.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0013RomanToInteger.java) | O(n) | O(1) |
| 12 | [Integer to Roman](https://leetcode.com/problems/integer-to-roman/) | Medium | [P0012IntegerToRoman.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0012IntegerToRoman.java) | O(1) | O(1) |
| 9 | [Palindrome Number](https://leetcode.com/problems/palindrome-number/) | Easy | [P0009PalindromeNumber.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0009PalindromeNumber.java) | O(d) | O(1) |
| 172 | [Factorial Trailing Zeroes](https://leetcode.com/problems/factorial-trailing-zeroes/) | Medium | [P0172FactorialTrailingZeroes.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0172FactorialTrailingZeroes.java) | O(log_5 n) | O(1) |
| 149 | [Max Points on a Line](https://leetcode.com/problems/max-points-on-a-line/) | Hard | [P0149MaxPointsOnALine.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0149MaxPointsOnALine.java) | O(n^2) | O(n) |
| 29 | [Divide Two Integers](https://leetcode.com/problems/divide-two-integers/) | Medium | [P0029DivideTwoIntegers.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0029DivideTwoIntegers.java) | O(log n) | O(1) |
| 166 | [Fraction to Recurring Decimal](https://leetcode.com/problems/fraction-to-recurring-decimal/) | Medium | [P0166FractionToRecurringDecimal.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0166FractionToRecurringDecimal.java) | O(denominator) | O(denominator) |
| 168 | [Excel Sheet Column Title](https://leetcode.com/problems/excel-sheet-column-title/) | Easy | [P0168ExcelSheetColumnTitle.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0168ExcelSheetColumnTitle.java) | O(log26 n) | O(log26 n) |
| 171 | [Excel Sheet Column Number](https://leetcode.com/problems/excel-sheet-column-number/) | Easy | [P0171ExcelSheetColumnNumber.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0171ExcelSheetColumnNumber.java) | O(n) | O(1) |
| 204 | [Count Primes](https://leetcode.com/problems/count-primes/) | Medium | [P0204CountPrimes.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0204CountPrimes.java) | O(n log log n) | O(n) |
| 223 | [Rectangle Area](https://leetcode.com/problems/rectangle-area/) | Medium | [P0223RectangleArea.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0223RectangleArea.java) | O(1) | O(1) |
| 233 | [Number of Digit One](https://leetcode.com/problems/number-of-digit-one/) | Hard | [P0233NumberOfDigitOne.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0233NumberOfDigitOne.java) | O(log n) | O(1) |
| 258 | [Add Digits](https://leetcode.com/problems/add-digits/) | Easy | [P0258AddDigits.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0258AddDigits.java) | O(1) | O(1) |
| 263 | [Ugly Number](https://leetcode.com/problems/ugly-number/) | Easy | [P0263UglyNumber.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0263UglyNumber.java) | O(log n) | O(1) |
| 273 | [Integer to English Words](https://leetcode.com/problems/integer-to-english-words/) | Hard | [P0273IntegerToEnglishWords.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0273IntegerToEnglishWords.java) | O(1) | O(1) |
| 292 | [Nim Game](https://leetcode.com/problems/nim-game/) | Easy | [P0292NimGame.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0292NimGame.java) | O(1) | O(1) |
| 319 | [Bulb Switcher](https://leetcode.com/problems/bulb-switcher/) | Medium | [P0319BulbSwitcher.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0319BulbSwitcher.java) | O(1) | O(1) |
| 60 | [Permutation Sequence](https://leetcode.com/problems/permutation-sequence/) | Hard | [P0060PermutationSequence.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0060PermutationSequence.java) | O(n^2) | O(n) |
| 326 | [Power of Three](https://leetcode.com/problems/power-of-three/) | Easy | [P0326PowerOfThree.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0326PowerOfThree.java) | O(log n) | O(1) |
| 335 | [Self Crossing](https://leetcode.com/problems/self-crossing/) | Hard | [P0335SelfCrossing.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0335SelfCrossing.java) | O(n) | O(1) |
| 342 | [Power of Four](https://leetcode.com/problems/power-of-four/) | Easy | [P0342PowerOfFour.java](src/main/java/com/saurabhjaju/leetcode/mathgeometry/P0342PowerOfFour.java) | O(1) | O(1) |

## Running the tests

Requirements: JDK 21 and Maven 3.9+.

```bash
mvn -B test
```

Tests live in `src/test/java` (33 test classes, 318 test methods) and cover
all 330 solutions from batches 1 to 25, including edge cases such as empty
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
