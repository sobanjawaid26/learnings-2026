# LeetCode Problem 215: Kth Largest Element in an Array

## Problem Statement
Given an integer array `nums` and an integer `k`, return the `k`th largest element in the array. Note that it is the `k`th largest element in the sorted order, not the `k`th distinct element.

## Theory

### What is Kth Largest Element?
This problem requires finding the k-th largest element efficiently without fully sorting the array.

### Key Concepts:
- **Min Heap of Size k**: Maintain smallest k elements
- **Top Element**: Root of min heap is k-th largest
- **Efficient Approach**: O(n log k) vs O(n log n) for full sort
- **Space Trade-off**: Use O(k) space to improve time

### How Algorithm Works:
1. Create min heap of size k
2. Add all elements, maintaining heap size ≤ k
3. When size > k, remove smallest (root)
4. Final root is k-th largest element

## Example

### Input:
```
nums = [3, 2, 1, 5, 6, 4]
k = 2
```

### Step-by-Step:
```
Sorted (descending): [6, 5, 4, 3, 2, 1]
k=2 means: 2nd largest = 5

Using Min Heap of size 2:
Process 3: heap = [3]
Process 2: heap = [2, 3]
Process 1: heap = [1, 3], but size > 2, remove 1, heap = [2, 3]
Process 5: heap = [3, 5], but size > 2, remove 3, heap = [5]... 

Actually, let me trace correctly:
Min heap means smallest element at root
Process 3: heap = [3]
Process 2: heap = [2, 3] (2 is root)
Process 1: heap = [2, 3, 1] → size > 2 → remove 1 → heap = [2, 3]
Process 5: heap = [2, 3, 5] → size > 2 → remove 2 → heap = [3, 5]
Process 6: heap = [3, 5, 6] → size > 2 → remove 3 → heap = [5, 6]
Process 4: heap = [4, 5, 6] → size > 2 → remove 4 → heap = [5, 6]

Final heap root = 5
```

### Output:
```
5  // 2nd largest element
```

## Java Implementation

### Min Heap Approach (Optimal - O(n log k) time):
```java
public int findKthLargest(int[] nums, int k) {
    java.util.PriorityQueue<Integer> minHeap = 
        new java.util.PriorityQueue<>();
    
    for (int num : nums) {
        minHeap.offer(num);
        
        if (minHeap.size() > k) {
            minHeap.poll();
        }
    }
    
    return minHeap.peek();
}
```

### How It Works:
1. Create min heap (priority queue)
2. For each element, add to heap
3. If heap size exceeds k, remove smallest
4. After processing all, heap root is k-th largest

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Min Heap | O(n log k) | O(k) | **Best** - Efficient |
| Sorting | O(n log n) | O(1) | Slower, but simple |
| QuickSelect | O(n) avg | O(1) | Average O(n), worst O(n²) |

## Test Cases

```java
// Test 1: Basic case
int[] nums1 = {3, 2, 1, 5, 6, 4};
int k1 = 2;
// Output: 5

// Test 2: k = 1
int[] nums2 = {3, 2, 1, 5, 6, 4};
int k2 = 1;
// Output: 6 (maximum)

// Test 3: k equals array length
int[] nums3 = {3, 2, 1, 5, 6, 4};
int k3 = 6;
// Output: 1 (minimum)

// Test 4: Duplicate elements
int[] nums4 = {1, 1, 1, 1};
int k4 = 2;
// Output: 1

// Test 5: Large k value relative to array
int[] nums5 = {99, 99};
int k5 = 1;
// Output: 99
```

## Key Takeaways
- ✅ Min heap maintains k largest elements
- ✅ O(n log k) more efficient than O(n log n)
- ✅ Heap root always is k-th largest
- ✅ Useful when k << n
- ✅ Space complexity is O(k)
- ✅ Practical for streaming data
