# LeetCode Problem 34: Find First and Last Position of Element in Sorted Array

## Problem Statement
Given an array of integers `nums` sorted in non-decreasing order and an integer `target`, find the starting and ending position of the given `target` value. If `target` is not found in the array, return `[-1, -1]`. You must write an algorithm with O(log n) runtime complexity.

## Theory

### What is Find First and Last Position?
This problem requires finding both boundaries of a target value in a sorted array using binary search, achieving O(log n) complexity.

### Key Concepts:
- **First Position**: Leftmost occurrence of target
- **Last Position**: Rightmost occurrence of target
- **Two Binary Searches**: One for first, one for last
- **Boundary Hunting**: Find boundaries while duplicates exist

### Algorithm Strategy:
1. Find first occurrence by continuing search left after finding match
2. Find last occurrence by continuing search right after finding match
3. Standard binary search with modified continuation logic

## Example

### Input:
```
nums = [5, 7, 7, 8, 8, 10]
target = 8
```

### Step-by-Step Process (Finding First 8):
```
Finding First Occurrence:
left=0, right=5
mid=2: nums[2]=7 < 8, left=3

left=3, right=5
mid=4: nums[4]=8 == 8, result=4, right=3

left=3, right=3
mid=3: nums[3]=8 == 8, result=3, right=2

left > right, return 3
```

### Step-by-Step Process (Finding Last 8):
```
Finding Last Occurrence:
left=0, right=5
mid=2: nums[2]=7 < 8, left=3

left=3, right=5
mid=4: nums[4]=8 == 8, result=4, left=5

left=5, right=5
mid=5: nums[5]=10 > 8, right=4

left > right, return 4
```

### Output:
```
[3, 4]  // 8 appears at indices 3 and 4
```

## Java Implementation

### Two Binary Searches (Optimal - O(log n) time):
```java
public int[] searchRange(int[] nums, int target) {
    if (nums == null || nums.length == 0) {
        return new int[]{-1, -1};
    }
    
    int first = findFirst(nums, target);
    int last = findLast(nums, target);
    
    return new int[]{first, last};
}

private int findFirst(int[] nums, int target) {
    int left = 0, right = nums.length - 1;
    int result = -1;
    
    while (left <= right) {
        int mid = left + (right - left) / 2;
        
        if (nums[mid] == target) {
            result = mid;
            right = mid - 1; // Continue searching left
        } else if (nums[mid] < target) {
            left = mid + 1;
        } else {
            right = mid - 1;
        }
    }
    
    return result;
}

private int findLast(int[] nums, int target) {
    int left = 0, right = nums.length - 1;
    int result = -1;
    
    while (left <= right) {
        int mid = left + (right - left) / 2;
        
        if (nums[mid] == target) {
            result = mid;
            left = mid + 1; // Continue searching right
        } else if (nums[mid] < target) {
            left = mid + 1;
        } else {
            right = mid - 1;
        }
    }
    
    return result;
}
```

### How It Works:
1. First search: When target found, continue left to find first occurrence
2. Last search: When target found, continue right to find last occurrence
3. Both run standard binary search with modified continuation
4. Return [-1, -1] if not found

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Two Binary Search | O(log n) | O(1) | **Best** - Optimal solution |
| Linear Search | O(n) | O(1) | Much slower |
| Single Search + Linear | O(n) | O(1) | Still O(n) worst case |

## Test Cases

```java
// Test 1: Basic case with duplicates
int[] nums1 = {5, 7, 7, 8, 8, 10};
int target1 = 8;
// Output: [3, 4]

// Test 2: Single occurrence
int[] nums2 = {5, 7, 7, 8, 8, 10};
int target2 = 7;
// Output: [1, 2]

// Test 3: Not found
int[] nums3 = {5, 7, 7, 8, 8, 10};
int target3 = 6;
// Output: [-1, -1]

// Test 4: Empty array
int[] nums4 = {};
int target4 = 5;
// Output: [-1, -1]

// Test 5: Target at boundaries
int[] nums5 = {8, 8, 8};
int target5 = 8;
// Output: [0, 2]
```

## Key Takeaways
- ✅ Two separate binary searches for boundaries
- ✅ Continue searching after finding target
- ✅ O(log n) for each search
- ✅ O(log n) total complexity
- ✅ Handle edge cases (empty, not found)
- ✅ Efficient for sorted arrays with duplicates
