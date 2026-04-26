# LeetCode Problem 88: Merge Sorted Array

## Problem Statement
Given two sorted integer arrays `nums1` and `nums2`, merge `nums2` into `nums1` as one sorted array. The number of elements initialized in `nums1` and `nums2` are `m` and `n` respectively. `nums1` has a length of `m + n` to hold extra elements from `nums2`. Perform the merge in-place.

## Theory

### What is Merge Sorted Array?
This problem requires merging two sorted arrays into one sorted array, performed in-place on nums1 which has enough space.

### Key Concepts:
- **In-Place Merge**: Use existing space in nums1
- **Backward Filling**: Start from the end to avoid overwriting
- **Two Pointers**: One for each array, pointing to elements to compare
- **Space Efficiency**: O(1) extra space by working backward

### Why Backward Filling Works:
1. nums1 has space after index m-1
2. If we fill from front, we'd overwrite nums1 elements
3. Working from end avoids this problem
4. Compare from ends and place larger element at current position
5. Decrement pointers and continue

## Example

### Input:
```
nums1 = [1, 2, 3, 0, 0, 0]
m = 3
nums2 = [2, 5, 6]
n = 3
```

### Step-by-Step Process (Backward):
```
p1=2 (nums1[2]=3), p2=2 (nums2[2]=6), p=5
nums1[5] = 6 (6 > 3), p2--, p--

p1=2 (nums1[2]=3), p2=1 (nums2[1]=5), p=4
nums1[4] = 5 (5 > 3), p2--, p--

p1=2 (nums1[2]=3), p2=0 (nums2[0]=2), p=3
nums1[3] = 3 (3 > 2), p1--, p--

p1=1 (nums1[1]=2), p2=0 (nums2[0]=2), p=2
nums1[2] = 2 (2 = 2), p2--, p--

p1=1 (nums1[1]=2), p2=-1 (exit), p=1
Still have nums1 elements, but they're in correct position

Result: [1, 2, 2, 3, 5, 6]
```

### Output:
```
[1, 2, 2, 3, 5, 6]  // Merged sorted array
```

## Java Implementation

### Two Pointer Backward Approach (Optimal - O(m+n) time, O(1) space):
```java
public void merge(int[] nums1, int m, int[] nums2, int n) {
    int p1 = m - 1;           // Pointer for nums1 elements
    int p2 = n - 1;           // Pointer for nums2 elements
    int p = m + n - 1;        // Pointer for final position in nums1
    
    // Merge from end to beginning
    while (p1 >= 0 && p2 >= 0) {
        if (nums1[p1] > nums2[p2]) {
            nums1[p] = nums1[p1];
            p1--;
        } else {
            nums1[p] = nums2[p2];
            p2--;
        }
        p--;
    }
    
    // If nums2 has remaining elements, copy them
    while (p2 >= 0) {
        nums1[p] = nums2[p2];
        p2--;
        p--;
    }
}
```

### How It Works:
1. Initialize three pointers at ends of valid elements
2. Compare nums1[p1] and nums2[p2]
3. Place larger element at nums1[p]
4. Decrement corresponding pointer and p
5. After loop, if nums2 has remaining, copy them
6. No need to copy remaining nums1 elements (already in place)

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Two Pointer (Backward) | O(m+n) | O(1) | **Best** - Optimal in-place solution |
| Extra Array | O(m+n) | O(m+n) | Simple but uses extra space |
| Forward with shift | O(m+n)² | O(1) | Poor performance with shifting |

## Test Cases

```java
// Test 1: Basic merge
int[] nums1 = {1, 2, 3, 0, 0, 0};
merge(nums1, 3, {2, 5, 6}, 3);
// Output: [1, 2, 2, 3, 5, 6]

// Test 2: nums1 empty (m=0)
int[] nums1 = {0};
merge(nums1, 0, {1}, 1);
// Output: [1]

// Test 3: nums2 empty (n=0)
int[] nums1 = {1};
merge(nums1, 1, {}, 0);
// Output: [1]

// Test 4: nums1 all larger
int[] nums1 = {4, 5, 6, 0, 0, 0};
merge(nums1, 3, {1, 2, 3}, 3);
// Output: [1, 2, 3, 4, 5, 6]

// Test 5: Duplicate elements
int[] nums1 = {2, 2, 2, 0, 0, 0};
merge(nums1, 3, {1, 1, 1}, 3);
// Output: [1, 1, 1, 2, 2, 2]
```

## Key Takeaways
- ✅ Work backward from end to avoid overwriting
- ✅ Three pointers: two for elements, one for placement
- ✅ Compare and place larger element
- ✅ Handle remaining elements if any
- ✅ O(1) space complexity with in-place modification
