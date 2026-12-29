# Minimum Subsets with Distinct

**Difficulty:** Easy

**Language:** Java
**"Problem link "** : https://www.geeksforgeeks.org/problems/minimum-subsets-with-distinct-elements/1 

## Problem Statement

Given an integer array `arr[]`, divide its elements into the minimum number of subsets such that no subset contains duplicate elements.

## Example

**Input:**
```text
arr[] = [1, 2, 3, 3]
```

**Output:**
```text
2
```

**Explanation:**

Since the element `3` appears twice, at least two subsets are required.

We can divide the array into:

- Subset 1: `[1, 2, 3]`
- Subset 2: `[3]`

Both subsets contain distinct elements.

## Approach

1. Use a HashMap to store the frequency of each element.
2. Traverse the array and increase the frequency of each element.
3. Maintain the maximum frequency while traversing.
4. Return the maximum frequency as the answer.

The maximum frequency determines the minimum number of subsets required.

## Java Solution

See `Solution.java`.

## Complexity Analysis

- **Time Complexity:** O(n) average
- **Space Complexity:** O(n)

Where `n` is the number of elements in the array.

## Key Learning

- HashMap
- Frequency Counting
- Maximum Frequency
- Array Traversal
