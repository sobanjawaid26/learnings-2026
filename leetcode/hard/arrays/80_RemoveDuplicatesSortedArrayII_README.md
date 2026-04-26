# LeetCode Problem 80: Remove Duplicates from Sorted Array II

## Problem Statement
Given an integer array `nums` sorted in non-decreasing order, remove the duplicates in-place such that each unique element appears at most twice. Return the number of elements after modification. Do not allocate extra space for another array.

## Theory

### What is Remove Duplicates II?
This extends the basic remove duplicates problem to allow up to 2 occurrences of each element.

### Key Concepts:
- **In-place Modification**: Modify array directly
- **Two Pointer**: Separate fast and slow pointers
- **Count Tracking**: Allow at most 2 of same element
- **Comparison Window**: Check nums[i] vs nums[k-2]

### Algorithm Strategy:
1. Start k pointer at 2 (first element always kept)
2. For each element from index 2:
   - If different from nums[k-2], it's the third occurrence
   - Add to result position k
   - Increment k
3. Return k as new length

## Example

### Input:
```
nums = [1, 1, 1, 2, 2, 3]
```

### Step-by-Step:
```
k = 2 (first two always kept)
nums after setup: [1, 1, 1, 2, 2, 3]

i=2: nums[2]=1, nums[0]=1, equal, skip
i=3: nums[3]=2, nums[1]=1, different, nums[2]=2, k=3
     nums: [1, 1, 2, 2, 2, 3]
i=4: nums[4]=2, nums[2]=2, equal, skip
i=5: nums[5]=3, nums[3]=2, different, nums[3]=3, k=4
     nums: [1, 1, 2, 3, 2, 3]

Return length = 4
Valid result: [1, 1, 2, 3]
```

### Output:
```
4  // nums = [1, 1, 2, 3, _, _]
```

## Java Implementation

### Two Pointer with Count (Optimal - O(n) time, O(1) space):
```java
public int removeDuplicates(int[] nums) {
    if (nums == null || nums.length == 0) {
        return 0;
    }
    
    int k = 2; // At most 2 duplicates allowed
    
    for (int i = 2; i < nums.length; i++) {
        if (nums[i] != nums[k - 2]) {
            nums[k] = nums[i];
            k++;
        }
    }
    
    return k;
}
```

### How It Works:
1. Start k at 2 (assume first 2 elements always valid)
2. For each element from index 2:
   - Check if it differs from nums[k-2] (2 positions back)
   - If different, it's safe to include (third occurrence)
   - Place at nums[k], increment k
3. Return k as final length

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Two Pointer | O(n) | O(1) | **Best** - In-place |
| Hash Map | O(n) | O(n) | Uses extra space |
| Sorting | O(n log n) | O(1) | Slower |

## Test Cases

```java
// Test 1: Basic case
int[] nums1 = {1, 1, 1, 2, 2, 3};
// Output: 4, nums = [1, 1, 2, 3]

// Test 2: All same
int[] nums2 = {0, 0, 0, 0, 0};
// Output: 2, nums = [0, 0]

// Test 3: No duplicates
int[] nums3 = {1, 2, 3, 4, 5};
// Output: 5, nums = [1, 2, 3, 4, 5]

// Test 4: Exactly 2 of each
int[] nums4 = {1, 1, 2, 2, 3, 3};
// Output: 6, nums = [1, 1, 2, 2, 3, 3]

// Test 5: Single element
int[] nums5 = {1};
// Output: 1, nums = [1]
```

## Key Takeaways
- ✅ In-place solution with O(1) space
- ✅ K pointer tracks result position
- ✅ Compare with k-2 to allow 2 occurrences
- ✅ Simple and elegant approach
- ✅ Works for any array size
- ✅ Handles edge cases well
