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

### Java Solution

```java
class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int num : arr) {
            int low = 0;
            int high = list.size();

            while (low < high) {
                int mid = low + (high - low) / 2;

                if (list.get(mid) <= num) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }

            if (low == list.size()) {
                list.add(num);
            } else {
                list.set(low, num);
            }
        }

        return list.size();
    }
}
```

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
