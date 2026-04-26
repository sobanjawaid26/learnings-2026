# LeetCode Problem 4: Median of Two Sorted Arrays

## Problem Statement
Given two sorted arrays `nums1` and `nums2` of size `m` and `n` respectively, return the median of the two sorted arrays. You must write an algorithm that runs in O(log(min(m, n))) time complexity.

## Theory

### What is Median of Two Sorted Arrays?
This hard problem requires finding the median of combined sorted arrays without actually merging them, maintaining strict time complexity.

### Key Concepts:
- **Median Definition**: Middle value in sorted array
- **Partition**: Divide arrays so left and right halves are equal
- **Binary Search**: Search for correct partition point
- **Constraints**: maxLeft ≤ minRight ensures correct partition

### How Algorithm Works:
1. Binary search on smaller array
2. Calculate partition in both arrays
3. Check if partition is valid
4. Adjust search based on validity
5. Calculate median from partition values

## Example

### Input:
```
nums1 = [1, 3]
nums2 = [2]
```

### Step-by-Step:
```
Combined sorted: [1, 2, 3]
Median: 2 (middle element)

Using partition approach:
target left size = (2 + 1 + 1) / 2 = 2

partition1 = 1 (nums1 divided at index 1)
partition2 = 2 - 1 = 1 (nums2 divided at index 1)

Left: [1, 2]
Right: [3]

maxLeft = max(1, 2) = 2
minRight = min(3, ∞) = 3

Median = 2 (since total length is odd)
```

### Output:
```
2.0
```

## Java Implementation

### Binary Search Partition (Optimal - O(log(min(m,n))) time):
```java
public double findMedianSortedArrays(int[] nums1, int[] nums2) {
    // Ensure nums1 is smaller
    if (nums1.length > nums2.length) {
        return findMedianSortedArrays(nums2, nums1);
    }
    
    int m = nums1.length;
    int n = nums2.length;
    int left = 0, right = m;
    
    while (left <= right) {
        int partition1 = (left + right) / 2;
        int partition2 = (m + n + 1) / 2 - partition1;
        
        int maxLeft1 = (partition1 == 0) ? Integer.MIN_VALUE : nums1[partition1 - 1];
        int minRight1 = (partition1 == m) ? Integer.MAX_VALUE : nums1[partition1];
        int maxLeft2 = (partition2 == 0) ? Integer.MIN_VALUE : nums2[partition2 - 1];
        int minRight2 = (partition2 == n) ? Integer.MAX_VALUE : nums2[partition2];
        
        if (maxLeft1 <= minRight2 && maxLeft2 <= minRight1) {
            // Found correct partition
            if ((m + n) % 2 == 0) {
                return (Math.max(maxLeft1, maxLeft2) + Math.min(minRight1, minRight2)) / 2.0;
            } else {
                return Math.max(maxLeft1, maxLeft2);
            }
        } else if (maxLeft1 > minRight2) {
            right = partition1 - 1;
        } else {
            left = partition1 + 1;
        }
    }
    
    return -1.0;
}
```

### How It Works:
1. Ensure binary search on smaller array
2. Calculate partition points in both arrays
3. Validate partition: all left ≤ all right
4. Return median based on total length

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Binary Search Partition | O(log(min(m,n))) | O(1) | **Best** - Meets requirement |
| Merge | O(m+n) | O(m+n) | Simple but slower |

## Test Cases

```java
// Test 1: Basic case
int[] nums1 = {1, 3};
int[] nums2 = {2};
// Output: 2.0

// Test 2: Even total length
int[] nums1 = {1, 2};
int[] nums2 = {3, 4};
// Output: 2.5

// Test 3: Empty first array
int[] nums1 = {};
int[] nums2 = {1};
// Output: 1.0

// Test 4: Overlapping ranges
int[] nums1 = {0, 0};
int[] nums2 = {0, 0};
// Output: 0.0

// Test 5: Non-overlapping
int[] nums1 = {1, 2};
int[] nums2 = {3, 4, 5};
// Output: 3.0
```

## Key Takeaways
- ✅ Binary search on smaller array
- ✅ Partition ensures equal distribution
- ✅ Validate partition with boundary checks
- ✅ O(log(min(m,n))) complexity
- ✅ Handle even/odd total lengths
- ✅ Complex but elegant solution
