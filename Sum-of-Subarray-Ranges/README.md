
# Sum of Subarray Ranges

**Difficulty:** Medium

**Problem Link:** [GeeksforGeeks - Sum of Subarray Ranges](https://www.geeksforgeeks.org/problems/sum-of-subarray-ranges--102202/1)

## Problem
Given an integer array `arr[]`, find the sum of the ranges of all possible non-empty subarrays.

The range of a subarray is the difference between its maximum and minimum elements.

## Approach: Monotonic Stack

1. Calculate the sum of maximum elements of all subarrays.
2. Calculate the sum of minimum elements of all subarrays.
3. Subtract the minimum sum from the maximum sum.
4. Use a monotonic stack to calculate each element's contribution efficiently.

**Formula:**

Answer = Sum of Subarray Maximums - Sum of Subarray Minimums

## Complexity Analysis
- **Time Complexity:** O(n)
- **Space Complexity:** O(n)

## Example

**Input:**
```text
arr = [1, 2, 3]
```

**Output:**
```text
4
```

**Explanation:**

The sum of all subarray ranges is 0 + 0 + 0 + 1 + 1 + 2 = 4.
