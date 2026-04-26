# LeetCode Problem 16: 3Sum Closest

## Problem Statement
Given an integer array `nums` of length `n` and an integer `target`, find three integers in `nums` such that the sum is closest to `target`. Return the sum of the three integers. You may assume each input has exactly one solution.

## Theory

### What is 3Sum Closest?
This problem finds three numbers with sum closest to a target value, extending 3Sum with proximity instead of exact match.

### Key Concepts:
- **Sorting**: Enables two-pointer technique
- **Closest Tracking**: Track sum closest to target
- **Two Pointers**: Find pairs efficiently after fixing one element
- **Early Exit**: Return if exact match found

### Algorithm Strategy:
1. Sort array to enable two-pointer search
2. For each element, find two others using two pointers
3. Track the closest sum to target
4. Move pointers based on comparison with target

## Example

### Input:
```
nums = [-1, 2, 1, -4]
target = 1
```

### Step-by-Step:
```
Sorted: [-4, -1, 1, 2]

i=0: nums[0]=-4, target_pair=5
  left=1, right=3: -1+2=1, sum=-4+1=-3, distance=4
  sum=-3 < target=1, left++
  left=2, right=3: 1+2=3, sum=-4+3=-1, distance=2
  sum=-1 < target=1, left++
  left >= right

i=1: nums[1]=-1, target_pair=2
  left=2, right=3: 1+2=3, sum=-1+3=2, distance=1
  closest=2
  sum=2 > target=1, right--
  left >= right

i=2: loop terminates

Result: 2
```

### Output:
```
2  // Closest sum to target 1
```

## Java Implementation

### Two Pointer Approach (Optimal - O(n²) time):
```java
public int threeSumClosest(int[] nums, int target) {
    java.util.Arrays.sort(nums);
    int closest = nums[0] + nums[1] + nums[2];
    
    for (int i = 0; i < nums.length - 2; i++) {
        int left = i + 1;
        int right = nums.length - 1;
        
        while (left < right) {
            int sum = nums[i] + nums[left] + nums[right];
            
            if (sum == target) {
                return sum;
            }
            
            if (Math.abs(sum - target) < Math.abs(closest - target)) {
                closest = sum;
            }
            
            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
    }
    
    return closest;
}
```

### How It Works:
1. Sort array first
2. Fix one element at each position
3. Use two pointers to find pairs
4. Track closest sum during search
5. Return closest found

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Two Pointer | O(n²) | O(1) | **Best** - Optimal for this problem |
| Brute Force | O(n³) | O(1) | Very slow |

## Test Cases

```java
// Test 1: Basic case
int[] nums1 = {-1, 2, 1, -4};
int target1 = 1;
// Output: 2

// Test 2: Exact match exists
int[] nums2 = {0, 0, 0};
int target2 = 0;
// Output: 0

// Test 3: Negative target
int[] nums3 = {-1, -1, -1};
int target3 = 1;
// Output: -3

// Test 4: Larger array
int[] nums4 = {1, 1, 1, 0};
int target4 = -100;
// Output: 2

// Test 5: Mix of positive/negative
int[] nums5 = {-100, -99, 1, 2, 3};
int target5 = 0;
// Output: 0
```

## Key Takeaways
- ✅ Sort array first for two-pointer technique
- ✅ Track absolute distance to target
- ✅ Early return on exact match
- ✅ Move pointers based on sum vs target
- ✅ O(n²) is optimal for this variant
- ✅ Similar to 3Sum but finds closest instead
