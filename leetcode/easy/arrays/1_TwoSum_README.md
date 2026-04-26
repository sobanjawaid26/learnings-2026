# LeetCode Problem 1: Two Sum

## Problem Statement
Given an array of integers `nums` and an integer `target`, return the indices of the two numbers that add up to the target. You may assume that each input has exactly one solution, and you cannot use the same element twice.

## Theory

### What is Two Sum?
Two Sum is a classic problem that requires finding two distinct elements in an array whose sum equals a target value. The key challenge is doing this efficiently.

### Key Concepts:
- **Hash Map**: A data structure that stores key-value pairs and provides O(1) average lookup time
- **Complement**: If we're looking for two numbers that sum to target, `complement = target - nums[i]`
- **Two-Pass vs One-Pass**: We can use a hash map in a single pass by checking if complement exists while building the map

### Why Hash Map is Optimal:
1. Instead of nested loops (O(n²)), we use a single pass
2. For each number, we calculate what value we need (complement)
3. We check if that complement exists in our map
4. Time complexity reduces to O(n)

## Example

### Input:
```
nums = [2, 7, 11, 15]
target = 9
```

### Explanation:
- When we reach `nums[1] = 7`, we need `target - 7 = 2`
- We find `2` at index `0` in our hash map
- Return `[0, 1]`

### Output:
```
[0, 1]  // Because nums[0] + nums[1] = 2 + 7 = 9
```

## Java Implementation

### Optimal Solution (Hash Map - O(n) time):
```java
public int[] twoSum(int[] nums, int target) {
    java.util.Map<Integer, Integer> map = new java.util.HashMap<>();
    
    for (int i = 0; i < nums.length; i++) {
        int complement = target - nums[i];
        
        if (map.containsKey(complement)) {
            return new int[]{map.get(complement), i};
        }
        
        map.put(nums[i], i);
    }
    
    return new int[]{};
}
```

### How It Works:
1. Create a HashMap to store numbers we've seen
2. Iterate through the array
3. For each number, calculate what complement we need
4. Check if that complement already exists in the map
5. If yes, return both indices
6. If no, add current number and its index to the map
7. Continue to next number

### Alternative: Brute Force (O(n²) time):
```java
public int[] twoSumBruteForce(int[] nums, int target) {
    for (int i = 0; i < nums.length; i++) {
        for (int j = i + 1; j < nums.length; j++) {
            if (nums[i] + nums[j] == target) {
                return new int[]{i, j};
            }
        }
    }
    return new int[]{};
}
```

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Hash Map | O(n) | O(n) | **Recommended** - Uses extra space but much faster |
| Brute Force | O(n²) | O(1) | Simple but slow for large arrays |
| Two Pointer (Sorted) | O(n log n) | O(1) | Works if array is sorted |

## Test Cases

```java
// Test 1: Basic case
int[] nums1 = {2, 7, 11, 15};
int target1 = 9;
// Output: [0, 1]

// Test 2: Negative numbers
int[] nums2 = {3, 2, 4};
int target2 = 6;
// Output: [1, 2]

// Test 3: Large numbers
int[] nums3 = {3, 3};
int target3 = 6;
// Output: [0, 1]
```

## Key Takeaways
- ✅ Use Hash Map for O(n) solution - most efficient
- ✅ Map stores complement of current number
- ✅ Trade space for time complexity
- ✅ Early return when pair found
