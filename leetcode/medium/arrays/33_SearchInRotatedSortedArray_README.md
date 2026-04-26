# LeetCode Problem 33: Search in Rotated Sorted Array

## Problem Statement
There is an integer array `nums` sorted in ascending order that was rotated at some unknown pivot. Search for a target value in the array. If found, return its index, otherwise return -1. You must write an algorithm with O(log n) runtime complexity.

## Theory

### What is Search in Rotated Sorted Array?
This problem requires searching in a sorted array that has been rotated at an unknown pivot point, using binary search to achieve O(log n) complexity.

### Key Concepts:
- **Rotation**: Array splits into two sorted subarrays
- **Determine Sorted Half**: At each step, identify which half is properly sorted
- **Bounded Search**: Only search in the half that could contain target
- **Binary Search**: Can still use despite rotation

### How It Works:
1. Use binary search with modified logic
2. At each mid, determine which half is sorted
3. Check if target is in the sorted half's range
4. Eliminate one half based on target location

## Example

### Input:
```
nums = [4, 5, 6, 7, 0, 1, 2]
target = 0
```

### Step-by-Step Process:
```
Rotation point at index 4 (value 0)
Left sorted: [4, 5, 6, 7]
Right sorted: [0, 1, 2]

left=0, right=6
mid=3: nums[3]=7
  nums[left]=4 <= nums[mid]=7, so left half is sorted
  Target 0 not in [4, 7], so right=2

left=0, right=2
mid=1: nums[1]=5
  nums[left]=4 <= nums[mid]=5, so left half is sorted
  Target 0 not in [4, 5], so right=0

left=0, right=0
mid=0: nums[0]=4
  4 != 0, nums[left]=4 > nums[mid]=4 is false
  Actually left=right, need to check: nums[0]=4 != 0
  left=1

left > right, not found... wait let me recalculate

Actually:
left=0, right=6
mid=3: nums[3]=7
  nums[left]=4 <= nums[mid]=7, left half sorted
  Is 0 in [4, 7]? No
  right = mid - 1 = 2

left=0, right=2
mid=1: nums[1]=5
  nums[left]=4 <= nums[mid]=5, left half sorted
  Is 0 in [4, 5]? No
  right = mid - 1 = 0

left=0, right=0
mid=0: nums[0]=4
  nums[left]=4 <= nums[mid]=4, left half sorted
  Is 0 in [4, 4]? No
  right = mid - 1 = -1

left > right, exit
Actually we should find it... let me trace again

left=0, right=6, mid=3
nums[3]=7, nums[left]=4, nums[right]=2
nums[left] <= nums[mid]? 4 <= 7? Yes
Left half [0,3] is sorted
Is 0 in [4, 7]? 4 <= 0 <= 7? No
So left = mid + 1 = 4

left=4, right=6, mid=5
nums[5]=1, nums[left]=0, nums[right]=2
nums[left] <= nums[mid]? 0 <= 1? Yes
Left half [4,5] is sorted
Is 0 in [0, 1]? 0 <= 0 <= 1? Yes
right = mid - 1 = 4

left=4, right=4, mid=4
nums[4]=0 == target 0
return 4
```

### Output:
```
4  // Index of 0 in the rotated array
```

## Java Implementation

### Binary Search Approach (Optimal - O(log n) time):
```java
public int search(int[] nums, int target) {
    int left = 0;
    int right = nums.length - 1;
    
    while (left <= right) {
        int mid = left + (right - left) / 2;
        
        if (nums[mid] == target) {
            return mid;
        }
        
        // Determine which half is sorted
        if (nums[left] <= nums[mid]) {
            // Left half is sorted
            if (nums[left] <= target && target < nums[mid]) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        } else {
            // Right half is sorted
            if (nums[mid] < target && target <= nums[right]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
    }
    
    return -1;
}
```

### How It Works:
1. Use binary search pointers
2. Identify which half is properly sorted
3. Check if target falls in sorted half's range
4. Eliminate half that can't contain target
5. Continue until found or exhausted

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Binary Search | O(log n) | O(1) | **Best** - Meets requirement |
| Linear Search | O(n) | O(1) | Simple but slower |

## Test Cases

```java
// Test 1: Basic case
int[] nums1 = {4, 5, 6, 7, 0, 1, 2};
int target1 = 0;
// Output: 4

// Test 2: Target in left half
int[] nums2 = {4, 5, 6, 7, 0, 1, 2};
int target2 = 5;
// Output: 1

// Test 3: Not found
int[] nums3 = {4, 5, 6, 7, 0, 1, 2};
int target3 = 3;
// Output: -1

// Test 4: Single element
int[] nums4 = {1};
int target4 = 1;
// Output: 0

// Test 5: Rotated at beginning
int[] nums5 = {1, 3};
int target5 = 3;
// Output: 1
```

## Key Takeaways
- ✅ Identify which half is sorted at each step
- ✅ Check if target is within sorted half range
- ✅ Binary search despite rotation
- ✅ O(log n) complexity maintained
- ✅ Handle edge cases carefully
- ✅ Remember rotation creates two sorted subarrays

## Rotation Insight

In a rotated sorted array:
- One half is always sorted
- Other half may have rotation point
- Finding sorted half allows binary search logic
