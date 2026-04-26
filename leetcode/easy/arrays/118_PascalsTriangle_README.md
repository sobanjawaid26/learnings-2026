# LeetCode Problem 118: Pascal's Triangle

## Problem Statement
Given an integer `numRows`, return the first `numRows` of Pascal's triangle. In Pascal's triangle, each number is the sum of the two numbers directly above it.

## Theory

### What is Pascal's Triangle?
Pascal's triangle is a triangular array of numbers where each row represents binomial coefficients. Each element is the sum of the two elements above it (except edges which are 1).

### Key Concepts:
- **First and Last Elements**: Always 1 in each row
- **Interior Elements**: Sum of two elements from row above
- **Row Structure**: Row i has i+1 elements
- **Mathematical Pattern**: Represents binomial coefficients

### Pascal's Triangle Structure:
```
Row 0:                1
Row 1:              1   1
Row 2:            1   2   1
Row 3:          1   3   3   1
Row 4:        1   4   6   4   1
Row 5:      1   5  10  10   5   1
```

Each interior element = element above-left + element above-right

## Example

### Input:
```
numRows = 5
```

### Step-by-Step Process:
```
Row 0: [1]
Row 1: [1, 1]
Row 2: [1, 2, 1]  (2 = 1+1 from row 1)
Row 3: [1, 3, 3, 1]  (3 = 1+2, 3 = 2+1)
Row 4: [1, 4, 6, 4, 1]  (4 = 1+3, 6 = 3+3, 4 = 3+1)
```

### Output:
```
[
  [1],
  [1, 1],
  [1, 2, 1],
  [1, 3, 3, 1],
  [1, 4, 6, 4, 1]
]
```

## Java Implementation

### Dynamic Programming Approach (Optimal - O(n²) time):
```java
public java.util.List<java.util.List<Integer>> generate(int numRows) {
    java.util.List<java.util.List<Integer>> result = 
        new java.util.ArrayList<>();
    
    for (int i = 0; i < numRows; i++) {
        java.util.List<Integer> row = new java.util.ArrayList<>();
        
        for (int j = 0; j <= i; j++) {
            // First and last elements are always 1
            if (j == 0 || j == i) {
                row.add(1);
            } else {
                // Sum of two elements from previous row
                int left = result.get(i - 1).get(j - 1);
                int right = result.get(i - 1).get(j);
                row.add(left + right);
            }
        }
        
        result.add(row);
    }
    
    return result;
}
```

### How It Works:
1. Create outer list to store all rows
2. For each row i (0 to numRows-1):
   - Create new list for current row
   - For each position j (0 to i):
     - If j is 0 or i (edges), add 1
     - Otherwise, add sum of two elements from previous row
   - Add row to result
3. Return complete triangle

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Iterative | O(n²) | O(n²) | **Best** - Builds all rows |
| Recursive | O(2ⁿ) | O(n) | Exponential, inefficient |
| Memoization | O(n²) | O(n²) | Same as iterative but complex |

## Test Cases

```java
// Test 1: 5 rows
int numRows1 = 5;
// Output: [[1], [1,1], [1,2,1], [1,3,3,1], [1,4,6,4,1]]

// Test 2: 1 row
int numRows2 = 1;
// Output: [[1]]

// Test 3: 3 rows
int numRows3 = 3;
// Output: [[1], [1,1], [1,2,1]]

// Test 4: 0 rows
int numRows4 = 0;
// Output: [] (empty)

// Test 5: 6 rows
int numRows5 = 6;
// Output: [[1], [1,1], [1,2,1], [1,3,3,1], [1,4,6,4,1], [1,5,10,10,5,1]]
```

## Key Takeaways
- ✅ Edge elements (first and last) are always 1
- ✅ Interior elements are sum of two from row above
- ✅ Build row by row from top to bottom
- ✅ Access previous row to calculate current row
- ✅ O(n²) time for n rows is optimal
- ✅ Represents binomial coefficients

## Additional Notes

### Binomial Coefficient Connection:
Each element in row n at position k equals C(n, k) = n! / (k! * (n-k)!)

### Example:
Row 4, position 2 = C(4, 2) = 4!/(2!*2!) = 24/(2*2) = 6 ✓

### Properties:
- Sum of row n = 2ⁿ
- Elements are symmetric
- Each row is one less than powers of 11 (for first 5 rows)
