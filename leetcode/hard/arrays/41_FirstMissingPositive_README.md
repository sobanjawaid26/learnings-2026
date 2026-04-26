# LeetCode Problem 41: First Missing Positive

## Problem Statement
Given an unsorted integer array `nums`, return the smallest missing positive integer. You must write an algorithm that runs in O(n) time and O(1) space.

## Theory

### What is First Missing Positive?
This problem finds the smallest missing positive number using in-place array marking.

### Key Concepts:
- **In-place Marking**: Use array indices to mark presence
- **Sign as Flag**: Negative sign indicates presence
- **Bounded Range**: Only care about 1 to n
- **Three Pass**: Normalize, mark, find

### Algorithm Strategy:
1. Mark out-of-range numbers as n+1
2. Use indices to mark which numbers exist
3. Mark by negating value at index num-1
4. First positive value indicates missing

## Example

### Input:
```
nums = [1, 2, 0]
```

### Step-by-Step:
```
n = 3

Step 1: Normalize (keep 1,2,3, replace others with 4)
nums = [1, 2, 4]

Step 2: Mark presence with negative sign
  num=1: nums[0] = -1
  num=2: nums[1] = -2
  num=4: out of range, skip
nums = [-1, -2, 4]

Step 3: Find first positive
  nums[0] = -1 (negative, 1 exists)
  nums[1] = -2 (negative, 2 exists)
  nums[2] = 4 (positive, 3 is missing)
Return 3 (index 2)
```

### Output:
```
3
```

## Java Implementation

### In-place Marking (Optimal - O(n) time, O(1) space):
```java
public int firstMissingPositive(int[] nums) {
    if (nums == null || nums.length == 0) {
        return 1;
    }
    
    int n = nums.length;
    
    // Step 1: Mark numbers out of range and negatives
    for (int i = 0; i < n; i++) {
        if (nums[i] <= 0 || nums[i] > n) {
            nums[i] = n + 1;
        }
    }
    
    // Step 2: Use index to mark presence (negative sign)
    for (int i = 0; i < n; i++) {
        int num = Math.abs(nums[i]);
        if (num <= n) {
            nums[num - 1] = -Math.abs(nums[num - 1]);
        }
    }
    
    // Step 3: Find first positive (missing number)
    for (int i = 0; i < n; i++) {
        if (nums[i] > 0) {
            return i + 1;
        }
    }
    
    return n + 1;
}
```

### How It Works:
1. Normalize array (replace invalid with n+1)
2. Mark each valid number by negating at its index
3. If nums[i] positive, then i+1 is missing
4. Scan for first positive value

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| In-place Marking | O(n) | O(1) | **Best** - Meets constraints |
| HashSet | O(n) | O(n) | Uses extra space |
| Sorting | O(n log n) | O(1) | Slower |

## Test Cases

```java
// Test 1: Basic case
int[] nums1 = {1, 2, 0};
// Output: 3

// Test 2: Missing from start
int[] nums2 = {3, 4, -1, 1};
// Output: 2

// Test 3: Duplicate positive
int[] nums3 = {7, 8, 9, 11, 12};
// Output: 1

// Test 4: Consecutive from 1
int[] nums4 = {1, 2, 3};
// Output: 4

// Test 5: Single negative
int[] nums5 = {-1};
// Output: 1
```

## Key Takeaways
- ✅ In-place solution with O(1) space
- ✅ Use negative sign as marking flag
- ✅ Normalize first to 1-n range
- ✅ Only valid numbers 1 to n matter
- ✅ Three-pass approach is clear
- ✅ Handles all edge cases efficiently
