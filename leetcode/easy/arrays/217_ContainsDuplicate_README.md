# LeetCode Problem 217: Contains Duplicate

## Problem Statement
Given an integer array `nums`, return `true` if any value appears at least twice in the array, and return `false` if every element is distinct.

## Theory

### What is Contains Duplicate?
This problem requires detecting if any element appears more than once in an array. This is useful for validation and data integrity checks.

### Key Concepts:
- **Hash Set**: A data structure that stores unique values with O(1) average lookup/insertion
- **Early Return**: Return true immediately upon finding first duplicate
- **Space-Time Tradeoff**: Use extra space to achieve O(n) time complexity

### Why Hash Set is Optimal:
1. Add elements to set as we iterate
2. Before adding, check if element already exists
3. If exists, we've found a duplicate
4. If iteration completes, no duplicates exist

## Example

### Input:
```
nums = [1, 2, 3, 1]
```

### Step-by-Step Process:
```
Index 0: num=1, not in set, add 1, set={1}
Index 1: num=2, not in set, add 2, set={1,2}
Index 2: num=3, not in set, add 3, set={1,2,3}
Index 3: num=1, already in set, return true
```

### Output:
```
true  // 1 appears twice
```

## Java Implementation

### Hash Set Approach (Optimal - O(n) time):
```java
public boolean containsDuplicate(int[] nums) {
    java.util.Set<Integer> seen = new java.util.HashSet<>();
    
    for (int num : nums) {
        if (seen.contains(num)) {
            return true;
        }
        seen.add(num);
    }
    
    return false;
}
```

### How It Works:
1. Create a HashSet to track seen elements
2. Iterate through array
3. For each element, check if already in set
4. If yes, duplicate found - return true
5. If no, add to set and continue
6. If loop completes, no duplicates - return false

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Hash Set | O(n) | O(n) | **Recommended** - Fast with extra space |
| Sorting | O(n log n) | O(1) | Slower but no extra space |
| Brute Force | O(n²) | O(1) | Very slow for large arrays |

## Test Cases

```java
// Test 1: Contains duplicate
int[] nums1 = {1, 2, 3, 1};
// Output: true

// Test 2: No duplicates
int[] nums2 = {1, 2, 3, 4};
// Output: false

// Test 3: Multiple duplicates
int[] nums3 = {99, 99};
// Output: true

// Test 4: Single element
int[] nums4 = {1};
// Output: false
```

## Key Takeaways
- ✅ Hash Set for O(n) detection of duplicates
- ✅ Early return upon first duplicate found
- ✅ Check before adding to set
- ✅ Simple and efficient approach
- ✅ Handles large arrays efficiently
