# LeetCode Problem 23: Merge k Sorted Lists (Array Variant)

## Problem Statement
Given an array of k sorted arrays, merge all of them into a single sorted array. Each array is already sorted in ascending order.

## Theory

### What is Merging k Sorted Arrays?
This is a classic problem that involves efficiently combining multiple sorted sequences into one.

### Key Concepts:
- **Min Heap**: Track minimum across all arrays
- **Pointer Tracking**: Remember position in each array
- **Efficient Extraction**: Always get next smallest in O(log k)
- **Space Optimization**: O(k) space for heap

### Algorithm Strategy:
1. Create min heap with first element from each array
2. Store {value, arrayIndex, elementIndex}
3. Extract minimum, add result
4. Add next element from same array to heap
5. Continue until heap empty

## Example

### Input:
```
arrays = [[1, 3, 5], [2, 4, 6], [0, 9, 10]]
```

### Step-by-Step:
```
Heap initially: [(0, 2, 0), (1, 0, 0), (2, 1, 0)]

Step 1: Poll (0, 2, 0) → result=[0], add (9, 2, 1)
Heap: [(1, 0, 0), (2, 1, 0), (9, 2, 1)]

Step 2: Poll (1, 0, 0) → result=[0,1], add (3, 0, 1)
Heap: [(2, 1, 0), (3, 0, 1), (9, 2, 1)]

Step 3: Poll (2, 1, 0) → result=[0,1,2], add (4, 1, 1)
... continues until merged
```

### Output:
```
[0, 1, 2, 3, 4, 5, 6, 9, 10]
```

## Java Implementation

### Min Heap Approach (Optimal - O(n log k) time, O(k) space):
```java
public int[] mergeKSortedArrays(int[][] arrays) {
    if (arrays == null || arrays.length == 0) {
        return new int[0];
    }
    
    // Min heap to store {value, arrayIndex, elementIndex}
    PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);
    
    int totalElements = 0;
    
    // Add first element from each array to heap
    for (int i = 0; i < arrays.length; i++) {
        if (arrays[i].length > 0) {
            minHeap.offer(new int[]{arrays[i][0], i, 0});
            totalElements += arrays[i].length;
        }
    }
    
    int[] result = new int[totalElements];
    int idx = 0;
    
    // Extract min and add next element from same array
    while (!minHeap.isEmpty()) {
        int[] current = minHeap.poll();
        int value = current[0];
        int arrayIdx = current[1];
        int elementIdx = current[2];
        
        result[idx++] = value;
        
        // Add next element from same array
        if (elementIdx + 1 < arrays[arrayIdx].length) {
            minHeap.offer(new int[]{arrays[arrayIdx][elementIdx + 1], arrayIdx, elementIdx + 1});
        }
    }
    
    return result;
}
```

### How It Works:
1. Initialize heap with first element from each array
2. Store value, array index, element index
3. While heap not empty:
   - Poll minimum element
   - Add to result
   - Push next element from same array
4. Continue until all elements merged

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Min Heap | O(n log k) | O(k) | **Best** - Optimal solution |
| Merge Sort Style | O(n log k) | O(n) | Uses more space |
| Brute Concatenate | O(n log n) | O(n) | Slower |

## Test Cases

```java
// Test 1: Basic merge
int[][] arrays1 = {{1, 3, 5}, {2, 4, 6}, {0, 9, 10}};
// Output: [0, 1, 2, 3, 4, 5, 6, 9, 10]

// Test 2: Single array
int[][] arrays2 = {{1, 2, 3}};
// Output: [1, 2, 3]

// Test 3: Two arrays
int[][] arrays3 = {{1, 3}, {2, 4}};
// Output: [1, 2, 3, 4]

// Test 4: Empty array
int[][] arrays4 = {{}, {1, 2}, {}};
// Output: [1, 2]

// Test 5: Duplicates across arrays
int[][] arrays5 = {{1, 2}, {1, 3}, {1, 4}};
// Output: [1, 1, 1, 2, 3, 4]
```

## Key Takeaways
- ✅ Min heap efficiently finds next smallest
- ✅ O(n log k) beats O(n log n) sorting
- ✅ Track array and element indices
- ✅ Add next element when current extracted
- ✅ Works for any number of arrays
- ✅ Space efficient with O(k) heap
