# LeetCode Problem 334: Increasing Triplet Subsequence

## Problem Statement
Given an integer array `nums`, return `true` if there exists a triplet of indices `(i, j, k)` such that `i < j < k` and `nums[i] < nums[j] < nums[k]`. If no such triplet exists, return `false`. You must write an algorithm with O(n) time complexity and O(1) space complexity.

## Theory

### What is Increasing Triplet Subsequence?
This problem detects if there exists an increasing subsequence of length 3, using minimal space and single pass.

### Key Concepts:
- **Two Variables**: Track smallest and second smallest
- **Single Pass**: Process array once from left to right
- **Greedy Update**: Always update to enable longer triplets
- **Logic**: If find element > second, we have triplet

### Algorithm Strategy:
1. Maintain `first` (smallest) and `second` (second smallest)
2. For each element:
   - If smaller than first, update first
   - Else if smaller than second, update second
   - Else (greater than both), triplet found
3. Return false if no triplet found

## Example

### Input:
```
nums = [1, 2, 0, 3]
```

### Step-by-Step:
```
first = MAX, second = MAX

num=1: 1 <= MAX, first=1

num=2: 2 > first, 2 <= MAX, second=2

num=0: 0 <= first, first=0

num=3: 3 > first, 3 > second, return true
Found triplet: (index 1=2), (index 3=0)... 

Wait, let me reconsider. We need i < j < k
Looking back:
- At index 0: first=1
- At index 1: second=2 (1 < 2)
- At index 3: 3 > 2, so we have (i=0, j=1, k=3) with (1, 2, 3)
```

### Output:
```
true  // Triplet found: [1, 2, 3]
```

## Java Implementation

### Two Variable Approach (Optimal - O(n) time, O(1) space):
```java
public boolean increasingTriplet(int[] nums) {
    if (nums.length < 3) {
        return false;
    }
    
    int first = Integer.MAX_VALUE;
    int second = Integer.MAX_VALUE;
    
    for (int num : nums) {
        if (num <= first) {
            first = num;
        } else if (num <= second) {
            second = num;
        } else {
            return true;
        }
    }
    
    return false;
}
```

### How It Works:
1. Initialize first and second to MAX
2. For each number:
   - If number <= first, update first (potential first element)
   - Else if number <= second, update second (found i < j)
   - Else (number > second), we have i < j < k, return true
3. If loop completes, no triplet exists

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Two Variable | O(n) | O(1) | **Best** - Meets all constraints |
| DP Array | O(n) | O(n) | Uses extra space |
| Brute Force | O(n³) | O(1) | Check all triplets |

## Test Cases

```java
// Test 1: Increasing triplet exists
int[] nums1 = {1, 2, 0, 3};
// Output: true

// Test 2: No triplet
int[] nums2 = {5, 1, 5, 5, 5};
// Output: false

// Test 3: Decreasing array
int[] nums3 = {5, 4, 3, 2, 1};
// Output: false

// Test 4: Exact triplet at end
int[] nums4 = {1, 5, 0, 3, 4, 5};
// Output: true

// Test 5: Less than 3 elements
int[] nums5 = {1, 2};
// Output: false
```

## Key Takeaways
- ✅ Track first and second smallest elements
- ✅ Update greedily to enable finding third
- ✅ O(n) time with O(1) space
- ✅ Single pass algorithm
- ✅ Works with negative numbers
- ✅ Elegant and intuitive solution

## Why This Works

The key insight: we don't care about the actual values of first and second, only that:
1. first is the smallest seen so far
2. second is the smallest value that comes after some value smaller than it
3. If we find a third value larger than second, we're guaranteed the triplet property
