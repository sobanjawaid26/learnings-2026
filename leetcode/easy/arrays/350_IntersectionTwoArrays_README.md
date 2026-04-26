# LeetCode Problem 350: Intersection of Two Arrays II

## Problem Statement
Given two integer arrays `nums1` and `nums2`, return an array of their intersection. Each element in the result must appear as many times as it shows in both arrays. You may return the result in any order.

## Theory

### What is Intersection of Two Arrays II?
This problem requires finding common elements between two arrays, including duplicates. Each element should appear in the result as many times as it appears in both arrays.

### Key Concepts:
- **Intersection with Duplicates**: Elements that appear in both arrays
- **Frequency Tracking**: Count occurrences in first array
- **Frequency Matching**: Match against second array frequencies
- **Hash Map Optimization**: O(1) lookup for frequencies

### How Hash Map Approach Works:
1. Count frequency of each element in first array
2. Iterate through second array
3. If element exists in map with count > 0, it's in intersection
4. Decrement count to handle duplicates correctly
5. Can only use each element as many times as it appears in both arrays

## Example

### Input:
```
nums1 = [1, 2, 2, 1]
nums2 = [2, 2]
```

### Step-by-Step Process:
```
Step 1: Count elements in nums1
map = {1: 2, 2: 2}

Step 2: Find intersection in nums2
num=2: map has 2 with count 2>0, add to result, map[2]=1
num=2: map has 2 with count 1>0, add to result, map[2]=0

Result = [2, 2]
```

### Output:
```
[2, 2]  // 2 is common element, appears in both
```

## Java Implementation

### Hash Map Approach (Optimal - O(m+n) time):
```java
public int[] intersect(int[] nums1, int[] nums2) {
    java.util.Map<Integer, Integer> map = new java.util.HashMap<>();
    
    // Count elements in first array
    for (int num : nums1) {
        map.put(num, map.getOrDefault(num, 0) + 1);
    }
    
    java.util.List<Integer> result = new java.util.ArrayList<>();
    
    // Find common elements
    for (int num : nums2) {
        if (map.containsKey(num) && map.get(num) > 0) {
            result.add(num);
            map.put(num, map.get(num) - 1);
        }
    }
    
    int[] output = new int[result.size()];
    for (int i = 0; i < result.size(); i++) {
        output[i] = result.get(i);
    }
    
    return output;
}
```

### How It Works:
1. Create map to count frequencies in nums1
2. Use `getOrDefault` to handle new elements
3. Iterate nums2 and check map
4. If element in map with count > 0, add to result
5. Decrement count to respect frequency limits
6. Convert list to array and return

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Hash Map | O(m+n) | O(min(m,n)) | **Best** - Good for any size arrays |
| Sorting | O(m log m + n log n) | O(1) | Slower but less space if sorted |
| Two Pointers (sorted) | O(m+n) | O(1) | Requires pre-sorting |

## Test Cases

```java
// Test 1: Basic intersection
int[] nums1 = {1, 2, 2, 1};
int[] nums2 = {2, 2};
// Output: [2, 2]

// Test 2: No intersection
int[] nums1 = {4, 9, 5};
int[] nums2 = {9, 4, 9, 8, 4};
// Output: [4, 9] or [9, 4]

// Test 3: Different sizes
int[] nums1 = {1};
int[] nums2 = {1};
// Output: [1]

// Test 4: No common elements
int[] nums1 = {1, 2};
int[] nums2 = {3, 4};
// Output: [] (empty)

// Test 5: Repeated elements
int[] nums1 = {1, 1, 1, 1};
int[] nums2 = {1, 1};
// Output: [1, 1]
```

## Key Takeaways
- ✅ Hash map tracks frequency of elements in first array
- ✅ Frequency matching ensures correct duplicates in result
- ✅ Decrement count when element used
- ✅ O(m+n) time complexity across both arrays
- ✅ Handle duplicates correctly using frequency counting
