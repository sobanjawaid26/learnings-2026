# LeetCode Problem 136: Single Number

## Problem Statement
Given a non-empty array `nums` where every element appears twice except for one element that appears once, find the single element. You must implement a solution with O(1) extra space and O(n) runtime complexity.

## Theory

### What is Single Number?
This problem requires identifying the element that appears only once while all others appear exactly twice. The constraint of O(1) space makes XOR the perfect solution.

### Key Concepts:
- **XOR Operation**: Bitwise XOR has special properties
- **XOR Properties**:
  - `a ^ a = 0` (same number XORed equals 0)
  - `a ^ 0 = a` (any number XORed with 0 is itself)
  - `a ^ b = b ^ a` (commutative)
  - `(a ^ b) ^ c = a ^ (b ^ c)` (associative)
- **Elegant Solution**: XOR all numbers, pairs cancel out, single remains

### Why XOR Works:
Since every number appears twice except one:
- XOR each pair → they cancel to 0
- XOR all 0s with single number → get single number
- Final result is the single number

## Example

### Input:
```
nums = [2, 2, 1]
```

### Step-by-Step Process:
```
result = 0
num=2: result = 0 ^ 2 = 2
num=2: result = 2 ^ 2 = 0
num=1: result = 0 ^ 1 = 1

Return: 1
```

### Example 2:
```
nums = [4, 1, 2, 1, 2]
```

```
result = 0
num=4: result = 0 ^ 4 = 4
num=1: result = 4 ^ 1 = 5
num=2: result = 5 ^ 2 = 7
num=1: result = 7 ^ 1 = 6
num=2: result = 6 ^ 2 = 4

Return: 4
```

### Output:
```
1  for [2, 2, 1]
4  for [4, 1, 2, 1, 2]
```

## Java Implementation

### XOR Approach (Optimal - O(n) time, O(1) space):
```java
public int singleNumber(int[] nums) {
    int result = 0;
    
    for (int num : nums) {
        result ^= num;
    }
    
    return result;
}
```

### How It Works:
1. Initialize `result` to 0
2. XOR each number with result
3. Pairs cancel out (become 0)
4. Single number remains after all operations
5. Return the result

### Binary Representation Example:
```
2 = 10 (binary)
2 = 10 (binary)
1 = 01 (binary)

2 ^ 2 ^ 1:
  10
^ 10
----
  00  (2^2=0)

  00
^ 01
----
  01 = 1
```

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| XOR | O(n) | O(1) | **Best** - Perfect for constraints |
| Hash Set | O(n) | O(n) | Simple but uses extra space |
| Sorting | O(n log n) | O(1) | Slower time complexity |

## Test Cases

```java
// Test 1: Basic case
int[] nums1 = {2, 2, 1};
// Output: 1

// Test 2: Larger array
int[] nums2 = {4, 1, 2, 1, 2};
// Output: 4

// Test 3: Single element
int[] nums3 = {1};
// Output: 1

// Test 4: Negative numbers
int[] nums4 = {-1, -1, 0, 1, 1, 5};
// Output: 0 or 5 depending on array (the single one)

// Test 5: Large numbers
int[] nums5 = {1000000, 1000000, 2000000};
// Output: 2000000
```

## Key Takeaways
- ✅ XOR is powerful for this specific problem
- ✅ Pairs cancel to 0 with XOR
- ✅ O(1) space achieved without hash map
- ✅ Single pass through array needed
- ✅ Elegant mathematical solution
- ✅ Works with negative numbers too
