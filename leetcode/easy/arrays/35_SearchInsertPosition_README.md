# LeetCode Problem 35: Search Insert Position

## Problem Statement
Given a sorted array `nums` and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order. You must write an algorithm with O(log n) time complexity.

## Theory

### What is Search Insert Position?
This problem requires finding either the exact position of a target in a sorted array or where it should be inserted to maintain sorted order.

### Key Concepts:
- **Binary Search**: Efficient search in sorted array with O(log n) complexity
- **Insert Position**: When not found, the `left` pointer indicates where to insert
- **Sorted Guarantee**: Array is sorted, enabling binary search
- **Post-Search Value**: After loop ends, `left` is the correct insertion position

### Why Binary Search Works:
1. Array is sorted, so we can eliminate half with each comparison
2. Target found → return its index
3. Target not found → `left` pointer ends at insertion position
4. O(log n) much faster than O(n) linear search

## Example

### Input:
```
nums = [1, 3, 5, 6]
target = 5
```

### Step-by-Step Process (Case 1 - Target Found):
```
left=0, right=3
mid=1: nums[1]=3 < 5, left=2
mid=2: nums[2]=5 == 5, return 2
```

### Input:
```
nums = [1, 3, 5, 6]
target = 7
```

### Step-by-Step Process (Case 2 - Target Not Found):
```
left=0, right=3
mid=1: nums[1]=3 < 7, left=2
mid=2: nums[2]=5 < 7, left=3
mid=3: nums[3]=6 < 7, left=4
left > right, exit loop, return left=4
```

### Output:
```
2  for target=5 (found at index 2)
4  for target=7 (insert at position 4)
```

## Java Implementation

### Binary Search Approach (Optimal - O(log n) time):
```java
public int searchInsert(int[] nums, int target) {
    int left = 0;
    int right = nums.length - 1;
    
    while (left <= right) {
        int mid = left + (right - left) / 2;
        
        if (nums[mid] == target) {
            return mid;
        } else if (nums[mid] < target) {
            left = mid + 1;
        } else {
            right = mid - 1;
        }
    }
    
    // If not found, left is the insert position
    return left;
}
```

### How It Works:
1. Initialize pointers: `left=0`, `right=length-1`
2. While `left <= right`:
   - Calculate `mid`
   - If `nums[mid] == target`, return mid
   - If `nums[mid] < target`, move left pointer right
   - If `nums[mid] > target`, move right pointer left
3. After loop, `left` is the insertion position

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Binary Search | O(log n) | O(1) | **Best** - Meets requirement |
| Linear Search | O(n) | O(1) | Simple but slow |

## Test Cases

```java
// Test 1: Target found
int[] nums1 = {1, 3, 5, 6};
int target1 = 5;
// Output: 2

// Test 2: Insert at end
int[] nums2 = {1, 3, 5, 6};
int target2 = 7;
// Output: 4

// Test 3: Insert at beginning
int[] nums3 = {1, 3, 5, 6};
int target3 = 0;
// Output: 0

// Test 4: Single element found
int[] nums4 = {1};
int target4 = 1;
// Output: 0

// Test 5: Single element not found
int[] nums5 = {1};
int target5 = 3;
// Output: 1
```

## Key Takeaways
- ✅ Binary search achieves O(log n) complexity
- ✅ After search, `left` pointer is at insert position
- ✅ Use `mid = left + (right - left) / 2` to avoid overflow
- ✅ Works whether target is found or not
- ✅ Sorted array is crucial for binary search efficiency
