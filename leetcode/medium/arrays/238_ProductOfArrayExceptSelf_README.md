# LeetCode Problem 238: Product of Array Except Self

## Problem Statement
Given an integer array `nums`, return an array `answer` such that `answer[i]` is equal to the product of all elements of `nums` except `nums[i]`. You must write an algorithm with O(n) time complexity and O(1) space complexity (excluding output array).

## Theory

### What is Product of Array Except Self?
This problem requires computing the product of all array elements except the current element, without using division and with strict space constraints.

### Key Concepts:
- **Prefix Product**: Product of all elements before current index
- **Suffix Product**: Product of all elements after current index
- **Result**: result[i] = prefix[i] × suffix[i]
- **Space Optimization**: Reuse output array to store prefix values

### How It Works:
1. First pass: Calculate prefix products (product of all elements to the left)
2. Second pass: Calculate suffix products and multiply with prefix
3. For each position, multiply left product × right product

## Example

### Input:
```
nums = [1, 2, 3, 4]
```

### Step-by-Step Process:
```
Step 1: Calculate prefix products
Index: 0  1  2  3
Nums:  1  2  3  4

Pass 1 (prefix):
result[0] = 1 (no elements before)
result[1] = 1 (product of [1])
result[2] = 1×2 = 2 (product of [1, 2])
result[3] = 1×2×3 = 6 (product of [1, 2, 3])

After Pass 1: result = [1, 1, 2, 6]

Step 2: Calculate suffix and multiply
Pass 2 (suffix from right):
suffix = 1
i=3: result[3] = 6×1 = 6, suffix = 1×4 = 4
i=2: result[2] = 2×4 = 8, suffix = 4×3 = 12
i=1: result[1] = 1×12 = 12, suffix = 12×2 = 24
i=0: result[0] = 1×24 = 24, suffix = 24×1 = 24

After Pass 2: result = [24, 12, 8, 6]
```

### Output:
```
[24, 12, 8, 6]
// Index 0: 2×3×4 = 24
// Index 1: 1×3×4 = 12
// Index 2: 1×2×4 = 8
// Index 3: 1×2×3 = 6
```

## Java Implementation

### Prefix and Suffix Approach (Optimal - O(n) time, O(1) space):
```java
public int[] productExceptSelf(int[] nums) {
    int n = nums.length;
    int[] result = new int[n];
    
    // Fill result with 1s
    java.util.Arrays.fill(result, 1);
    
    // Calculate prefix products
    int prefix = 1;
    for (int i = 0; i < n; i++) {
        result[i] = prefix;
        prefix *= nums[i];
    }
    
    // Calculate suffix products and multiply
    int suffix = 1;
    for (int i = n - 1; i >= 0; i--) {
        result[i] *= suffix;
        suffix *= nums[i];
    }
    
    return result;
}
```

### How It Works:
1. Initialize result array with 1s
2. First pass left-to-right: Store prefix products
3. Second pass right-to-left: Multiply with suffix products
4. No extra space needed (output array doesn't count)

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Prefix + Suffix | O(n) | O(1) | **Best** - Meets all constraints |
| Using Division | O(n) | O(1) | Fails if zeros present |
| Extra Arrays | O(n) | O(n) | Uses extra space |

## Test Cases

```java
// Test 1: Basic case
int[] nums1 = {1, 2, 3, 4};
// Output: [24, 12, 8, 6]

// Test 2: With zero
int[] nums2 = {1, 0, 3, 4};
// Output: [0, 12, 0, 0]

// Test 3: Multiple zeros
int[] nums3 = {0, 0, 1};
// Output: [0, 0, 0]

// Test 4: Two elements
int[] nums4 = {2, 3};
// Output: [3, 2]

// Test 5: Negative numbers
int[] nums5 = {-1, 1, 0, -3, 3};
// Output: [0, 0, 9, 0, 0]
```

## Key Takeaways
- ✅ Two-pass approach: prefix then suffix
- ✅ Reuse output array for space efficiency
- ✅ Handles zeros naturally
- ✅ O(n) time with O(1) extra space
- ✅ No division needed or allowed
- ✅ Elegant mathematical approach

## Without Division Constraint

This problem specifically disallows division to test understanding of multiplication and space efficiency. Division approach would be O(n) but violates constraints.
