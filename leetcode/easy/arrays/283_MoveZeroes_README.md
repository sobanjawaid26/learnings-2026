# LeetCode Problem 283: Move Zeroes

## Problem Statement
Given an integer array `nums`, move all `0`s to the end while maintaining the relative order of non-zero elements. Perform this in-place without creating a new array.

## Theory

### What is Move Zeroes?
This problem requires rearranging array elements so all zeros appear at the end, while keeping the relative order of non-zero elements unchanged.

### Key Concepts:
- **Two Pointer Technique**: Use one pointer for iteration, one for non-zero position
- **In-Place Modification**: Modify array without extra space
- **Relative Order**: Non-zero elements maintain their original sequence
- **Two-Pass Approach**: First move non-zeros forward, then fill remaining with zeros

### Why This Works:
1. First pass collects all non-zero elements at the front
2. Second pass fills remaining positions with zeros
3. This maintains relative order of non-zeros
4. Single array used, O(1) space

## Example

### Input:
```
nums = [0, 1, 0, 3, 12]
```

### Step-by-Step Process:
```
Initial: [0, 1, 0, 3, 12], nonZeroIndex=0

Pass 1 - Move non-zeros to front:
i=0: nums[0]=0, skip
i=1: nums[1]=1, nums[0]=1, nonZeroIndex=1, array=[1, 1, 0, 3, 12]
i=2: nums[2]=0, skip
i=3: nums[3]=3, nums[1]=3, nonZeroIndex=2, array=[1, 3, 0, 3, 12]
i=4: nums[4]=12, nums[2]=12, nonZeroIndex=3, array=[1, 3, 12, 3, 12]

Pass 2 - Fill with zeros:
nonZeroIndex=3: nums[3]=0, array=[1, 3, 12, 0, 12]
nonZeroIndex=4: nums[4]=0, array=[1, 3, 12, 0, 0]
```

### Output:
```
[1, 3, 12, 0, 0]  // Non-zeros at front, zeros at end
```

## Java Implementation

### Two Pointer Approach (Optimal - O(n) time, O(1) space):
```java
public void moveZeroes(int[] nums) {
    int nonZeroIndex = 0;
    
    // Move all non-zero elements to the front
    for (int i = 0; i < nums.length; i++) {
        if (nums[i] != 0) {
            nums[nonZeroIndex] = nums[i];
            nonZeroIndex++;
        }
    }
    
    // Fill remaining positions with zeros
    while (nonZeroIndex < nums.length) {
        nums[nonZeroIndex] = 0;
        nonZeroIndex++;
    }
}
```

### How It Works:
1. Initialize `nonZeroIndex` to 0
2. Iterate through array, if element is non-zero, place it at `nonZeroIndex`
3. After first pass, all non-zeros are at front
4. Fill remaining positions from `nonZeroIndex` to end with zeros

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Two Pointer | O(n) | O(1) | **Best** - Efficient and optimal |
| Swap Method | O(n) | O(1) | Also works but with more swaps |
| Using Extra Array | O(n) | O(n) | Simpler but uses extra space |

## Test Cases

```java
// Test 1: Basic case
int[] nums1 = {0, 1, 0, 3, 12};
// Output: [1, 3, 12, 0, 0]

// Test 2: No zeroes
int[] nums2 = {1, 2, 3};
// Output: [1, 2, 3] (unchanged)

// Test 3: All zeroes
int[] nums3 = {0, 0, 1};
// Output: [1, 0, 0]

// Test 4: Single element
int[] nums4 = {0};
// Output: [0]

// Test 5: Zero at end
int[] nums5 = {1, 2, 3, 0};
// Output: [1, 2, 3, 0] (already correct)
```

## Key Takeaways
- ✅ Use two pointers for efficient in-place rearrangement
- ✅ Two-pass: first collect non-zeros, then fill with zeros
- ✅ Relative order of non-zeros is preserved
- ✅ O(1) space complexity achieved with single array
- ✅ Simple and elegant solution
