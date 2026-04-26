# LeetCode Problem 167: Two Sum II - Input Array Is Sorted

## Problem Statement
Given a 1-indexed array of integers `numbers` that is already sorted in non-decreasing order, find two numbers such that they add up to a specific `target` number. Return the indices of the two numbers (1-indexed) as an integer array of size 2. You must use only O(1) extra space and the solution must use at most O(n) operations.

## Theory

### What is Two Sum II?
This is a variant of Two Sum where the array is guaranteed to be sorted, allowing for a simpler two-pointer approach instead of hash map.

### Key Concepts:
- **Sorted Array Guarantee**: Enables two-pointer technique
- **Two Pointers**: Start from both ends, move inward
- **Greedy Movement**: Move based on sum comparison with target
- **1-Indexed Return**: Return 1-based indices, not 0-based

### Algorithm Strategy:
1. Place pointers at both ends
2. Calculate sum of elements at pointers
3. If sum equals target, return indices (add 1 for 1-indexing)
4. If sum less than target, move left pointer right
5. If sum greater than target, move right pointer left

## Example

### Input:
```
numbers = [2, 7, 11, 15]
target = 9
```

### Step-by-Step:
```
left=0, right=3
sum = 2+15 = 17 > 9, right--

left=0, right=2
sum = 2+11 = 13 > 9, right--

left=0, right=1
sum = 2+7 = 9 == 9, return [1, 2]
(indices 0 and 1 become 1 and 2 for 1-indexing)
```

### Output:
```
[1, 2]  // 1-indexed: numbers[0]=2 and numbers[1]=7
```

## Java Implementation

### Two Pointer Approach (Optimal - O(n) time, O(1) space):
```java
public int[] twoSum(int[] numbers, int target) {
    int left = 0;
    int right = numbers.length - 1;
    
    while (left < right) {
        int sum = numbers[left] + numbers[right];
        
        if (sum == target) {
            return new int[]{left + 1, right + 1};
        } else if (sum < target) {
            left++;
        } else {
            right--;
        }
    }
    
    return new int[]{-1, -1};
}
```

### How It Works:
1. Initialize pointers at both ends
2. Check sum at current positions
3. If equals target, return (remember to add 1)
4. If less than target, need larger numbers, move left right
5. If greater than target, need smaller numbers, move right left
6. Continue until found

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Two Pointer (Sorted) | O(n) | O(1) | **Best** - Optimal for sorted array |
| Hash Map | O(n) | O(n) | Works but uses extra space |
| Binary Search | O(n log n) | O(1) | Slower than two pointer |

## Test Cases

```java
// Test 1: Basic case
int[] numbers1 = {2, 7, 11, 15};
int target1 = 9;
// Output: [1, 2]

// Test 2: Pair at ends
int[] numbers2 = {2, 3, 4};
int target2 = 6;
// Output: [1, 3]

// Test 3: Pair in middle
int[] numbers3 = {1, 2, 3, 4, 5, 6};
int target3 = 5;
// Output: [1, 4]

// Test 4: Large numbers
int[] numbers4 = {1, 2, 3, 24, 34, 36};
int target4 = 27;
// Output: [3, 4]

// Test 5: Duplicate values
int[] numbers5 = {1, 3, 3, 6, 11};
int target5 = 6;
// Output: [1, 5] or [2, 4]
```

## Key Takeaways
- ✅ Sorted array enables two-pointer approach
- ✅ O(n) time with O(1) space
- ✅ Return 1-indexed, not 0-indexed
- ✅ Move left pointer if sum too small
- ✅ Move right pointer if sum too large
- ✅ Much simpler than unsorted Two Sum
- ✅ Optimal solution for this constraint
