# NeetCode Submissions

My solutions to [NeetCode](https://neetcode.io) and LeetCode problems, written in Java and grouped by pattern.

I try to learn the pattern behind a problem instead of memorizing the answer. When a problem can be solved in several ways, I keep more than one version in the same file so they are easy to compare.

![Java](https://img.shields.io/badge/Java-25-orange)

| Topic | Problems |
| --- | --- |
| [Arrays & Hashing](#arrays--hashing) | 9 |
| [Two Pointers](#two-pointers) | 5 |
| [Stack](#stack) | 6 |
| [Binary Search](#binary-search) | 7 |

## One problem, three solutions

[42. Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) (Hard) is a good example. The first two approaches use the same formula:

```
water[i] = min(maxLeft, maxRight) - height[i]
```

| Approach | Idea | Time | Space |
| --- | --- | --- | --- |
| Prefix / suffix arrays (dynamic programming) | Precompute the highest bar on each side of every index | O(n) | O(n) |
| Two pointers | Move the pointer on the lower side and keep only two running maximums | O(n) | O(1) |
| Monotonic stack | Keep indices of decreasing bars and fill the water layer by layer | O(n) | O(n) |

Code: [TrainingRainWater.java](src/neetcode/two_pointers/TrainingRainWater.java)

## Solutions

Where a file has several versions, the complexity is for the best one.

### Arrays & Hashing

| Problem | Difficulty | Approach | Time | Space | Code |
| --- | --- | --- | --- | --- | --- |
| [1. Two Sum](https://leetcode.com/problems/two-sum/) | Easy | Hash map of complements | O(n) | O(n) | [Java](src/neetcode/array/TwoSum.java) |
| [36. Valid Sudoku](https://leetcode.com/problems/valid-sudoku/) | Medium | Boolean tables for rows, columns and boxes | O(1) | O(1) | [Java](src/neetcode/array/ValidSudoku.java) |
| [49. Group Anagrams](https://leetcode.com/problems/group-anagrams/) | Medium | Sorted word as a hash map key | O(n · k log k) | O(n · k) | [Java](src/neetcode/array/GroupAnagram.java) |
| [128. Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | Medium | Hash set; merge sort | O(n) | O(n) | [Java](src/neetcode/array/LongestConsecutiveSequence.java) |
| [217. Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Easy | Hash set | O(n) | O(n) | [Java](src/neetcode/array/ContainsDuplicate.java) |
| [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | Prefix and postfix products; same without extra arrays | O(n) | O(1) | [Java](src/neetcode/array/ProductOfArrayExceptSelf.java) |
| [242. Valid Anagram](https://leetcode.com/problems/valid-anagram/) | Easy | Hash map; letter count array | O(n) | O(1) | [Java](src/neetcode/array/ValidAnagram.java) |
| [271. Encode and Decode Strings](https://neetcode.io/problems/string-encode-and-decode) | Medium | Length prefix, e.g. `5#World` | O(n) | O(n) | [Java](src/neetcode/array/EncodeAndDecodeStrings.java) |
| [347. Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | Bucket sort; sorted map entries | O(n) | O(n) | [Java](src/neetcode/array/TopKFrequentElements.java) |

### Two Pointers

| Problem | Difficulty | Approach | Time | Space | Code |
| --- | --- | --- | --- | --- | --- |
| [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | Move the pointer at the lower wall | O(n) | O(1) | [Java](src/neetcode/two_pointers/ContainerWithMostWater.java) |
| [15. 3Sum](https://leetcode.com/problems/3sum/) | Medium | Sort, fix one number, two pointers for the rest | O(n²) | O(n) | [Java](src/neetcode/two_pointers/Sum3.java) |
| [42. Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) | Hard | Two pointers; prefix/suffix; monotonic stack | O(n) | O(1) | [Java](src/neetcode/two_pointers/TrainingRainWater.java) |
| [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | Compare from both ends | O(n) | O(1) | [Java](src/neetcode/two_pointers/ValidPalindrome.java) |
| [167. Two Sum II](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | Medium | Narrow a sorted range from both ends | O(n) | O(1) | [Java](src/neetcode/two_pointers/TwoSum2InputArrayIsSorted.java) |

### Stack

| Problem | Difficulty | Approach | Time | Space | Code |
| --- | --- | --- | --- | --- | --- |
| [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Easy | Push the expected closing bracket | O(n) | O(n) | [Java](src/neetcode/stack/ValidParentheses.java) |
| [84. Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/) | Hard | Monotonic stack | O(n) | O(n) | [Java](src/neetcode/stack/LargestRectangleInHistogram.java) |
| [150. Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) | Medium | Operand stack | O(n) | O(n) | [Java](src/neetcode/stack/EvaluateReversePolishNotation.java) |
| [155. Min Stack](https://leetcode.com/problems/min-stack/) | Medium | Second array with the running minimum | O(1) per operation, amortized push | O(n) | [Java](src/neetcode/stack/MinStack.java) |
| [739. Daily Temperatures](https://leetcode.com/problems/daily-temperatures/) | Medium | Monotonic stack of indices | O(n) | O(n) | [Java](src/neetcode/stack/DailyTemperatures.java) |
| [853. Car Fleet](https://leetcode.com/problems/car-fleet/) | Medium | Sort by position, stack of arrival times | O(n log n) | O(n) | [Java](src/neetcode/stack/CarFleet.java) |

### Binary Search

| Problem | Difficulty | Approach | Time | Space | Code |
| --- | --- | --- | --- | --- | --- |
| [4. Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/) | Hard | Partition the smaller array | O(log min(m, n)) | O(1) | [Java](src/neetcode/binary_search/MedianOfTwoSortedArrays.java) |
| [33. Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | Medium | Find the sorted half at every step | O(log n) | O(1) | [Java](src/neetcode/binary_search/SearchInRotatedSortedArray.java) |
| [74. Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) | Medium | Find the row, then search inside it | O(log(m · n)) | O(1) | [Java](src/neetcode/binary_search/Search2DMatrix.java) |
| [153. Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | Medium | Drop the sorted half | O(log n) | O(1) | [Java](src/neetcode/binary_search/FindMinimumInRotatedSortedArray.java) |
| [704. Binary Search](https://leetcode.com/problems/binary-search/) | Easy | Classic iterative version | O(log n) | O(1) | [Java](src/neetcode/binary_search/BinarySearch.java) |
| [875. Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/) | Medium | Binary search on the answer | O(n log m) | O(1) | [Java](src/neetcode/binary_search/KokoEatingBananas.java) |
| [981. Time Based Key-Value Store](https://leetcode.com/problems/time-based-key-value-store/) | Medium | Hash map with a sorted history per key | O(1) set, O(log n) get | O(n) | [Java](src/neetcode/binary_search/TimeBasedKeyValueStore.java) |

## Built from scratch

- [Merge sort](src/implementation/sort/merge/MergeSort.java)
- [Quick sort](src/implementation/sort/quick) in several versions
- [Stack](src/implementation/stack/StackImplementation.java)

## Repository layout

```
src/
├── docs/             spreadsheet with my notes on each problem
├── implementation/   data structures and sorting algorithms
├── neetcode/         solutions grouped by pattern
└── Main.java         small demo of the custom stack
```

My notes for each problem, including the reasoning and complexity, are in [Leetcode.xlsx](src/docs/Leetcode.xlsx).

## Running it

The project targets JDK 25. From the repository root:

```bash
java src/Main.java
```
