# LeetCode Problem 27: Remove Element

## Problem Statement
Given an integer array `nums` and an integer `val`, remove all occurrences of `val` in `nums` in-place. Return the number of elements in `nums` that are not equal to `val`. Modify the array in-place.

## Theory

### What is Remove Element?
This problem requires removing all instances of a specific value from an array while maintaining order of remaining elements, done in-place.

### Key Concepts:
- **Two Pointer**: One tracks position to place elements, one iterates through array
- **In-Place**: Modify existing array without creating new one
- **Element Skipping**: Skip elements that match the value to remove
- **Return Count**: Return number of elements that are not equal to `val`

### Why Two Pointer Works:
1. Use one pointer `k` to mark where to place next valid element
2. Use pointer `i` to scan through all elements
3. When we find an element != val, place it at position `k`
4. Elements after position `k-1` don't matter (beyond return value)

## Example

### Input:
```
nums = [3, 2, 2, 3]
val = 3
```

### Step-by-Step Process:
```
i=0: nums[0]=3 == 3 (skip)
i=1: nums[1]=2 != 3, nums[0]=2, k=1
i=2: nums[2]=2 != 3, nums[1]=2, k=2
i=3: nums[3]=3 == 3 (skip)

Result: First 2 elements are [2, 2]
Return: 2
```

### Output:
```
2  // The first 2 elements are [2, 2]
```

## Java Implementation

### Two Pointer Approach (Optimal - O(n) time, O(1) space):
```java
public int removeElement(int[] nums, int val) {
    int k = 0;
    
    for (int i = 0; i < nums.length; i++) {
        if (nums[i] != val) {
            nums[k] = nums[i];
            k++;
        }
    }
    
    return k;
}
```

### How It Works:
1. Initialize `k = 0` to track position for next valid element
2. Iterate through array with pointer `i`
3. For each element, if it's not equal to `val`:
   - Place it at position `k`
   - Increment `k`
4. Return `k` which is the count of valid elements

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Two Pointer | O(n) | O(1) | **Best** - Efficient in-place |
| Using HashSet | O(n) | O(n) | Uses extra space |
| Filtering | O(n) | O(n) | Creates new list |

## Test Cases

```java
// Test 1: Basic removal
int[] nums1 = {3, 2, 2, 3};
int val1 = 3;
// Output: 2 (elements: [2, 2])

// Test 2: No elements to remove
int[] nums2 = {0, 1, 2, 2, 3, 0, 4, 2};
int val2 = 5;
// Output: 8 (all remain)

// Test 3: All elements are target
int[] nums3 = {1, 1, 1};
int val3 = 1;
// Output: 0 (all removed)

// Test 4: No elements to keep
int[] nums4 = {2, 2};
int val4 = 2;
// Output: 0

// Test 5: Single element
int[] nums5 = {1};
int val5 = 1;
// Output: 0
```

## Key Takeaways
- ✅ Two pointer technique for in-place modification
- ✅ Pointer `k` marks position for next valid element
- ✅ Only copy non-matching elements
- ✅ Elements after index k don't matter
- ✅ O(1) space complexity maintained
