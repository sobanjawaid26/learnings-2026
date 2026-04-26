# LeetCode Problem 31: Next Permutation

## Problem Statement
Given an array of integers `nums`, find the next lexicographically greater permutation of `nums`. Modify the array in-place. If such permutation does not exist, arrange the numbers in ascending order (lowest possible order). You must implement it with O(1) extra space.

## Theory

### What is Next Permutation?
This problem requires finding the next lexicographic permutation in-place, maintaining O(1) space.

### Key Concepts:
- **Lexicographic Order**: Dictionaries-like ordering
- **Find Pivot**: Rightmost position where sequence breaks ascending order
- **Find Swap**: Find element to swap with pivot
- **Reverse Suffix**: Reverse remaining to get next permutation

### Algorithm Strategy:
1. Find rightmost position where nums[i] < nums[i+1]
2. Find rightmost element > nums[i]
3. Swap them
4. Reverse everything after original position

## Example

### Input:
```
nums = [1, 2, 3]
```

### Step-by-Step:
```
Find rightmost i where nums[i] < nums[i+1]
i=1: nums[1]=2 < nums[2]=3? Yes, stop at i=1

Find rightmost j > i where nums[j] > nums[i]
nums[i]=2
j=2: nums[2]=3 > 2? Yes, use j=2

Swap nums[1] and nums[2]
Result: [1, 3, 2]

Reverse from i+1 to end
Reverse from index 2 to 2 (single element)
Result: [1, 3, 2]
```

### Output:
```
[1, 3, 2]
```

## Java Implementation

### In-Place Algorithm (Optimal - O(n) time, O(1) space):
```java
public void nextPermutation(int[] nums) {
    int i = nums.length - 2;
    
    // Find rightmost position where nums[i] < nums[i+1]
    while (i >= 0 && nums[i] >= nums[i + 1]) {
        i--;
    }
    
    if (i >= 0) {
        // Find rightmost element greater than nums[i]
        int j = nums.length - 1;
        while (j > i && nums[j] <= nums[i]) {
            j--;
        }
        // Swap
        swap(nums, i, j);
    }
    
    // Reverse from i+1 to end
    reverse(nums, i + 1, nums.length - 1);
}

private void swap(int[] nums, int i, int j) {
    int temp = nums[i];
    nums[i] = nums[j];
    nums[j] = temp;
}

private void reverse(int[] nums, int start, int end) {
    while (start < end) {
        swap(nums, start, end);
        start++;
        end--;
    }
}
```

### How It Works:
1. Find pivot: rightmost i where nums[i] < nums[i+1]
2. If no pivot, just reverse (last permutation → first)
3. Find swap: rightmost j where nums[j] > nums[i]
4. Swap nums[i] and nums[j]
5. Reverse suffix from i+1 to end

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| In-Place | O(n) | O(1) | **Best** - Meets requirements |
| Generating | O(n) | O(n) | Creates new permutation |

## Test Cases

```java
// Test 1: Simple sequence
int[] nums1 = {1, 2, 3};
// Output: [1, 3, 2]

// Test 2: Descending (wraps to ascending)
int[] nums2 = {3, 2, 1};
// Output: [1, 2, 3]

// Test 3: Last permutation
int[] nums3 = {2, 3, 1};
// Output: [3, 1, 2]

// Test 4: Single element
int[] nums4 = {1};
// Output: [1]

// Test 5: Two elements
int[] nums5 = {1, 3, 2};
// Output: [2, 1, 3]
```

## Key Takeaways
- ✅ Find pivot (rightmost ascending break)
- ✅ Find swap element for next larger value
- ✅ Reverse suffix to get minimal larger permutation
- ✅ O(n) time with O(1) space
- ✅ In-place modification
- ✅ Elegant three-step algorithm

## Lexicographic Order Insight

Permutations in lex order for [1,2,3]:
[1,2,3] → [1,3,2] → [2,1,3] → [2,3,1] → [3,1,2] → [3,2,1] → [1,2,3]
