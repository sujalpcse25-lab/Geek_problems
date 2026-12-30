# Bridge and Torch

**Difficulty:** Medium  
**Language:** Java  
**Platform:** GeeksforGeeks
**Problem link** : https://www.geeksforgeeks.org/problems/bridge-and-torch-problem/1

### Problem
Given an array of distinct positive integers representing the time taken by each person to cross a bridge, find the minimum total time required for everyone to cross.

The bridge can hold at most two people, and the torch must always accompany the people crossing.

### Approach: Greedy Algorithm

1. Sort the array in ascending order.
2. Consider the two slowest people.
3. Calculate the cost of two possible crossing strategies.
4. Choose the strategy with the minimum cost.
5. Repeat until three or fewer people remain.
6. Calculate the remaining crossing time.

### Java Solution

See `Solution.java` for the implementation.

### Complexity Analysis
- **Time Complexity:** O(n log n) – sorting the array.
- **Auxiliary Space Complexity:** O(1).

### Example

**Input:** `times = [1, 2, 5, 8]`

**Output:** `15`

**Explanation:** The minimum crossing time is 2 + 1 + 8 + 2 + 2 = 15 minutes.

### Problem Link
[GeeksforGeeks – Bridge and Torch](https://www.geeksforgeeks.org/problems/bridge-and-torch/1)
