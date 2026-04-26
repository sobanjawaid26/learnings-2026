# LeetCode Problem 53: Maximum Subarray

## Problem Statement
Given an integer array `nums`, find the contiguous subarray with the largest sum and return that sum. A subarray is a contiguous part of an array.

## Theory

### What is Maximum Subarray?
This classic problem (Kadane's Algorithm) finds the maximum sum of any contiguous subarray within the given array.

### Key Concepts:
- **Kadane's Algorithm**: Elegant greedy algorithm for this problem
- **Current Sum**: Track the maximum sum ending at current position
- **Maximum Sum**: Track the overall maximum found so far
- **Choice at Each Step**: Either extend current subarray or start fresh

### How Kadane's Algorithm Works:
At each position, decide: should we add current element to existing sum, or start fresh?
1. If `currentSum + nums[i]` > `nums[i]`, extend the subarray
2. If `nums[i]` > `currentSum + nums[i]`, start a new subarray
3. Update global maximum after each decision

## Example

### Input:
```
nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
```

### Step-by-Step Process:
```
i=0: currentSum=-2, maxSum=-2
i=1: currentSum=max(1, -2+1)=1, maxSum=1
i=2: currentSum=max(-3, 1-3)=-2, maxSum=1
i=3: currentSum=max(4, -2+4)=4, maxSum=4
i=4: currentSum=max(-1, 4-1)=3, maxSum=4
i=5: currentSum=max(2, 3+2)=5, maxSum=5
i=6: currentSum=max(1, 5+1)=6, maxSum=6
i=7: currentSum=max(-5, 6-5)=1, maxSum=6
i=8: currentSum=max(4, 1+4)=5, maxSum=6
```

### Output:
```
6  // The subarray [4, -1, 2, 1] has sum 6
```

## Java Implementation

### Kadane's Algorithm (Optimal - O(n) time, O(1) space):
```java
public int maxSubArray(int[] nums) {
    int currentSum = nums[0];
    int maxSum = nums[0];
    
    for (int i = 1; i < nums.length; i++) {
        currentSum = Math.max(nums[i], currentSum + nums[i]);
        maxSum = Math.max(maxSum, currentSum);
    }
    
    return maxSum;
}
```

### How It Works:
1. Initialize both `currentSum` and `maxSum` with first element
2. Iterate from second element
3. For each element, decide: extend sum or start fresh (take maximum)
4. Update global maximum
5. Return maximum sum found

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Kadane's Algorithm | O(n) | O(1) | **Best** - Optimal solution |
| Dynamic Programming | O(n) | O(n) | Overkill, more space used |
| Brute Force | O(n²) | O(1) | Check all subarrays, slow |
| Divide & Conquer | O(n log n) | O(log n) | More complex |

## Test Cases

```java
// Test 1: Mixed positive and negative
int[] nums1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
// Output: 6 (subarray [4, -1, 2, 1])

// Test 2: All negative
int[] nums2 = {-5, -2, -8, -1, -4};
// Output: -1 (single element)

// Test 3: All positive
int[] nums3 = {1, 2, 3, 4, 5};
// Output: 15 (entire array)

// Test 4: Single element
int[] nums4 = {5};
// Output: 5

// Test 5: Zero in array
int[] nums5 = {0, -1, 2, -1, 3};
// Output: 4 (subarray [2, -1, 3])
```

## Key Takeaways
- ✅ Kadane's algorithm is elegant and efficient
- ✅ At each step, make greedy choice: extend or restart
- ✅ Track both current sum and maximum so far
- ✅ Works with negative numbers and mixed arrays
- ✅ O(1) space complexity with single pass
