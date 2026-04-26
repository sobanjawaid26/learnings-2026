# LeetCode Problem 354: Russian Doll Envelopes

## Problem Statement
You have a number of envelopes with the dimensions of each envelope given as a pair of integers `width` and `height`. One envelope can fit into another if and only if both the width and height of one envelope is greater than the other envelope's width and height. Return the maximum number of envelopes you can Russian doll.

## Theory

### What is Russian Doll Envelopes?
This problem finds the longest chain of envelopes that can fit into each other.

### Key Concepts:
- **2D Ordering**: Both dimensions must satisfy
- **Sort Strategy**: Width ascending, height descending
- **LIS Problem**: Find longest increasing subsequence on heights
- **Binary Search**: Efficient LIS with O(n log n)

### Algorithm Strategy:
1. Sort by width ascending
2. For same width, sort height descending (prevents duplicates)
3. Find LIS on heights using binary search
4. Return LIS length

## Example

### Input:
```
envelopes = [[5, 4], [6, 4], [6, 7], [2, 3]]
```

### Step-by-Step:
```
After sort (width asc, height desc):
[[2, 3], [5, 4], [6, 7], [6, 4]]

LIS on heights: [3, 4, 7]
Mapping to envelopes:
- (2, 3) base
- (5, 4) fits in (5, 4) > (2, 3)
- (6, 7) fits in (6, 7) > (5, 4)

Cannot add (6, 4) because 4 < 7

Maximum chain = 3
```

### Output:
```
3  // [2,3] → [5,4] → [6,7]
```

## Java Implementation

### Sort + LIS Binary Search (Optimal - O(n log n) time, O(n) space):
```java
public int maxEnvelopes(int[][] envelopes) {
    if (envelopes == null || envelopes.length == 0) {
        return 0;
    }
    
    // Sort by width ascending, height descending
    Arrays.sort(envelopes, (a, b) -> {
        if (a[0] != b[0]) {
            return a[0] - b[0];
        }
        return b[1] - a[1];
    });
    
    // Find LIS on heights
    List<Integer> tails = new ArrayList<>();
    
    for (int[] envelope : envelopes) {
        int height = envelope[1];
        
        int pos = binarySearch(tails, height);
        
        if (pos == tails.size()) {
            tails.add(height);
        } else {
            tails.set(pos, height);
        }
    }
    
    return tails.size();
}

private int binarySearch(List<Integer> tails, int target) {
    int left = 0, right = tails.size();
    
    while (left < right) {
        int mid = left + (right - left) / 2;
        if (tails.get(mid) < target) {
            left = mid + 1;
        } else {
            right = mid;
        }
    }
    
    return left;
}
```

### How It Works:
1. Sort by width ascending, height descending
2. Height descending prevents same width duplicates
3. Apply LIS algorithm on heights
4. Binary search finds insertion position
5. Return length of LIS

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Sort + LIS BS | O(n log n) | O(n) | **Best** - Optimal |
| DP LIS | O(n²) | O(n) | Slower |
| Brute Force | O(2^n) | O(n) | Exponential |

## Test Cases

```java
// Test 1: Basic case
int[][] env1 = {{5, 4}, {6, 4}, {6, 7}, {2, 3}};
// Output: 3

// Test 2: Single envelope
int[][] env2 = {{1, 1}};
// Output: 1

// Test 3: No fit possible
int[][] env3 = {{1, 2}, {1, 3}, {1, 4}};
// Output: 1

// Test 4: All fit in chain
int[][] env4 = {{1, 2}, {2, 3}, {3, 4}};
// Output: 3

// Test 5: Complex case
int[][] env5 = {{2, 100}, {3, 200}, {4, 300}, {5, 500}, {5, 400}, {5, 250}, {6, 370}, {6, 360}, {7, 380}};
// Output: 5
```

## Key Takeaways
- ✅ Sort strategy crucial (width asc, height desc)
- ✅ Height descending prevents duplicates at same width
- ✅ LIS problem on heights
- ✅ Binary search for O(n log n) solution
- ✅ Handles all dimensions correctly
- ✅ Elegant reduction to standard problem
