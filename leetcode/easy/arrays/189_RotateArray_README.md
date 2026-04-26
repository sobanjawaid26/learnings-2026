# LeetCode Problem 189: Rotate Array

## Problem Statement
Given an array `nums`, rotate the array to the right by `k` steps, where `k` is non-negative. Perform this rotation in-place with O(1) extra space.

## Theory

### What is Rotate Array?
This problem requires rotating array elements to the right by k positions. For example, [1,2,3,4,5] rotated by 3 becomes [3,4,5,1,2].

### Key Concepts:
- **In-Place Rotation**: Must modify array without creating a new one
- **Modulo Operation**: k can be larger than array length, so use `k % length`
- **Reversal Algorithm**: Use three reverse operations to achieve rotation
- **Mathematical Insight**: Rotating right by k is equivalent to moving last k elements to front

### How Reversal Works:
1. Reverse the entire array
2. Reverse the first k elements of the reversed array
3. Reverse the remaining elements

This works because:
- Original: [1, 2, 3, 4, 5]
- After step 1: [5, 4, 3, 2, 1]
- After step 2 (reverse first 2): [4, 5, 3, 2, 1]
- After step 3 (reverse last 3): [4, 5, 1, 2, 3] ✗ Wait, let me recalculate...

Actually for k=3:
- Original: [1, 2, 3, 4, 5]
- After step 1 (reverse all): [5, 4, 3, 2, 1]
- After step 2 (reverse first 3): [3, 4, 5, 2, 1]
- After step 3 (reverse last 2): [3, 4, 5, 1, 2] ✓

## Example

### Input:
```
nums = [1, 2, 3, 4, 5, 6, 7]
k = 3
```

### Step-by-Step Process:
```
Original array: [1, 2, 3, 4, 5, 6, 7]

Step 1: Reverse entire array
Result: [7, 6, 5, 4, 3, 2, 1]

Step 2: Reverse first k (3) elements
Reverse [7, 6, 5] → [5, 6, 7]
Result: [5, 6, 7, 4, 3, 2, 1]

Step 3: Reverse remaining elements
Reverse [4, 3, 2, 1] → [1, 2, 3, 4]
Result: [5, 6, 7, 1, 2, 3, 4]
```

### Output:
```
[5, 6, 7, 1, 2, 3, 4]  // Last 3 elements moved to front
```

## Java Implementation

### Reversal Approach (Optimal - O(n) time, O(1) space):
```java
public void rotate(int[] nums, int k) {
    if (nums == null || nums.length == 0) return;
    
    k = k % nums.length; // Handle k > array length
    
    // Reverse entire array
    reverse(nums, 0, nums.length - 1);
    
    // Reverse first k elements
    reverse(nums, 0, k - 1);
    
    // Reverse remaining elements
    reverse(nums, k, nums.length - 1);
}

private void reverse(int[] nums, int start, int end) {
    while (start < end) {
        int temp = nums[start];
        nums[start] = nums[end];
        nums[end] = temp;
        start++;
        end--;
    }
}
```

### How It Works:
1. Use modulo to normalize k (handles k > length)
2. Reverse three sections using helper function
3. Each reverse operation swaps elements from both ends moving inward

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Reversal | O(n) | O(1) | **Best** - In-place, no extra space |
| Element Shift | O(n) | O(k) | Requires additional array/space |
| Cyclic Rotation | O(n) | O(1) | Complex logic, harder to understand |

## Test Cases

```java
// Test 1: Basic rotation
int[] nums1 = {1, 2, 3, 4, 5, 6, 7};
rotate(nums1, 3);
// Output: [5, 6, 7, 1, 2, 3, 4]

// Test 2: k equals array length
int[] nums2 = {1, 2, 3};
rotate(nums2, 3);
// Output: [1, 2, 3] (full rotation = no change)

// Test 3: k greater than array length
int[] nums3 = {1, 2, 3, 4, 5};
rotate(nums3, 7); // 7 % 5 = 2
// Output: [4, 5, 1, 2, 3]

// Test 4: k = 0
int[] nums4 = {1, 2, 3};
rotate(nums4, 0);
// Output: [1, 2, 3] (no rotation)
```

## Key Takeaways
- ✅ Use modulo operation to handle k > array length
- ✅ Reversal algorithm is elegant and space-efficient
- ✅ Three reversal operations achieve right rotation
- ✅ In-place modification maintains O(1) space complexity
- ✅ Each reversal operation works on different subarrays
