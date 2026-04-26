# LeetCode Problem 15: 3Sum

## Problem Statement
Given an integer array `nums`, return all unique triplets in the array that sum to zero. You must avoid duplicate triplets in the result.

## Theory

### What is 3Sum?
This problem requires finding all unique combinations of three numbers that add up to 0. It's a classic problem that extends the two-sum concept to three elements.

### Key Concepts:
- **Sorting**: Reduces complexity by enabling two-pointer approach
- **Two Pointer**: After sorting, use pointers to find two numbers that sum to target
- **Duplicate Handling**: Skip duplicates to ensure unique triplets
- **Optimization**: Early termination if current number is positive

### How Algorithm Works:
1. Sort the array to enable two-pointer technique
2. For each number, find two numbers that sum to its negation
3. Use left and right pointers to find pairs efficiently
4. Skip duplicates to avoid duplicate triplets
5. Time complexity: O(n²) instead of brute force O(n³)

## Example

### Input:
```
nums = [-1, 0, 1, 2, -1, -4]
```

### Step-by-Step Process:
```
Step 1: Sort array
[-4, -1, -1, 0, 1, 2]

Step 2: For each number, find two that sum to its negation
i=0: nums[0]=-4, target=4
  left=1, right=5: -1+2=1 < 4, left++
  left=2, right=5: -1+2=1 < 4, left++
  left=3, right=5: 0+2=2 < 4, left++
  left=4, right=5: 1+2=3 < 4, left++
  left >= right, stop

i=1: nums[1]=-1, target=1
  left=2, right=5: -1+2=1 == 1, found [-1, -1, 2]
  Skip duplicates, left++, right--
  left=3, right=4: 0+1=1 == 1, found [-1, 0, 1]
  left++, right--
  left >= right, stop

i=2: Skip (duplicate of -1)

i=3: nums[3]=0, target=0
  left=4, right=5: 1+2=3 > 0, right--
  left >= right, stop
```

### Output:
```
[[-1, -1, 2], [-1, 0, 1]]
```

## Java Implementation

### Two Pointer Approach (Optimal - O(n²) time):
```java
public java.util.List<java.util.List<Integer>> threeSum(int[] nums) {
    java.util.List<java.util.List<Integer>> result = new java.util.ArrayList<>();
    
    if (nums == null || nums.length < 3) {
        return result;
    }
    
    // Sort array
    java.util.Arrays.sort(nums);
    
    for (int i = 0; i < nums.length - 2; i++) {
        // Optimization: if current number is positive, no triplet sums to 0
        if (nums[i] > 0) break;
        
        // Skip duplicates
        if (i > 0 && nums[i] == nums[i - 1]) continue;
        
        int left = i + 1;
        int right = nums.length - 1;
        int target = -nums[i];
        
        while (left < right) {
            int sum = nums[left] + nums[right];
            
            if (sum == target) {
                result.add(java.util.Arrays.asList(nums[i], nums[left], nums[right]));
                
                // Skip duplicates for left
                while (left < right && nums[left] == nums[left + 1]) {
                    left++;
                }
                // Skip duplicates for right
                while (left < right && nums[right] == nums[right - 1]) {
                    right--;
                }
                
                left++;
                right--;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
    }
    
    return result;
}
```

### How It Works:
1. Sort array to enable efficient two-pointer search
2. Fix one element at a time using outer loop
3. For each fixed element, find two elements that sum to its negation
4. Use two pointers (left and right) to find such pairs
5. Skip duplicates at all levels to ensure unique triplets
6. Early exit if current number is positive (sum can't be 0)

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Two Pointer (Sorted) | O(n²) | O(1) | **Best** - Much better than brute force |
| Brute Force | O(n³) | O(1) | Check all triplets, very slow |
| Hash Set | O(n²) | O(n) | Uses extra space |

## Test Cases

```java
// Test 1: Basic case
int[] nums1 = {-1, 0, 1, 2, -1, -4};
// Output: [[-1, -1, 2], [-1, 0, 1]]

// Test 2: All zeros
int[] nums2 = {0, 0, 0, 0};
// Output: [[0, 0, 0]]

// Test 3: Negative numbers
int[] nums3 = {-2, 0, 1, 1, 2};
// Output: [[-2, 0, 2], [-2, 1, 1]]

// Test 4: No triplet
int[] nums4 = {1, 2, -2, -1};
// Output: [] (empty)

// Test 5: Large positive
int[] nums5 = {-1, -1, -1, 2};
// Output: [[-1, -1, 2]]
```

## Key Takeaways
- ✅ Sort first to enable two-pointer technique
- ✅ Reduce O(n³) brute force to O(n²)
- ✅ Handle duplicates at all levels
- ✅ Early termination optimizations
- ✅ Two pointers converge from both ends
- ✅ Foundation for more complex problems
