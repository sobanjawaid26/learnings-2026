# LeetCode Problem 66: Plus One

## Problem Statement
Given a large integer represented as an array `digits`, where each element is a single digit, increment the large integer by one. Return the resulting array after the increment.

## Theory

### What is Plus One?
This problem simulates adding 1 to a large number represented as an array of digits. The challenge is handling carry propagation.

### Key Concepts:
- **Carry Propagation**: When adding 1, if a digit is 9, it becomes 0 and carries 1 to the next position
- **Right to Left**: Start from the rightmost digit (least significant)
- **Early Exit**: If no carry remains, return immediately
- **Special Case**: If all digits are 9, result needs one more digit

### How Carry Works:
1. Start from rightmost digit
2. If digit < 9, increment it and return (no carry)
3. If digit = 9, set to 0 and carry to next position
4. Continue until no carry or all digits processed
5. If all were 9s, prepend 1 to result

## Example

### Input:
```
digits = [1, 2, 3]
```

### Step-by-Step Process:
```
Position 2: digit=3, 3<9, increment to 4, no carry
Return [1, 2, 4]
```

### Example 2 (with carry):
```
Input: [9, 9, 9]

Position 2: digit=9, set to 0, carry
Position 1: digit=9, set to 0, carry
Position 0: digit=9, set to 0, carry
All done with carry remaining
Create new array [1, 0, 0, 0]
```

### Output:
```
[1, 2, 4]  for input [1, 2, 3]
[1, 0, 0, 0]  for input [9, 9, 9]
```

## Java Implementation

### Carry Propagation Approach (Optimal - O(n) time):
```java
public int[] plusOne(int[] digits) {
    for (int i = digits.length - 1; i >= 0; i--) {
        if (digits[i] < 9) {
            digits[i]++;
            return digits;
        }
        digits[i] = 0;
    }
    
    // All digits were 9, need new array
    int[] result = new int[digits.length + 1];
    result[0] = 1;
    return result;
}
```

### How It Works:
1. Start from the last digit (rightmost)
2. If digit < 9, simply increment and return
3. If digit = 9, set to 0 and continue to previous position
4. If loop completes (all were 9), create new array with 1 followed by zeros

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Carry Propagation | O(n) | O(1)* | **Best** - *Except when all 9s |
| String Conversion | O(n) | O(n) | Simpler but uses extra space |
| Recursive | O(n) | O(n) | Stack space overhead |

## Test Cases

```java
// Test 1: Simple increment
int[] digits1 = {1, 2, 3};
// Output: [1, 2, 4]

// Test 2: Carry propagation
int[] digits2 = {1, 2, 9};
// Output: [1, 3, 0]

// Test 3: All nines
int[] digits3 = {9, 9, 9};
// Output: [1, 0, 0, 0]

// Test 4: Single digit
int[] digits4 = {9};
// Output: [1, 0]

// Test 5: Zeros
int[] digits5 = {0};
// Output: [1]
```

## Key Takeaways
- ✅ Start from rightmost digit and work backward
- ✅ Return immediately when no carry (digit < 9)
- ✅ Set digits to 0 when they are 9
- ✅ Handle special case when all digits are 9
- ✅ Space efficient: only creates new array if necessary
