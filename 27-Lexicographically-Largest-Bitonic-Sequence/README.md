
# Lexicographically Largest Bitonic Sequence

- **Platform:** GeeksforGeeks
- **Date:** 27 December 2026
- **Difficulty:** Easy
- **Topic:** Greedy, Arrays
- **Language:** C++
- **Status:** Accepted

## Problem Link
https://www.geeksforgeeks.org/dsa/generate-bitonic-sequence-of-length-n-from-integers-in-a-given-range/

## Problem Statement

Given three integers n, l and r, construct the lexicographically largest bitonic sequence of length n.

Every element must lie in the range [l, r].

A bitonic sequence first strictly increases and then strictly decreases, with exactly one peak.

Both increasing and decreasing parts must contain at least two elements, including the peak.

If no valid sequence is possible, return [-1].

## Examples

**Example 1:**

Input: n = 5, l = 3, r = 10

Output: [9, 10, 9, 8, 7]

**Example 2:**

Input: n = 7, l = 2, r = 5

Output: [2, 3, 4, 5, 4, 3, 2]

**Example 3:**

Input: n = 6, l = 1, r = 3

Output: [-1]

## Approach: Greedy

1. First check whether a valid sequence can be constructed.
2. Calculate the number of elements in the increasing and decreasing parts.
3. Construct the increasing part.
4. Insert the peak element.
5. Construct the decreasing part.

## Complexity Analysis

- **Time Complexity:** O(n)
- **Auxiliary Space:** O(1), excluding the output array.

## Key Learning

Learned how to use a greedy approach to construct a lexicographically largest bitonic sequence.
