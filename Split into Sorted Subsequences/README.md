# Split into Sorted Subsequences

**Difficulty:** Medium

**Language:** Java
**Problem Link** : https://www.geeksforgeeks.org/problems/split-into-subsequences/1

### Problem
Given an array of integers, partition it into the minimum number of subsequences such that every subsequence is strictly decreasing.

### Approach
- Use Binary Search and Greedy.
- Maintain an ArrayList to track the Longest Non-Decreasing Subsequence.
- For every element, find the first element greater than the current number.
- Replace that element or insert the current number.
- The final list size gives the minimum number of strictly decreasing subsequences.
### Complexity Analysis
- **Time Complexity:** O(n log n)
- **Space Complexity:** O(n)

### Example

**Input:** `arr[] = [3, 5, 1, 2]`

**Output:** `2`

**Explanation:** The array can be divided into two strictly decreasing subsequences: `[3, 1]` and `[5, 2]`.

### Key Learning
Learned how to use Binary Search with a Greedy approach to solve subsequence partitioning problems efficiently.

### Problem Link
[GeeksforGeeks - Split into Sorted Subsequences](YOUR_PROBLEM_LINK_HERE)
